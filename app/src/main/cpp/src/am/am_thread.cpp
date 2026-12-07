#include "fox/am_thread.h"

#include <cerrno>
#include <ctime>

namespace fox::am {

Mutex::Mutex() {
    pthread_mutexattr_t attr{};
    if (pthread_mutexattr_init(&attr) == 0) {
        // Matches amMutexCreate: PTHREAD_MUTEX_RECURSIVE (1 on Bionic).
        pthread_mutexattr_settype(&attr, PTHREAD_MUTEX_RECURSIVE);
        initialized_ = (pthread_mutex_init(&mutex_, &attr) == 0);
        pthread_mutexattr_destroy(&attr);
    }
}

Mutex::~Mutex() {
    if (initialized_) {
        pthread_mutex_destroy(&mutex_);
        initialized_ = false;
    }
}

void Mutex::lock() {
    if (initialized_) {
        pthread_mutex_lock(&mutex_);
    }
}

bool Mutex::tryLock() {
    return initialized_ && pthread_mutex_trylock(&mutex_) == 0;
}

void Mutex::unlock() {
    if (initialized_) {
        pthread_mutex_unlock(&mutex_);
    }
}

CondVar::CondVar() {
    pthread_condattr_t attr{};
    if (pthread_condattr_init(&attr) == 0) {
        initialized_ = (pthread_cond_init(&cond_, &attr) == 0);
        pthread_condattr_destroy(&attr);
    }
}

CondVar::~CondVar() {
    if (initialized_) {
        pthread_cond_destroy(&cond_);
        initialized_ = false;
    }
}

void CondVar::wait(Mutex& m) {
    if (initialized_) {
        pthread_cond_wait(&cond_, m.nativeHandle());
    }
}

void CondVar::signal() {
    if (initialized_) {
        pthread_cond_signal(&cond_);
    }
}

void CondVar::broadcast() {
    if (initialized_) {
        pthread_cond_broadcast(&cond_);
    }
}

Semaphore::Semaphore(unsigned int initial_value) {
    initialized_ = (sem_init(&sem_, 0, initial_value) == 0);
}

Semaphore::~Semaphore() {
    if (initialized_) {
        sem_destroy(&sem_);
        initialized_ = false;
    }
}

void Semaphore::post() {
    if (initialized_) {
        sem_post(&sem_);
    }
}

void Semaphore::wait() {
    if (!initialized_) {
        return;
    }
    while (sem_wait(&sem_) != 0 && errno == EINTR) {
    }
}

bool Semaphore::tryWait() {
    return initialized_ && sem_trywait(&sem_) == 0;
}

bool Semaphore::timedWaitMs(uint32_t timeout_ms) {
    if (!initialized_) {
        return false;
    }
    struct timespec ts{};
    clock_gettime(CLOCK_REALTIME, &ts);
    ts.tv_sec += static_cast<time_t>(timeout_ms / 1000);
    ts.tv_nsec += static_cast<long>((timeout_ms % 1000) * 1000000L);
    if (ts.tv_nsec >= 1000000000L) {
        ts.tv_sec += 1;
        ts.tv_nsec -= 1000000000L;
    }
    while (sem_timedwait(&sem_, &ts) != 0) {
        if (errno != EINTR) {
            return false;
        }
    }
    return true;
}

void threadSleepMs(int ms) {
    if (ms <= 0) {
        return;
    }
    struct timespec req{};
    struct timespec rem{};
    req.tv_sec = ms / 1000;
    req.tv_nsec = static_cast<long>(ms % 1000) * 1000000L;
    while (nanosleep(&req, &rem) != 0 && errno == EINTR) {
        req = rem;
    }
}

} // namespace fox::am
