#pragma once

#include <cstdint>
#include <functional>
#include <memory>
#include <string>
#include <vector>

namespace fox::am {

struct Task {
    using ProcFn = void (*)(Task* task);
    using DestructorFn = void (*)(Task* task);

    std::string name;
    uint32_t priority = 0;
    uint32_t group_mask = 0;
    int16_t pause_level = 0;
    bool pending_delete = false;

    ProcFn proc = nullptr;
    DestructorFn destructor = nullptr;
    void* work = nullptr;
};

// Priority-sorted cooperative task scheduler matching amTask* / mtTask*.
class TaskScheduler {
public:
    static TaskScheduler& instance();

    Task* createTask(Task::ProcFn proc,
                     Task::DestructorFn destructor,
                     uint32_t priority,
                     uint32_t group_mask,
                     int16_t pause_level,
                     size_t work_size,
                     const char* name);

    void destroyTask(Task* task);
    void clearPriorityRange(uint32_t min_prio, uint32_t max_prio);
    void clearGroup(uint32_t group_mask);
    void clearAll();

    void setPauseLevel(int16_t level) { pause_level_ = level; }
    int16_t pauseLevel() const { return pause_level_; }

    void execute();

private:
    TaskScheduler() = default;
    void purgeDeleted();

    std::vector<std::unique_ptr<Task>> tasks_;
    int16_t pause_level_ = -1;
    bool executing_ = false;
};

} // namespace fox::am
