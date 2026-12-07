#pragma once

#include <android/asset_manager.h>
#include <cstdint>
#include <string>
#include <unordered_map>

namespace fox::am {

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
    // Packs (offset << 32) | (length & 0xFFFFFFFF) for foxJniLib.GetLPKFileInfo.
    int64_t getLpkFileInfo(const std::string& name) const;
    void processAsyncReads();

private:
    FileSystem() = default;

    AAssetManager* asset_manager_ = nullptr;
    std::string apk_path_;
    std::string obb_file_name_;
    std::unordered_map<int, std::string> paths_;
};

} // namespace fox::am
