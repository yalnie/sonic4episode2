#include "fox/am_sound.h"
#include "fox/types.h"

namespace fox::am {

SoundSystem& SoundSystem::instance() {
    static SoundSystem ss;
    return ss;
}

bool SoundSystem::init() {
    initialized_ = true;
    FOX_LOGI("SoundSystem: initialized");
    return true;
}

void SoundSystem::shutdown() {
    initialized_ = false;
}

void SoundSystem::playSe(const std::string& se_name) {
    if (!initialized_) {
        init();
    }
    FOX_LOGI("SoundSystem::playSe(%s)", se_name.c_str());
}

void SoundSystem::setSeVolume(float volume) {
    se_volume_ = volume;
}

void SoundSystem::setBgmVolume(float volume) {
    bgm_volume_ = volume;
}

} // namespace fox::am
