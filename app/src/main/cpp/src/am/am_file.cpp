#include "fox/am_file.h"
#include "fox/types.h"

namespace fox::am {

FileSystem& FileSystem::instance() {
    static FileSystem fs;
    return fs;
}

void FileSystem::setAssetManager(AAssetManager* mgr, const std::string& apk_path) {
    asset_manager_ = mgr;
    apk_path_ = apk_path;
    FOX_LOGI("FileSystem: apk_path=%s asset_manager=%p", apk_path_.c_str(), static_cast<void*>(mgr));
}

void FileSystem::setGamePath(int slot, const std::string& path, int flags) {
    paths_[slot] = path;
    FOX_LOGI("FileSystem: slot %d -> %s (flags=%d)", slot, path.c_str(), flags);
}

void FileSystem::setObbFileName(const std::string& name, int flags) {
    obb_file_name_ = name;
    FOX_LOGI("FileSystem: obb=%s (flags=%d)", name.c_str(), flags);
}

const std::string& FileSystem::getGamePath(int slot) const {
    static const std::string kEmpty;
    auto it = paths_.find(slot);
    return (it != paths_.end()) ? it->second : kEmpty;
}

int64_t FileSystem::getLpkFileInfo(const std::string& name) const {
    // TODO: Parse LPK index inside data.obb and return (offset << 32) | length.
    (void)name;
    return 0;
}

void FileSystem::processAsyncReads() {
    // TODO: Worker loop for foxFile async I/O queue.
}

} // namespace fox::am
