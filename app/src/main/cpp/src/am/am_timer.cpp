#include "fox/am_timer.h"

#include <ctime>
#include <sys/time.h>
#include <unistd.h>

namespace fox::am {

uint64_t getTimeMicroseconds() {
    struct timeval tv{};
    gettimeofday(&tv, nullptr);
    return static_cast<uint64_t>(tv.tv_sec) * 1000000ULL +
           static_cast<uint64_t>(tv.tv_usec);
}

void timerStart(Timer* timer) {
    if (timer == nullptr) {
        return;
    }
    timer->start_us = getTimeMicroseconds();
}

void timerEnd(Timer* timer, bool reset_start) {
    if (timer == nullptr) {
        return;
    }
    const uint64_t now = getTimeMicroseconds();
    timer->end_us = now;
    if (now >= timer->start_us && timer->target_frame_us > 0.0f) {
        const float dt = static_cast<float>(now - timer->start_us);
        timer->elapsed_sec_ratio = (dt * 1000000.0f) / timer->target_frame_us;
        timer->elapsed_frames = (dt * 60.0f) / timer->target_frame_us;
        timer->elapsed_ms = (dt * 1000.0f) / timer->target_frame_us;
        if (reset_start) {
            timer->start_us = now;
        }
    }
}

void alarmInit(Alarm* alarm) {
    if (alarm == nullptr) {
        return;
    }
    sem_init(&alarm->sem, 0, 0);
}

void alarmDestroy(Alarm* alarm) {
    if (alarm == nullptr) {
        return;
    }
    sem_destroy(&alarm->sem);
}

void alarmSetTimer(Alarm* alarm, uint32_t interval_us) {
    if (alarm == nullptr) {
        return;
    }
    const uint64_t now = getTimeMicroseconds();
    alarm->timer.start_us = now;
    alarm->next_deadline_us = now + interval_us;
    alarm->interval_us = interval_us;
}

void alarmSetTimerVSync(Alarm* alarm, float refresh_hz) {
    const float hz = (refresh_hz > 1.0f) ? refresh_hz : 60.0f;
    const uint32_t interval_us = static_cast<uint32_t>(1000000.0f / hz);
    alarmSetTimer(alarm, interval_us);
}

void alarmPost(Alarm* alarm) {
    if (alarm != nullptr) {
        sem_post(&alarm->sem);
    }
}

void alarmClear(Alarm* alarm) {
    if (alarm == nullptr) {
        return;
    }
    while (sem_trywait(&alarm->sem) == 0) {
    }
}

void alarmWaitTimer(Alarm* alarm) {
    if (alarm == nullptr || alarm->next_deadline_us == 0) {
        return;
    }
    timerEnd(&alarm->timer, true);
    const uint64_t now = alarm->timer.end_us;
    if (alarm->next_deadline_us > now) {
        const uint64_t remaining_us = alarm->next_deadline_us - now;
        if (alarm->interval_us > 0 && remaining_us <= alarm->interval_us) {
            usleep(static_cast<useconds_t>(remaining_us));
        }
        alarm->next_deadline_us += alarm->interval_us;
    } else {
        alarm->next_deadline_us = now + alarm->interval_us;
    }
}

} // namespace fox::am
