#pragma once

#include <jni.h>
#include <string>

namespace fox::f2f {

// Pause reason bitflags matching F2FExtension::App::__f2f_g_flag_pause_reason.
enum PauseReason : uint32_t {
    kPauseBackground = 1u << 0,
    kPauseInactive   = 1u << 1,
    kPauseIntroVideo = 1u << 7,
};

class F2FApp {
public:
    static F2FApp& instance();

    void setJavaObject(JNIEnv* env, jobject activity);
    void setAppState(int state);
    void onSegaStateCallback(int state);

    void setScreenSize(int width, int height);
    void setScreenDensity(float sx, float sy);
    void setUserAge(int age) { user_age_ = age; }
    int getUserAge() const { return user_age_; }

    void setLanguageCode(const std::string& code) { language_code_ = code; }
    const std::string& getLanguageCode() const { return language_code_; }

    int canHandleBackButtonAtState(int state) const;

private:
    F2FApp() = default;

    jobject java_activity_ = nullptr; // global ref
    int app_state_ = 0;
    int screen_width_ = 1920;
    int screen_height_ = 1080;
    float scale_x_ = 1.0f;
    float scale_y_ = 1.0f;
    int user_age_ = 0;
    std::string language_code_ = "en";
};

} // namespace fox::f2f
