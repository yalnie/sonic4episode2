#pragma once

#include <cstdint>
#include <mutex>
#include <vector>

namespace fox::ne {

// Reconstructs ne::CConnect::RecvData / NeConRecvData Bluetooth packet framing.
class Connect {
public:
    static constexpr size_t kBufferCapacity = 4096;

    static Connect& instance();

    void reset();
    void recvData(const uint8_t* data, int length);

private:
    Connect() : buffer_(kBufferCapacity, 0) {}

    void dispatchPacket(int32_t packet_type, const uint8_t* payload, int32_t payload_len);

    std::mutex mutex_;
    std::vector<uint8_t> buffer_;
    int32_t read_pos_ = 0;
    int32_t write_pos_ = 0;
};

} // namespace fox::ne
