#include "fox/gs_main.h"
#include "fox/am_draw.h"
#include "fox/am_pad.h"
#include "fox/am_sound.h"
#include "fox/am_task.h"
#include "fox/types.h"

#include <GLES2/gl2.h>

namespace fox::gs {

MainSys& MainSys::instance() {
    static MainSys sys;
    return sys;
}

void MainSys::init(int draw_width, int draw_height) {
    draw_width_ = draw_width;
    draw_height_ = draw_height;
    am::RenderSystem::instance().setViewport(draw_width, draw_height);
    am::SoundSystem::instance().init();
    initialized_ = true;
    FOX_LOGI("MainSys::init(%dx%d)", draw_width, draw_height);
}

void MainSys::shutdown() {
    am::TaskScheduler::instance().clearAll();
    am::SoundSystem::instance().shutdown();
    initialized_ = false;
    egl_ready_ = false;
    FOX_LOGI("MainSys::shutdown()");
}

void MainSys::onEglCreated() {
    egl_ready_ = true;
    am::RenderSystem::instance().onSurfaceCreated();
    FOX_LOGI("MainSys::onEglCreated()");
}

void MainSys::onScreenResized(int width, int height) {
    screen_width_ = width;
    screen_height_ = height;
    am::RenderSystem::instance().setViewport(width, height);
}

void MainSys::onPause() {
    paused_ = true;
}

void MainSys::onResume() {
    paused_ = false;
}

int MainSys::updateFrame() {
    if (!initialized_ || paused_) {
        return 0;
    }
    am::PadManager::instance().updateFrame();
    am::RenderSystem::instance().frameUpdate();
    return 1;
}

void MainSys::renderFrame(int continue_flag) {
    continue_flag_ = continue_flag;
    if (!egl_ready_) {
        return;
    }
    am::RenderSystem::instance().frameRender();
}

int MainSys::isExitBlocked() const {
    // Matches fox_IsExitBlocked(): exit dialog allowed on states 2, 3, 13, 14.
    switch (current_event_id_) {
        case 2:
        case 3:
        case 13:
        case 14:
            return 0;
        default:
            return 1;
    }
}

void MainSys::setPaused(bool paused, int /*reason*/) {
    paused_ = paused;
}

} // namespace fox::gs
