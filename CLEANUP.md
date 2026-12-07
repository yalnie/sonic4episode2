# Sonic 4 Episode 2 – cleaned base (from `sonic4episode2`, SEGA Forever 3.0.0 / vc 109)

Original `../sonic4episode2` is untouched. NOT yet build-verified (no Android SDK in this Termux env).

## Done
- Layout: `lib/` -> `jniLibs/`; `.aidl` -> `aidl/` (generated IGTController*.java removed); apk junk (META-INF, dexopt, kotlin builtins, stamp, DebugProbes) and `libfox.so.c` Ghidra dumps -> `_reference/`.
- Removed ~3,900 decompiled library sources, replaced by Gradle deps (androidx appcompat/constraintlayout, material, gson, jsr305, commons-io/lang3, cz.msebera httpclient) or dropped as unused (glide, twitter4j, signpost, guava, gdata, installreferrer, j$, multidex, work/room/startup, dead com.openfeint).
- Decompiler artifacts fixed: inlined Kotlin constants (UByte/UShort/WorkQueueKt/DurationKt/...) -> literals, `j$.*` -> `java.*`, stale per-module `R`/`BuildConfig` -> app `R`, BuildConfig fields -> `buildConfigField`.
- Manifest: removed library-injected entries (work/room/startup providers, stamp meta-data), `appComponentFactory="whateverString"`, `testOnly`, package/version attrs (now in Gradle). MultiDex call removed.
- Normalised `\r\r\n` line endings; Gradle modernised (AGP 8.10.1, settings with repositories, `.gitignore`).

## Still to do
- `res/` is still the merged apktool dump (incl. `public.xml`, appcompat/material/work resources): prune after a real build.
- Ad/tracking/analytics code (com.amazon, F2F ads, PopJam, Huawei) kept; decision deferred.
- Vendored & kept: com.amazon (obfuscated), com.loopj, com.bda (MOGA), com.google.android.vending (licensing/expansion), greenthrottle, net.gogame, org.cocos2dx.
- Variants to merge later as productFlavors: sonic4ep2 / lite / litethd / thd each add `com.sega.<pkg>.FoxActivity` (thd/lite also use `ru.lenovo.banner`, OBBDLService) plus extra native libs (libImmEmulatorJ, libIMGegl, ...).
