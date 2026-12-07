#include "fox/net_bt.h"
#include "fox/types.h"

#include <algorithm>
#include <cstring>

namespace fox::ne {

Connect& Connect::instance() {
    static Connect conn;
    return conn;
}

void Connect::reset() {
    std::lock_guard<std::mutex> lock(mutex_);
    read_pos_ = 0;
    write_pos_ = 0;
}

void Connect::recvData(const uint8_t* data, int length) {
    if (data == nullptr || length <= 0) {
        return;
    }

    std::lock_guard<std::mutex> lock(mutex_);

    // Matches ne::CConnect::RecvData: compact unread bytes if incoming chunk overflows 4096.
    if (write_pos_ + length >= static_cast<int32_t>(kBufferCapacity)) {
        const int32_t unread = write_pos_ - read_pos_;
        if (unread > 0 && read_pos_ > 0) {
            std::memmove(buffer_.data(), buffer_.data() + read_pos_, static_cast<size_t>(unread));
        }
        write_pos_ = std::max(0, unread);
        read_pos_ = 0;
    }

    const int32_t space = static_cast<int32_t>(kBufferCapacity) - write_pos_;
    const int32_t to_copy = std::min(length, space);
    if (to_copy <= 0) {
        FOX_LOGW("ne::Connect::recvData: ring buffer full, dropping %d bytes", length);
        return;
    }

    std::memcpy(buffer_.data() + write_pos_, data, static_cast<size_t>(to_copy));
    write_pos_ += to_copy;

    // Parse 8-byte framed packets: [int32_t type][int32_t payload_len][payload...]
    while (read_pos_ + 8 < write_pos_) {
        int32_t pkt_type = 0;
        int32_t payload_len = 0;
        std::memcpy(&pkt_type, buffer_.data() + read_pos_, sizeof(int32_t));
        std::memcpy(&payload_len, buffer_.data() + read_pos_ + 4, sizeof(int32_t));

        if (payload_len < 0 || read_pos_ + 8 + payload_len > write_pos_) {
            break;
        }

        dispatchPacket(pkt_type, buffer_.data() + read_pos_ + 8, payload_len);
        read_pos_ += 8 + payload_len;
    }
}

void Connect::dispatchPacket(int32_t packet_type, const uint8_t* /*payload*/, int32_t payload_len) {
    // Matches NeQuick2pSetRecvData (type > 1) / NeQ2TransSetRecvData (type <= 1).
    FOX_LOGI("ne::Connect: packet type=%d len=%d", packet_type, payload_len);
}

} // namespace fox::ne
