#pragma once

#include <array>
#include <cstdint>

namespace fox::am {

constexpr int kMaxPads = 4;
constexpr int kMaxTouchPoints = 4;

// Bitmask constants matching s_remapKey in foxJniLib.java and AoPadStand/GmPadStand.
enum PadButton : uint16_t {
    kPadUp      = 1u << 0,
    kPadDown    = 1u << 1,
    kPadLeft    = 1u << 2,
    kPadRight   = 1u << 3,
    kPadY       = 1u << 4,
    kPadA       = 1u << 5,
    kPadX       = 1u << 6,
    kPadB       = 1u << 7,
    kPadL1      = 1u << 8,
    kPadR1      = 1u << 9,
    kPadL2      = 1u << 10,
    kPadR2      = 1u << 11,
    kPadL3      = 1u << 12,
    kPadR3      = 1u << 13,
    kPadBack    = 1u << 14, // 0x4000: Menu back / In-stage pause
    kPadStart   = 1u << 15, // 0x8000: Start / Confirm
};

struct PadState {
    uint16_t direct = 0;  // Currently held buttons
    uint16_t stand = 0;   // Newly pressed this frame (direct & ~prevDirect)
    uint16_t release = 0; // Newly released this frame (prevDirect & ~direct)
    uint16_t repeat = 0;
};

struct TouchPoint {
    int state = 0;
    int x = 0;
    int y = 0;
};

class PadManager {
public:
    static PadManager& instance();

    void handleSetPadData(int value);
    void setTouchData(int p0, int p1, int p2, int p3);
    void setSensorData(int rotation, float x, float y, float z);
    void setHasController(bool connected);
    void updateFrame();

    const PadState& pad(int index = 0) const;
    bool isKeyCtrl() const { return key_ctrl_; }
    bool isShieldDevice() const { return android_device_id_ == 1; }
    bool hasController() const { return has_controller_; }

private:
    PadManager() = default;

    std::array<PadState, kMaxPads> pads_{};
    std::array<TouchPoint, kMaxTouchPoints> touches_{};
    uint16_t raw_direct_ = 0;
    int android_device_id_ = 0;
    bool key_ctrl_ = false;
    bool has_controller_ = false;
    int sensor_rotation_ = 0;
    float sensor_xyz_[3] = {0.0f, 0.0f, 0.0f};
};

} // namespace fox::am
