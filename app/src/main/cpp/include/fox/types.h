#pragma once

#include <android/log.h>
#include <cstdint>

namespace fox {

#define FOX_LOG_TAG "foxNative"
#define FOX_LOGI(...) __android_log_print(ANDROID_LOG_INFO, FOX_LOG_TAG, __VA_ARGS__)
#define FOX_LOGW(...) __android_log_print(ANDROID_LOG_WARN, FOX_LOG_TAG, __VA_ARGS__)
#define FOX_LOGE(...) __android_log_print(ANDROID_LOG_ERROR, FOX_LOG_TAG, __VA_ARGS__)

} // namespace fox
