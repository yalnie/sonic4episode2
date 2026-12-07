#include "fox/am_file.h"
#include "fox/types.h"

#include <algorithm>
#include <cctype>
#include <cstring>

namespace fox::am {

namespace {

constexpr size_t kLpkHeaderFixedSize = 48;
constexpr size_t kApkScanChunkSize = 4096;
constexpr size_t kApkScanReadSize = 4104; // 4096 + 8-byte overlap for boundary magic
constexpr uint64_t kApkScanLimit = 1u << 20; // 1 MiB

uint16_t readU16LE(const uint8_t* p) {
    return static_cast<uint16_t>(p[0]) | (static_cast<uint16_t>(p[1]) << 8);
}

uint32_t readU32LE(const uint8_t* p) {
    return static_cast<uint32_t>(p[0]) |
           (static_cast<uint32_t>(p[1]) << 8) |
           (static_cast<uint32_t>(p[2]) << 16) |
           (static_cast<uint32_t>(p[3]) << 24);
}

uint64_t readU64LE(const uint8_t* p) {
    return static_cast<uint64_t>(readU32LE(p)) |
           (static_cast<uint64_t>(readU32LE(p + 4)) << 32);
}

} // namespace

LpkArchive::~LpkArchive() {
    close();
}

void LpkArchive::close() {
    std::lock_guard<std::mutex> lock(mutex_);
    if (file_ != nullptr) {
        std::fclose(file_);
        file_ = nullptr;
    }
    if (asset_ != nullptr) {
        AAsset_close(asset_);
        asset_ = nullptr;
    }
    hash_table_.clear();
    file_names_.clear();
    entries_.clear();
}

bool LpkArchive::seekAbs(uint64_t offset) const {
    if (file_ != nullptr) {
        return std::fseek(file_, static_cast<long>(offset), SEEK_SET) == 0;
    }
    if (asset_ != nullptr) {
        return AAsset_seek64(asset_, static_cast<off64_t>(offset), SEEK_SET) >= 0;
    }
    return false;
}

size_t LpkArchive::readRaw(void* dst, size_t size) const {
    if (file_ != nullptr) {
        return std::fread(dst, 1, size, file_);
    }
    if (asset_ != nullptr) {
        int n = AAsset_read(asset_, dst, size);
        return n > 0 ? static_cast<size_t>(n) : 0;
    }
    return 0;
}

std::string LpkArchive::normalizePath(const std::string& path) {
    // Matches LPK_GetFile path normalization: backslash -> slash, uppercase ASCII,
    // collapse "./" and repeated "//", capped at 126 characters.
    std::string tmp;
    tmp.reserve(std::min<size_t>(path.size(), 126));
    for (size_t i = 0; i < path.size() && tmp.size() < 126; ++i) {
        unsigned char c = static_cast<unsigned char>(path[i]);
        if (c == '\\') {
            tmp.push_back('/');
        } else if (c >= 'b' && c <= 'y') {
            // Matches LPK_GetFile / LPK packer (unsigned)(c - 98) <= 0x17 ('b'..'y').
            tmp.push_back(static_cast<char>(c - 32));
        } else {
            tmp.push_back(static_cast<char>(c));
        }
    }

    std::string out;
    out.reserve(tmp.size());
    for (size_t i = 0; i < tmp.size(); ++i) {
        char c = tmp[i];
        if (c == '/' && !out.empty() && out.back() == '/') {
            continue;
        }
        if (c == '.' && (out.empty() || out.back() == '/') &&
            i + 1 < tmp.size() && tmp[i + 1] == '/') {
            ++i; // skip "./"
            continue;
        }
        out.push_back(c);
    }
    return out;
}

bool LpkArchive::open(const std::string& path, uint32_t base_offset, AAssetManager* asset_mgr) {
    close();
    std::lock_guard<std::mutex> lock(mutex_);

    file_ = std::fopen(path.c_str(), "rb");
    if (file_ == nullptr && asset_mgr != nullptr) {
        asset_ = AAssetManager_open(asset_mgr, path.c_str(), AASSET_MODE_RANDOM);
    }
    if (file_ == nullptr && asset_ == nullptr) {
        FOX_LOGW("LpkArchive: failed to open %s", path.c_str());
        return false;
    }

    uint8_t header[kLpkHeaderFixedSize]{};
    if (!seekAbs(base_offset) || readRaw(header, kLpkHeaderFixedSize) != kLpkHeaderFixedSize) {
        FOX_LOGE("LpkArchive: header read error in %s", path.c_str());
        return false;
    }

    // If the file starts with a ZIP/APK header ("PK") at offset 0, scan the first 1 MiB
    // for an embedded "LPK\x00\x01" archive (matching tsInitFileRootLPK).
    if (header[0] == 'P' && header[1] == 'K' && base_offset == 0) {
        std::vector<uint8_t> scan_buf(kApkScanReadSize);
        uint32_t found_offset = 0;
        for (uint64_t pos = 0; pos < kApkScanLimit; pos += kApkScanChunkSize) {
            if (!seekAbs(pos) || readRaw(scan_buf.data(), kApkScanReadSize) != kApkScanReadSize) {
                break;
            }
            for (size_t j = 0; j < kApkScanChunkSize; ++j) {
                if (scan_buf[j] == 'L' && scan_buf[j + 1] == 'P' && scan_buf[j + 2] == 'K' &&
                    scan_buf[j + 3] == 0 && scan_buf[j + 4] == 1) {
                    found_offset = static_cast<uint32_t>(pos + j);
                    break;
                }
            }
            if (found_offset != 0) {
                break;
            }
        }
        if (found_offset == 0) {
            FOX_LOGE("LpkArchive: could not locate embedded LPK in %s", path.c_str());
            return false;
        }
        base_offset = found_offset;
        if (!seekAbs(base_offset) || readRaw(header, kLpkHeaderFixedSize) != kLpkHeaderFixedSize) {
            return false;
        }
    }

    if (header[0] != 'L' || header[1] != 'P' || header[2] != 'K') {
        FOX_LOGE("LpkArchive: invalid LPK magic in %s", path.c_str());
        return false;
    }

    const int16_t hash_count = static_cast<int16_t>(readU16LE(header + 6));
    const int16_t file_count = static_cast<int16_t>(readU16LE(header + 10));
    const uint32_t header_total_size = readU32LE(header + 32);

    if (hash_count < 0 || file_count < 0 || header_total_size < kLpkHeaderFixedSize) {
        FOX_LOGE("LpkArchive: malformed LPK header sizes");
        return false;
    }

    const size_t body_size = header_total_size - kLpkHeaderFixedSize;
    std::vector<uint8_t> body(body_size);
    if (body_size > 0 && readRaw(body.data(), body_size) != body_size) {
        FOX_LOGE("LpkArchive: truncated LPK index body");
        return false;
    }

    const size_t hash_bytes = static_cast<size_t>(hash_count) * sizeof(uint32_t);
    const size_t str_offset_bytes = static_cast<size_t>(file_count) * sizeof(uint64_t);
    if (hash_bytes + str_offset_bytes > body_size) {
        FOX_LOGE("LpkArchive: LPK index tables exceed header size");
        return false;
    }

    hash_table_.resize(static_cast<size_t>(hash_count));
    for (int i = 0; i < hash_count; ++i) {
        hash_table_[i] = readU32LE(body.data() + static_cast<size_t>(i) * 4);
    }

    const uint8_t* str_offsets_ptr = body.data() + hash_bytes;
    const size_t str_pool_base = hash_bytes + str_offset_bytes;
    file_names_.resize(static_cast<size_t>(file_count));
    for (int i = 0; i < file_count; ++i) {
        const uint64_t rel = readU64LE(str_offsets_ptr + static_cast<size_t>(i) * 8);
        const size_t abs_in_body = str_pool_base + static_cast<size_t>(rel);
        if (abs_in_body < body_size) {
            const char* s = reinterpret_cast<const char*>(body.data() + abs_in_body);
            const size_t max_len = body_size - abs_in_body;
            const size_t len = strnlen(s, max_len);
            file_names_[i].assign(s, len);
        }
    }

    entries_.resize(static_cast<size_t>(hash_count));
    if (hash_count > 0) {
        const size_t entries_bytes = static_cast<size_t>(hash_count) * sizeof(LpkEntry);
        if (readRaw(entries_.data(), entries_bytes) != entries_bytes) {
            FOX_LOGE("LpkArchive: truncated LPK entry table");
            entries_.clear();
            return false;
        }
        for (auto& entry : entries_) {
            entry.offset += base_offset;
        }
    }

    FOX_LOGI("LpkArchive: opened %s (hashes=%d, files=%d, base=%u)",
             path.c_str(), hash_count, file_count, base_offset);
    return true;
}

int32_t LpkArchive::findFile(const std::string& path, LpkEntry* out_entry) const {
    if (hash_table_.empty() || entries_.empty()) {
        return -1;
    }

    const std::string norm = normalizePath(path);
    uint32_t hash = 0;
    for (unsigned char c : norm) {
        hash = 31u * hash + c;
    }
    const uint32_t key = hash << 7;

    // Binary search for the first hash_table_ entry with (val & 0xFFFFFF80) >= key.
    size_t lo = 0;
    size_t hi = hash_table_.size();
    while (lo + 1 < hi) {
        const size_t mid = (lo + hi) >> 1;
        if (hash_table_[mid] > key) {
            hi = mid;
        } else {
            lo = mid;
        }
    }

    if (hash_table_[lo] == key) {
        if (out_entry != nullptr) {
            *out_entry = entries_[lo];
        }
        return static_cast<int32_t>(lo);
    }

    size_t idx = hi;
    if (idx >= hash_table_.size() || (hash_table_[idx] & 0xFFFFFF80u) != key) {
        return -1;
    }

    while (idx < hash_table_.size() && (hash_table_[idx] & 0xFFFFFF80u) == key) {
        const uint32_t str_idx = hash_table_[idx] & 0x7Fu;
        if (str_idx >= file_names_.size()) {
            return -2;
        }
        if (str_idx == 0 || norm == file_names_[str_idx]) {
            if (out_entry != nullptr) {
                *out_entry = entries_[idx];
            }
            return static_cast<int32_t>(idx);
        }
        ++idx;
    }
    return -1;
}

bool LpkArchive::readFile(const std::string& path, std::vector<uint8_t>* out_data) const {
    if (out_data == nullptr) {
        return false;
    }
    LpkEntry entry{};
    if (findFile(path, &entry) < 0) {
        return false;
    }
    std::lock_guard<std::mutex> lock(mutex_);
    if (!seekAbs(entry.offset)) {
        return false;
    }
    out_data->resize(entry.length);
    if (entry.length == 0) {
        return true;
    }
    return readRaw(out_data->data(), entry.length) == entry.length;
}

FileSystem& FileSystem::instance() {
    static FileSystem fs;
    return fs;
}

void FileSystem::setAssetManager(AAssetManager* mgr, const std::string& apk_path) {
    asset_mgr_ = mgr;
    apk_path_ = apk_path;
    FOX_LOGI("FileSystem: AssetManager set (apk=%s)", apk_path.c_str());
}

void FileSystem::setGamePath(int slot, const std::string& path, int flags) {
    paths_[slot] = path;
    FOX_LOGI("FileSystem: slot %d -> %s (flags=%d)", slot, path.c_str(), flags);
    if (slot == 254) {
        save_dir_ = path;
    } else if (slot == 255) {
        main_lpk_.open(path, static_cast<uint32_t>(flags), asset_mgr_);
    }
}

void FileSystem::setObbFileName(const std::string& name, int flags) {
    obb_name_ = name;
    FOX_LOGI("FileSystem: OBB -> %s (flags=%d)", name.c_str(), flags);
}

const std::string& FileSystem::getGamePath(int slot) const {
    static const std::string kEmpty;
    auto it = paths_.find(slot);
    return it != paths_.end() ? it->second : kEmpty;
}

int64_t FileSystem::getLpkFileInfo(const std::string& name) const {
    LpkEntry entry{};
    if (main_lpk_.findFile(name, &entry) < 0) {
        return 0;
    }
    return (static_cast<int64_t>(entry.offset) << 32) | static_cast<int64_t>(entry.length);
}

bool FileSystem::readFile(const std::string& path, std::vector<uint8_t>* out_data) const {
    if (out_data == nullptr) {
        return false;
    }
    if (main_lpk_.isOpen() && main_lpk_.readFile(path, out_data)) {
        return true;
    }
    if (asset_mgr_ != nullptr) {
        AAsset* asset = AAssetManager_open(asset_mgr_, path.c_str(), AASSET_MODE_BUFFER);
        if (asset != nullptr) {
            const off64_t len = AAsset_getLength64(asset);
            out_data->resize(static_cast<size_t>(len));
            const int n = AAsset_read(asset, out_data->data(), static_cast<size_t>(len));
            AAsset_close(asset);
            return n == len;
        }
    }
    return false;
}

void FileSystem::processAsyncReads() {
    // Async read queue will be wired when tsFOpen/amFsReadQueue are reconstructed.
}

} // namespace fox::am
