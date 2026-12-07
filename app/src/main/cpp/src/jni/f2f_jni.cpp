#include "fox/f2f_app.h"
#include "fox/am_file.h"
#include "fox/gs_main.h"
#include "fox/types.h"

#include <android/asset_manager_jni.h>
#include <jni.h>
#include <string>

namespace fox::f2f {

F2FApp& F2FApp::instance() {
    static F2FApp app;
    return app;
}

void F2FApp::setJavaObject(JNIEnv* env, jobject activity) {
    if (java_activity_ != nullptr) {
        env->DeleteGlobalRef(java_activity_);
        java_activity_ = nullptr;
    }
    if (activity != nullptr) {
        java_activity_ = env->NewGlobalRef(activity);
    }
}

void F2FApp::setAppState(int state) {
    app_state_ = state;
}

void F2FApp::onSegaStateCallback(int state) {
    FOX_LOGI("F2FApp::onSegaStateCallback(%d)", state);
}

void F2FApp::setScreenSize(int width, int height) {
    screen_width_ = width;
    screen_height_ = height;
}

void F2FApp::setScreenDensity(float sx, float sy) {
    scale_x_ = sx;
    scale_y_ = sy;
}

int F2FApp::canHandleBackButtonAtState(int /*state*/) const {
    return 1;
}

} // namespace fox::f2f

namespace {

std::string toStdString(JNIEnv* env, jstring jstr) {
    if (!jstr) {
        return {};
    }
    const char* chars = env->GetStringUTFChars(jstr, nullptr);
    if (!chars) {
        return {};
    }
    std::string out(chars);
    env->ReleaseStringUTFChars(jstr, chars);
    return out;
}

} // namespace

extern "C" {

JNIEXPORT void JNICALL
Java_com_sega_f2fextension_F2FAndroidJNI_SetJavaObj(JNIEnv* env, jclass, jobject activity) {
    fox::f2f::F2FApp::instance().setJavaObject(env, activity);
}

JNIEXPORT void JNICALL
Java_com_sega_f2fextension_F2FAndroidJNI_nativeSetContext(JNIEnv* env, jclass, jobject /*ctx*/, jobject assetMgr) {
    AAssetManager* mgr = assetMgr ? AAssetManager_fromJava(env, assetMgr) : nullptr;
    fox::am::FileSystem::instance().setAssetManager(mgr, "");
}

JNIEXPORT void JNICALL
Java_com_sega_f2fextension_F2FAndroidJNI_nativeSetApkPath(JNIEnv* env, jclass, jstring apkPath) {
    FOX_LOGI("F2FAndroidJNI::nativeSetApkPath(%s)", toStdString(env, apkPath).c_str());
}

JNIEXPORT void JNICALL
Java_com_sega_f2fextension_F2FAndroidJNI_setObbFileName(JNIEnv* env, jclass, jstring name, jint flags) {
    fox::am::FileSystem::instance().setObbFileName(toStdString(env, name), flags);
}

JNIEXPORT void JNICALL
Java_com_sega_f2fextension_F2FAndroidJNI_setAppState(JNIEnv*, jclass, jint state) {
    fox::f2f::F2FApp::instance().setAppState(state);
}

JNIEXPORT void JNICALL
Java_com_sega_f2fextension_F2FAndroidJNI_callBackSegaState(JNIEnv*, jclass, jint state) {
    fox::f2f::F2FApp::instance().onSegaStateCallback(state);
}

JNIEXPORT void JNICALL
Java_com_sega_f2fextension_F2FAndroidJNI_setGLScreenSize(JNIEnv*, jclass, jint width, jint height) {
    fox::gs::MainSys::instance().onScreenResized(width, height);
}

JNIEXPORT void JNICALL
Java_com_sega_f2fextension_F2FAndroidJNI_setScreenSize(JNIEnv*, jclass, jint width, jint height) {
    fox::f2f::F2FApp::instance().setScreenSize(width, height);
}

JNIEXPORT void JNICALL
Java_com_sega_f2fextension_F2FAndroidJNI_setScreenScaleDesity(JNIEnv*, jclass, jfloat sx, jfloat sy) {
    fox::f2f::F2FApp::instance().setScreenDensity(sx, sy);
}

JNIEXPORT jint JNICALL
Java_com_sega_f2fextension_F2FAndroidJNI_canHandleBackButtonAtState(JNIEnv*, jclass, jint state) {
    return fox::f2f::F2FApp::instance().canHandleBackButtonAtState(state);
}

JNIEXPORT jstring JNICALL
Java_com_sega_f2fextension_F2FAndroidJNI_GETSTR(JNIEnv* env, jclass, jint /*id*/) {
    return env->NewStringUTF("");
}

JNIEXPORT void JNICALL
Java_com_sega_f2fextension_F2FAndroidJNI_legalSetUserAge(JNIEnv*, jclass, jint age) {
    fox::f2f::F2FApp::instance().setUserAge(age);
}

JNIEXPORT jint JNICALL
Java_com_sega_f2fextension_F2FAndroidJNI_legalGetUserAge(JNIEnv*, jclass) {
    return fox::f2f::F2FApp::instance().getUserAge();
}

JNIEXPORT void JNICALL
Java_com_sega_f2fextension_F2FAndroidJNI_setupNativeCrashesListener(JNIEnv*, jclass, jstring) {
}

JNIEXPORT void JNICALL
Java_com_sega_f2fextension_F2FAndroidJNI_setSupportNewGGPlayAPI(JNIEnv*, jclass, jboolean) {
}

JNIEXPORT void JNICALL
Java_com_sega_f2fextension_F2FAndroidJNI_setSupportPlayPass(JNIEnv*, jclass) {
}

JNIEXPORT jboolean JNICALL
Java_com_sega_f2fextension_F2FAndroidJNI_useFirebaseFeature(JNIEnv*, jclass) {
    return JNI_FALSE;
}

JNIEXPORT void JNICALL
Java_com_sega_f2fextension_netlibDownloader_nativeOnFinish(
    JNIEnv*, jobject, jint, jint, jint, jstring, jbyteArray) {
}

JNIEXPORT void JNICALL
Java_com_sega_f2fextension_netlibDownloader_nativeOnProgress(
    JNIEnv*, jobject, jint, jint, jlong, jlong, jlong) {
}

} // extern "C"
