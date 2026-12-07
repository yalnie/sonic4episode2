#pragma once

#include "fox/am_timer.h"

#include <GLES2/gl2.h>
#include <cstdint>

namespace fox::am {

// GLES 2.0 renderer & frame loop matching foxShaderInit / fox_FrameUpdate / fox_FrameRender.
class RenderSystem {
public:
    static RenderSystem& instance();

    void setViewport(int width, int height);
    void onSurfaceCreated();

    void frameUpdate();
    void frameRender();

    int width() const { return width_; }
    int height() const { return height_; }
    bool isShaderInitialized() const { return shader_initialized_; }

private:
    RenderSystem() = default;
    void initShaders();

    int width_ = 0;
    int height_ = 0;
    bool shader_initialized_ = false;
    GLuint base_program_ = 0;
    Alarm frame_alarm_{};
    bool alarm_initialized_ = false;
};

} // namespace fox::am
