#include "fox/am_draw.h"
#include "fox/am_file.h"
#include "fox/am_pad.h"
#include "fox/am_shader.h"
#include "fox/am_task.h"
#include "fox/sy_evt.h"
#include "fox/types.h"

namespace fox::am {

RenderSystem& RenderSystem::instance() {
    static RenderSystem rs;
    return rs;
}

void RenderSystem::setViewport(int width, int height) {
    width_ = width;
    height_ = height;
    if (width > 0 && height > 0) {
        glViewport(0, 0, width, height);
    }
}

void RenderSystem::onSurfaceCreated() {
    // EGL context was recreated; shaders must be recompiled.
    shader_initialized_ = false;
    base_program_ = 0;
    if (!alarm_initialized_) {
        alarmInit(&frame_alarm_);
        alarmSetTimerVSync(&frame_alarm_, 60.0f);
        alarm_initialized_ = true;
    }
}

void RenderSystem::initShaders() {
    if (shader_initialized_) {
        return;
    }
    shader_initialized_ = true;

    std::vector<uint8_t> vs_raw;
    std::vector<uint8_t> ps_raw;
    auto& fs = FileSystem::instance();
    if (!fs.readFile("NNGLES20SHADER/nnbase_vs.vsh", &vs_raw) ||
        !fs.readFile("NNGLES20SHADER/nnbase_ps.psh", &ps_raw)) {
        FOX_LOGW("RenderSystem: base shader files not loaded yet (LPK not ready)");
        return;
    }

    const std::string vs_clean = stripShaderComments(
        reinterpret_cast<const char*>(vs_raw.data()), vs_raw.size());
    const std::string ps_clean = stripShaderComments(
        reinterpret_cast<const char*>(ps_raw.data()), ps_raw.size());
    FOX_LOGI("RenderSystem: loaded nnbase_vs (%zu bytes) and nnbase_ps (%zu bytes)",
             vs_clean.size(), ps_clean.size());
}

void RenderSystem::frameUpdate() {
    if (alarm_initialized_) {
        alarmWaitTimer(&frame_alarm_);
    }
    sy::EventSystem::instance().update();
    TaskScheduler::instance().execute();
}

void RenderSystem::frameRender() {
    initShaders();
    if (width_ > 0 && height_ > 0) {
        glViewport(0, 0, width_, height_);
    }
    glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
    glClear(GL_COLOR_BUFFER_BIT | GL_DEPTH_BUFFER_BIT);
}

} // namespace fox::am
