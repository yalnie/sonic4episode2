#pragma once

#include <string>

namespace fox::am {

// Audio/SFX manager matching GsSoundPlaySe / foxJniLib.nativePlaySe.
class SoundSystem {
public:
    static SoundSystem& instance();

    bool init();
    void shutdown();

    void playSe(const std::string& se_name);
    void setSeVolume(float volume);
    void setBgmVolume(float volume);

private:
    SoundSystem() = default;

    bool initialized_ = false;
    float se_volume_ = 1.0f;
    float bgm_volume_ = 1.0f;
};

} // namespace fox::am
