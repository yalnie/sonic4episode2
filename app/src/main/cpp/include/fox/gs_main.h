#pragma once

#include <cstdint>

namespace fox::gs {

enum class GameMode : int {
    Logo = 0,
    Title = 2,
    MainMenu = 3,
    InGame = 4,
    SpecialStage = 5,
    Options = 13,
    WorldMap = 14,
};

class MainSys {
public:
    static MainSys& instance();

    void init(int draw_width, int draw_height);
    void shutdown();

    void onEglCreated();
    void onScreenResized(int width, int height);
    void onPause();
    void onResume();

    int updateFrame();
    void renderFrame(int continue_flag);

    // Mirrors fox_IsExitBlocked(): returns 0 on title/menu screens where Back
    // prompts the exit dialog, and non-zero during gameplay/other states.
    int isExitBlocked() const;

    void setPaused(bool paused, int reason);
    void setContinueFlag(int flag) { continue_flag_ = flag; }
    void setLanguageId(int lang_id) { language_id_ = lang_id; }

private:
    MainSys() = default;

    bool initialized_ = false;
    bool egl_ready_ = false;
    bool paused_ = false;
    int draw_width_ = 1280;
    int draw_height_ = 720;
    int screen_width_ = 1920;
    int screen_height_ = 1080;
    int continue_flag_ = 0;
    int language_id_ = 1; // 0=ja, 1=en, ...
    uint16_t current_event_id_ = static_cast<uint16_t>(GameMode::Title);
};

} // namespace fox::gs
