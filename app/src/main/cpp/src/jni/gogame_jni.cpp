#include "fox/gs_main.h"

#include <jni.h>

extern "C" {

JNIEXPORT void JNICALL
Java_net_gogame_GoGameJniAdapter_DisplayGGErrorDialog(JNIEnv*, jclass) {
}

JNIEXPORT void JNICALL
Java_net_gogame_GoGameJniAdapter_DisplayNoInternetDialog(JNIEnv*, jclass) {
}

JNIEXPORT jstring JNICALL
Java_net_gogame_GoGameJniAdapter_GetSegaWebsite(JNIEnv* env, jclass, jint /*type*/) {
    return env->NewStringUTF("https://www.sega.com");
}

JNIEXPORT void JNICALL
Java_net_gogame_GoGameJniAdapter_SetGGServiceEnable(JNIEnv*, jclass, jboolean) {
}

JNIEXPORT jint JNICALL
Java_net_gogame_GoGameJniAdapter_getCSSupportType(JNIEnv*, jclass) {
    return 0;
}

JNIEXPORT jstring JNICALL
Java_net_gogame_GoGameJniAdapter_getTextPriceIAP(JNIEnv* env, jclass) {
    return env->NewStringUTF("");
}

JNIEXPORT void JNICALL
Java_net_gogame_GoGameJniAdapter_setGamePause(JNIEnv*, jclass, jboolean paused, jint reason) {
    fox::gs::MainSys::instance().setPaused(paused == JNI_TRUE, reason);
}

JNIEXPORT void JNICALL
Java_net_gogame_GoGameJniAdapter_showCSSupport(JNIEnv*, jclass, jboolean) {
}

} // extern "C"
