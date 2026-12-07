#pragma once

#include <cstdint>
#include <pthread.h>
#include <semaphore.h>

namespace fox::am {

// Recursive mutex wrapper matching amMutexCreate / Lock / Trylock / Unlock / Delete.
class Mutex {
public:
    Mutex();
    ~Mutex();

    Mutex(const Mutex&) = delete;
    Mutex& operator=(const Mutex&) = delete;

    void lock();
    bool tryLock();
    void unlock();
    pthread_mutex_t* nativeHandle() { return &mutex_; }

private:
    pthread_mutex_t mutex_{};
    bool initialized_ = false;
};

class MutexGuard {
public:
    explicit MutexGuard(Mutex& m) : mutex_(m) { mutex_.lock(); }
    ~MutexGuard() { mutex_.unlock(); }

    MutexGuard(const MutexGuard&) = delete;
    MutexGuard& operator=(const MutexGuard&) = delete;

private:
    Mutex& mutex_;
};

// Condition variable wrapper matching amCondVarCreate / Delete.
class CondVar {
public:
    CondVar();
    ~CondVar();

    CondVar(const CondVar&) = delete;
    CondVar& operator=(const CondVar&) = delete;

    void wait(Mutex& m);
    void signal();
    void broadcast();

private:
    pthread_cond_t cond_{};
    bool initialized_ = false;
};

// POSIX semaphore wrapper matching amSemCreate / amSemTimedWait.
class Semaphore {
public:
    explicit Semaphore(unsigned int initial_value = 0);
    ~Semaphore();

    Semaphore(const Semaphore&) = delete;
    Semaphore& operator=(const Semaphore&) = delete;

    void post();
    void wait();
    bool tryWait();
    bool timedWaitMs(uint32_t timeout_ms);

private:
    sem_t sem_{};
    bool initialized_ = false;
};

// Interrupt-safe millisecond sleep matching amThreadSleep.
void threadSleepMs(int ms);

} // namespace fox::am
