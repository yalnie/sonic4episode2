#include "fox/am_pad.h"

namespace fox::am {

PadManager& PadManager::instance() {
    static PadManager mgr;
    return mgr;
}

void PadManager::handleSetPadData(int value) {
    if (value < 0) {
        switch (value) {
            case -5:
                android_device_id_ = 1;
                key_ctrl_ = true;
                break;
            case -4:
                android_device_id_ = 0;
                break;
            case -3:
                if (android_device_id_ != 1) {
                    key_ctrl_ = false;
                }
                break;
            case -2:
                key_ctrl_ = true;
                break;
            default:
                break;
        }
        return;
    }

    raw_direct_ = static_cast<uint16_t>(value);
}

void PadManager::setTouchData(int p0, int p1, int p2, int p3) {
    const int packed[kMaxTouchPoints] = {p0, p1, p2, p3};
    for (int i = 0; i < kMaxTouchPoints; ++i) {
        // Packed in _TPPointInfo.GetData(): (sta << 30) | (posX << 15) | posY
        touches_[i].state = (packed[i] >> 30) & 0x3;
        touches_[i].x     = (packed[i] >> 15) & 0x7FFF;
        touches_[i].y     = packed[i] & 0x7FFF;
    }
}

void PadManager::setSensorData(int rotation, float x, float y, float z) {
    sensor_rotation_ = rotation;
    sensor_xyz_[0] = x;
    sensor_xyz_[1] = y;
    sensor_xyz_[2] = z;
}

void PadManager::setHasController(bool connected) {
    has_controller_ = connected;
}

void PadManager::updateFrame() {
    for (int i = 0; i < kMaxPads; ++i) {
        const uint16_t next_direct = (i == 0) ? raw_direct_ : 0;
        const uint16_t prev_direct = pads_[i].direct;

        pads_[i].direct  = next_direct;
        pads_[i].stand   = static_cast<uint16_t>(next_direct & ~prev_direct);
        pads_[i].release = static_cast<uint16_t>(prev_direct & ~next_direct);
        pads_[i].repeat  = pads_[i].stand;
    }
}

const PadState& PadManager::pad(int index) const {
    if (index < 0 || index >= kMaxPads) {
        return pads_[0];
    }
    return pads_[index];
}

} // namespace fox::am
