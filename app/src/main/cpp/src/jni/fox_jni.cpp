#include "fox/am_file.h"
#include "fox/am_pad.h"
#include "fox/am_sound.h"
#include "fox/gs_main.h"
#include "fox/net_bt.h"
#include "fox/types.h"

#include <jni.h>
#include <string>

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
Java_com_mineloader_fox_foxJniLib_init(JNIEnv*, jclass, jint drawWidth, jint drawHeight) {
    fox::gs::MainSys::instance().init(drawWidth, drawHeight);
}

JNIEXPORT void JNICALL
Java_com_mineloader_fox_foxJniLib_Release(JNIEnv*, jclass) {
    fox::gs::MainSys::instance().shutdown();
}

JNIEXPORT void JNICALL
Java_com_mineloader_fox_foxJniLib_DrawEGLCreated(JNIEnv*, jclass) {
    fox::gs::MainSys::instance().onEglCreated();
}

JNIEXPORT void JNICALL
Java_com_mineloader_fox_foxJniLib_DrawFrame(JNIEnv*, jclass, jint continueFlag) {
    fox::gs::MainSys::instance().renderFrame(continueFlag);
}

JNIEXPORT jint JNICALL
Java_com_mineloader_fox_foxJniLib_GameProcess(JNIEnv*, jclass) {
    return fox::gs::MainSys::instance().updateFrame();
}

JNIEXPORT void JNICALL
Java_com_mineloader_fox_foxJniLib_FileProcess(JNIEnv*, jclass) {
    fox::am::FileSystem::instance().processAsyncReads();
}

JNIEXPORT void JNICALL
Java_com_mineloader_fox_foxJniLib_SetGamePath(JNIEnv* env, jclass, jint slot, jstring path, jint flags) {
    fox::am::FileSystem::instance().setGamePath(slot, toStdString(env, path), flags);
}

JNIEXPORT jlong JNICALL
Java_com_mineloader_fox_foxJniLib_coreGetLPKFileInfo(JNIEnv* env, jclass, jstring name) {
    return fox::am::FileSystem::instance().getLpkFileInfo(toStdString(env, name));
}

JNIEXPORT void JNICALL
Java_com_mineloader_fox_foxJniLib_SetLanguageId(JNIEnv*, jclass, jint langId) {
    fox::gs::MainSys::instance().setLanguageId(langId);
}

JNIEXPORT void JNICALL
Java_com_mineloader_fox_foxJniLib_SetContinueFlag(JNIEnv*, jclass, jint flag) {
    fox::gs::MainSys::instance().setContinueFlag(flag);
}

JNIEXPORT void JNICALL
Java_com_mineloader_fox_foxJniLib_SetPadData(JNIEnv*, jclass, jint value) {
    fox::am::PadManager::instance().handleSetPadData(value);
}

JNIEXPORT void JNICALL
Java_com_mineloader_fox_foxJniLib_HasController(JNIEnv*, jclass, jint connected) {
    fox::am::PadManager::instance().setHasController(connected == 1);
}

JNIEXPORT void JNICALL
Java_com_mineloader_fox_foxJniLib_SetSensorData(JNIEnv*, jclass, jint rotation, jfloat x, jfloat y, jfloat z) {
    fox::am::PadManager::instance().setSensorData(rotation, x, y, z);
}

JNIEXPORT void JNICALL
Java_com_mineloader_fox_foxJniLib_SetTPData(JNIEnv*, jclass, jint p0, jint p1, jint p2, jint p3) {
    fox::am::PadManager::instance().setTouchData(p0, p1, p2, p3);
}

JNIEXPORT void JNICALL
Java_com_mineloader_fox_foxJniLib_pauseEvent(JNIEnv*, jclass) {
    fox::gs::MainSys::instance().onPause();
}

JNIEXPORT void JNICALL
Java_com_mineloader_fox_foxJniLib_resumeEvent(JNIEnv*, jclass) {
    fox::gs::MainSys::instance().onResume();
}

JNIEXPORT jint JNICALL
Java_com_mineloader_fox_foxJniLib_IsExitBlock(JNIEnv*, jclass) {
    return fox::gs::MainSys::instance().isExitBlocked();
}

JNIEXPORT jboolean JNICALL
Java_com_mineloader_fox_foxJniLib_IsLiteVersion(JNIEnv*, jclass) {
    return JNI_FALSE;
}

JNIEXPORT jboolean JNICALL
Java_com_mineloader_fox_foxJniLib_IsTegra3Version(JNIEnv*, jclass) {
    return JNI_FALSE;
}

JNIEXPORT jint JNICALL
Java_com_mineloader_fox_foxJniLib_GetBuildTarget(JNIEnv*, jclass) {
    return 0;
}

JNIEXPORT jint JNICALL
Java_com_mineloader_fox_foxJniLib_GetMarketTarget(JNIEnv*, jclass) {
    return 0;
}

JNIEXPORT jint JNICALL
Java_com_mineloader_fox_foxJniLib_GetTweetClearRings(JNIEnv*, jclass) {
    return 0;
}

JNIEXPORT void JNICALL
Java_com_mineloader_fox_foxJniLib_nativePlaySe(JNIEnv* env, jclass, jstring name) {
    fox::am::SoundSystem::instance().playSe(toStdString(env, name));
}

JNIEXPORT void JNICALL
Java_com_mineloader_fox_bluetoothservice_RecvData(JNIEnv* env, jclass, jint length, jbyteArray data) {
    if (data == nullptr || length <= 0) {
        return;
    }
    jbyte* bytes = env->GetByteArrayElements(data, nullptr);
    if (bytes != nullptr) {
        fox::ne::Connect::instance().recvData(reinterpret_cast<const uint8_t*>(bytes), length);
        env->ReleaseByteArrayElements(data, bytes, JNI_ABORT);
    }
}

} // extern "C"
