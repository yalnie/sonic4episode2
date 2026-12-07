cmake_minimum_required(VERSION 3.22.1)
project(fox_recompiled LANGUAGES CXX)

set(CMAKE_CXX_STANDARD 17)
set(CMAKE_CXX_STANDARD_REQUIRED ON)
set(CMAKE_CXX_EXTENSIONS OFF)

add_library(fox_recompiled SHARED
    src/am/am_pad.cpp
    src/am/am_file.cpp
    src/am/am_mem.cpp
    src/am/am_thread.cpp
    src/am/am_timer.cpp
    src/am/am_shader.cpp
    src/am/am_task.cpp
    src/am/am_draw.cpp
    src/am/am_sound.cpp
    src/nn/nn_math.cpp
    src/sy/sy_evt.cpp
    src/net/net_bt.cpp
    src/gs/gs_main.cpp
    src/jni/fox_jni.cpp
    src/jni/f2f_jni.cpp
    src/jni/gogame_jni.cpp
)

target_include_directories(fox_recompiled PRIVATE
    ${CMAKE_CURRENT_SOURCE_DIR}/include
)

target_compile_options(fox_recompiled PRIVATE
    -Wall
    -Wextra
    -Wno-unused-parameter
)

find_library(log-lib log)
find_library(android-lib android)
find_library(gles2-lib GLESv2)
find_library(egl-lib EGL)
find_library(z-lib z)
find_library(opensles-lib OpenSLES)

target_link_libraries(fox_recompiled
    ${log-lib}
    ${android-lib}
    ${gles2-lib}
    ${egl-lib}
    ${z-lib}
    ${opensles-lib}
)
