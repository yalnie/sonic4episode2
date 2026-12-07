#pragma once

#include <cstdint>
#include <semaphore.h>

namespace fox::am {

// Microsecond timer matching the AMSYS timer struct used by amTimerStart/amTimerEnd.
struct Timer {
    uint64_t start_us = 0;
    uint64_t end_us = 0;
    float target_fps = 60.0f;
    float target_frame_us = 1000000.0f / 60.0f;
    float elapsed_frames = 0.0f; // (elapsed_us * 60.0f) / target_frame_us
    float elapsed_ms = 0.0f;     // (elapsed_us * 1000.0f) / target_frame_us
    float elapsed_sec_ratio = 0.0f;
};

// Alarm/vsync frame limiter matching amAlarmSetTimer/amAlarmWaitTimer.
struct Alarm {
    sem_t sem{};
    Timer timer;
    uint64_t next_deadline_us = 0;
    uint64_t interval_us = 0;
};

uint64_t getTimeMicroseconds();
void timerStart(Timer* timer);
void timerEnd(Timer* timer, bool reset_start);

void alarmInit(Alarm* alarm);
void alarmDestroy(Alarm* alarm);
void alarmSetTimer(Alarm* alarm, uint32_t interval_us);
void alarmSetTimerVSync(Alarm* alarm, float refresh_hz = 60.0f);
void alarmPost(Alarm* alarm);
void alarmClear(Alarm* alarm);
void alarmWaitTimer(Alarm* alarm);

} // namespace fox::am
