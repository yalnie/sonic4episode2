#pragma once

#include <cstdint>
#include <vector>

namespace fox::sy {

struct EvtData {
    using InitFn = void (*)(void* arg);
    using ExitFn = void (*)();
    using ResetFn = void (*)();
    using InitSysFn = void (*)();
    using ExitSysFn = void (*)();

    InitFn init_func = nullptr;
    ExitFn exit_func = nullptr;
    ResetFn reset_func = nullptr;
    InitSysFn init_sys_func = nullptr;
    ExitSysFn exit_sys_func = nullptr;
    int16_t next_evt_id = -1;
    int16_t flags = 0;
};

// Top-level game state machine matching SyInitEvtSys / SyDecideEvt / SyChangeNextEvt.
class EventSystem {
public:
    static EventSystem& instance();

    void init(const std::vector<EvtData>& table, int16_t start_evt_id);
    void decideNext(int16_t evt_id);
    void requestChange();
    void update();

    int16_t currentEvtId() const { return current_evt_id_; }
    int16_t prevEvtId() const { return prev_evt_id_; }
    int16_t nextEvtId() const { return next_evt_id_; }

private:
    EventSystem() = default;

    std::vector<EvtData> table_;
    int16_t current_evt_id_ = 0;
    int16_t prev_evt_id_ = 0;
    int16_t next_evt_id_ = 0;
    bool change_requested_ = false;
};

} // namespace fox::sy
