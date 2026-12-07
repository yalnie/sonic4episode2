#pragma once

#include <android/asset_manager.h>
#include <cstdint>
#include <cstdio>
#include <mutex>
#include <string>
#include <unordered_map>
#include <vector>

namespace fox::am {

// 16-byte file table entry stored after the LPK header.
// Matches LPK_GetFile / tsInitFileRootLPK in libfox.so.c.
struct LpkEntry {
    uint32_t offset = 0;     // Absolute byte offset inside archive/APK
    uint32_t length = 0;     // File byte length
    uint32_t reserved0 = 0;
    uint32_t reserved1 = 0;
};
static_assert(sizeof(LpkEntry) == 16, "LpkEntry must match 16-byte on-disk record");

// Reader for Mineloader LPK archives (either standalone data.obb or embedded inside an APK/ZIP).
class LpkArchive {
public:
    LpkArchive() = default;
    ~LpkArchive();

    LpkArchive(const LpkArchive&) = delete;
    LpkArchive& operator=(const LpkArchive&) = delete;

    bool open(const std::string& path, uint32_t base_offset, AAssetManager* asset_mgr);
    void close();

    bool isOpen() const { return file_ != nullptr || asset_ != nullptr; }

    // Looks up a path inside the LPK index. Returns entry index (>= 0) on success,
    // or negative error code (-1 not found, -2 invalid string index) on failure.
    int32_t findFile(const std::string& path, LpkEntry* out_entry) const;

    // Reads a file's bytes from the archive into out_data.
    bool readFile(const std::string& path, std::vector<uint8_t>* out_data) const;

private:
    bool seekAbs(uint64_t offset) const;
    size_t readRaw(void* dst, size_t size) const;
    static std::string normalizePath(const std::string& path);

    mutable std::mutex mutex_;
    std::FILE* file_ = nullptr;
    AAsset* asset_ = nullptr;
    std::vector<uint32_t> hash_table_;
    std::vector<std::string> file_names_;
    std::vector<LpkEntry> entries_;
};

// Maps foxJniLib.SetGamePath(slot, path, flag) slots:
//   255 -> root OBB/LPK file ("data.obb" or external OBB path)
//   254 -> app internal filesDir ("/data/user/0/.../files/")
//     0 -> external OBB directory ("/storage/emulated/0/Android/obb/.../")
class FileSystem {
public:
    static FileSystem& instance();

    void setAssetManager(AAssetManager* mgr, const std::string& apk_path);
    void setGamePath(int slot, const std::string& path, int flags);
    void setObbFileName(const std::string& name, int flags);

    const std::string& getGamePath(int slot) const;
    const std::string& getSaveDir() const { return save_dir_; }

    // Packs (offset << 32) | (length & 0xFFFFFFFF) for foxJniLib.GetLPKFileInfo.
    int64_t getLpkFileInfo(const std::string& name) const;
    bool readFile(const std::string& path, std::vector<uint8_t>* out_data) const;
    void processAsyncReads();

private:
    FileSystem() = default;

    AAssetManager* asset_mgr_ = nullptr;
    std::string apk_path_;
    std::string obb_name_;
    std::string save_dir_;
    std::unordered_map<int, std::string> paths_;
    LpkArchive main_lpk_;
};

} // namespace fox::am
