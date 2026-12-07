#pragma once

#include <cstddef>

namespace fox::am {

// System heap allocation wrappers matching amMemAllocSystem / amMemFreeSystem.
void* memAllocSystem(size_t size);
void memFreeSystem(void* ptr);
void* memAllocAligned(size_t alignment, size_t size);
void memFreeAligned(void* ptr);

} // namespace fox::am
