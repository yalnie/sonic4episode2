#include "fox/am_mem.h"

#include <cstdlib>

namespace fox::am {

void* memAllocSystem(size_t size) {
    return std::malloc(size > 0 ? size : 1);
}

void memFreeSystem(void* ptr) {
    std::free(ptr);
}

void* memAllocAligned(size_t alignment, size_t size) {
    void* ptr = nullptr;
    const size_t align = alignment < sizeof(void*) ? sizeof(void*) : alignment;
    if (posix_memalign(&ptr, align, size > 0 ? size : align) != 0) {
        return nullptr;
    }
    return ptr;
}

void memFreeAligned(void* ptr) {
    std::free(ptr);
}

} // namespace fox::am
