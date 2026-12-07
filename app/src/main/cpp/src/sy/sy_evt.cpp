#include "fox/sy_evt.h"

namespace fox::sy {

EventSystem& EventSystem::instance() {
    static EventSystem sys;
    return sys;
}

void EventSystem::init(const std::vector<EvtData>& table, int16_t start_evt_id) {
    table_ = table;
    current_evt_id_ = 0;
    prev_evt_id_ = 0;
    next_evt_id_ = 0;
    change_requested_ = false;
    if (start_evt_id >= 1 && static_cast<size_t>(start_evt_id) < table_.size()) {
        next_evt_id_ = start_evt_id;
    }
}

void EventSystem::decideNext(int16_t evt_id) {
    if (evt_id >= 1 && static_cast<size_t>(evt_id) < table_.size()) {
        next_evt_id_ = evt_id;
    }
}

void EventSystem::requestChange() {
    change_requested_ = true;
}

void EventSystem::update() {
    if (!change_requested_) {
        return;
    }
    change_requested_ = false;

    if (static_cast<size_t>(current_evt_id_) < table_.size()) {
        const EvtData& cur = table_[static_cast<size_t>(current_evt_id_)];
        if (cur.exit_func != nullptr) {
            cur.exit_func();
        }
        if (cur.exit_sys_func != nullptr) {
            cur.exit_sys_func();
        }
    }

    prev_evt_id_ = current_evt_id_;
    current_evt_id_ = next_evt_id_;
    next_evt_id_ = -1;

    if (static_cast<size_t>(current_evt_id_) < table_.size()) {
        const EvtData& next = table_[static_cast<size_t>(current_evt_id_)];
        if (next.flags <= 0 && next.next_evt_id >= 0) {
            next_evt_id_ = next.next_evt_id;
        }
        if (next.init_sys_func != nullptr) {
            next.init_sys_func();
        }
        if (next.init_func != nullptr) {
            next.init_func(nullptr);
        }
    }
}

} // namespace fox::sy
