#include "fox/am_task.h"
#include "fox/am_mem.h"

#include <algorithm>
#include <cstring>

namespace fox::am {

TaskScheduler& TaskScheduler::instance() {
    static TaskScheduler scheduler;
    return scheduler;
}

Task* TaskScheduler::createTask(Task::ProcFn proc,
                                Task::DestructorFn destructor,
                                uint32_t priority,
                                uint32_t group_mask,
                                int16_t pause_level,
                                size_t work_size,
                                const char* name) {
    auto task = std::make_unique<Task>();
    task->name = (name != nullptr) ? name : "";
    task->priority = priority;
    task->group_mask = group_mask;
    task->pause_level = pause_level;
    task->proc = proc;
    task->destructor = destructor;
    if (work_size > 0) {
        task->work = memAllocSystem(work_size);
        if (task->work != nullptr) {
            std::memset(task->work, 0, work_size);
        }
    }

    Task* raw = task.get();
    auto it = std::upper_bound(tasks_.begin(), tasks_.end(), priority,
                               [](uint32_t p, const std::unique_ptr<Task>& existing) {
                                   return p < existing->priority;
                               });
    tasks_.insert(it, std::move(task));
    return raw;
}

void TaskScheduler::destroyTask(Task* task) {
    if (task == nullptr) {
        return;
    }
    task->pending_delete = true;
    if (!executing_) {
        purgeDeleted();
    }
}

void TaskScheduler::clearPriorityRange(uint32_t min_prio, uint32_t max_prio) {
    for (auto& t : tasks_) {
        if (t->priority >= min_prio && t->priority <= max_prio) {
            t->pending_delete = true;
        }
    }
    if (!executing_) {
        purgeDeleted();
    }
}

void TaskScheduler::clearGroup(uint32_t group_mask) {
    for (auto& t : tasks_) {
        if ((t->group_mask & group_mask) != 0) {
            t->pending_delete = true;
        }
    }
    if (!executing_) {
        purgeDeleted();
    }
}

void TaskScheduler::clearAll() {
    for (auto& t : tasks_) {
        t->pending_delete = true;
    }
    if (!executing_) {
        purgeDeleted();
    }
}

void TaskScheduler::purgeDeleted() {
    for (size_t i = 0; i < tasks_.size();) {
        if (tasks_[i]->pending_delete) {
            Task* t = tasks_[i].get();
            if (t->destructor != nullptr) {
                t->destructor(t);
            }
            if (t->work != nullptr) {
                memFreeSystem(t->work);
                t->work = nullptr;
            }
            tasks_.erase(tasks_.begin() + static_cast<ptrdiff_t>(i));
        } else {
            ++i;
        }
    }
}

void TaskScheduler::execute() {
    executing_ = true;
    // Iterate by index because tasks may spawn new tasks during execution.
    for (size_t i = 0; i < tasks_.size(); ++i) {
        Task* t = tasks_[i].get();
        if (t->pending_delete || t->proc == nullptr) {
            continue;
        }
        if (pause_level_ < 0 || pause_level_ < t->pause_level) {
            t->proc(t);
        }
    }
    executing_ = false;
    purgeDeleted();
}

} // namespace fox::am
