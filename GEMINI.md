# Sonic 4 Episode 2 – Project Analysis & Build Notes

## Origin & Sibling Variants
Base project: `sonic4_base` (cleaned from `../sonic4episode2`, SEGA Forever v3.0.0 / `versionCode 109`, `applicationId com.sega.sonic4episode2`).
All original decompiled directories in `..` are untouched:
- `sonic4episode2` — SEGA Forever free version (removed from Play Store in 2025; ads removed in latest version).
- `sonic4ep2` — Paid pre-SEGA Forever version.
- `sonic4ep2lite` — Trial pre-SEGA Forever version.
- `sonic4ep2thd` — Tegra version (removed from Play Store).
- `sonic4ep2litethd` — Tegra trial version (removed from Play Store; folder named `sonic4ep2litethd` on disk).

Each of the 4 older variants adds a `com.sega.<pkg>.FoxActivity` (the `thd`/`lite` variants also reference `ru.lenovo.banner` and `OBBDLService`) and extra native libs (`libImmEmulatorJ.so`, `libIMGegl.so`, `libGLESv2_POWERVR_SGX540_120.so`). They are planned to be merged later as Gradle `productFlavors`.

## Directory Layout
- `app/src/main/java/` — 420+ cleaned Java source files:
  - Game & SEGA code: `com.sega.*`, `com.mineloader.fox.*`, `net.gogame.*`
  - Vendored / no-Maven libs kept: `com.bda.controller` (MOGA), `com.greenthrottle.*`, `com.google.android.vending.*` (licensing & OBB expansion downloader), `org.cocos2dx.enginedata`
  - Ad/tracking/analytics code (`com.sega.f2fextension.*`, `Android_PopJam*`, `com.huawei.*`) is currently **kept** pending a later removal decision.
- `app/src/main/jniLibs/` — `arm64-v8a/libfox.so` and `armeabi-v7a/libfox.so`.
- `app/src/main/aidl/` — GreenThrottle `.aidl` definitions (kept for reference).
- `_reference/native-decompiled/` — Ghidra-decompiled `libfox.so.c` (`arm64-v8a` and `armeabi-v7a`) preserved for native C/C++ recompilation work.
- `_reference/apk-metadata/` — Original APK `META-INF`, `dexopt`, `kotlin-builtins`, `stamp-cert-sha256`, `DebugProbesKt.bin`.

## Termux / ARM64 Build Environment
- Android SDK: `/data/data/com.termux/files/home/.android-sdk` (`platforms/android-36`, `build-tools/36.0.0`), configured in `local.properties` (gitignored).
- `gradle.properties` sets `android.useAndroidX=true` and `android.aapt2FromMavenOverride=/data/data/com.termux/files/usr/bin/aapt2` (ARM64 native `aapt2`).
- **x86_64 `aidl` binary workaround**: `~/.android-sdk/build-tools/*/aidl` are x86_64 ELFs and fail with `Syntax error: "(" unexpected` on ARM64 Termux. `buildFeatures.aidl` is set to `false` in `app/build.gradle`, and the decompiled Java stubs (`IGTController.java`, `IGTControllerCallback.java`) are kept directly in `app/src/main/java/com/greenthrottle/gcs/api/`.

## Cleanup & Decompilation Fixes Applied
- **Replaced with Gradle dependencies** (`app/build.gradle`, AGP 8.10.1, `compileSdk 36`, `targetSdk 36`, `minSdk 21`):
  - `androidx.appcompat:appcompat:1.6.1`, `androidx.constraintlayout:constraintlayout:2.1.4`, `com.google.android.material:material:1.7.0`
  - `com.google.code.gson:gson:2.10.1`, `com.google.code.findbugs:jsr305:3.0.2`
  - `commons-io:commons-io:2.6`, `org.apache.commons:commons-lang3:3.12.0`
  - `cz.msebera.android:httpclient:4.5.8`, `com.loopj.android:android-async-http:1.4.9`
  - `com.android.tools:desugar_jdk_libs:2.1.5` (`coreLibraryDesugaringEnabled true`)
- **Removed unused decompiled libs**: `androidx.*`, `kotlin.*`, `kotlinx.*`, `com.bumptech.glide`, `twitter4j`, `oauth.signpost`, `com.google.common`, `com.google.gdata`, `installreferrer`, `j$`, `multidex` (plus `MultiDex.install(this)`), dead `com.openfeint`, and `com.amazon` (had package-vs-class name clashes and was only referenced for 8 inlined string constants across 14 files, which were inlined).
- **Resources (`app/src/main/res/`)**: Removed `values/public.xml`, 694 duplicate AAR non-value files (`abc_*`, `mtrl_*`, etc. including density-qualified `.9.png`s), and overlapping `values*/` entries. Fixed raw numeric enum/flag values in `values*/styles.xml` (`shortEdges`, `bold`, `center`, `match_parent`, `wrap_content`).
- **JADX Java fixes** (verified with `gradle compileDebugJavaWithJavac` — 0 errors):
  - Fixed `??` unknown types in `com/amazon/c/a/a/c.java` (before removal) and `DownloadThread.java`.
  - Inlined Kotlin/Room/AndroidX constants (`UShort.MAX_VALUE`, `UByte.MAX_VALUE`, `WorkQueueKt.MASK`, `DurationKt.NANOS_IN_MILLIS`, `RoomDatabase.MAX_BIND_PARAMETER_CNT`, `ConstraintLayout.LayoutParams.Table.*`, `Base64.mimeLineLength`).
  - Converted `j$.*` references to `java.*` with core library desugaring.
  - Restored `ADS_ID` `ordinal()` / `valueOf(String)` / `name` so `FoxActivity_Core$10` switch map compiles.
  - Fixed `try/catch/finally` and `throws Throwable` artifacts in `DownloadThread.java`, `DownloadsDB.java`, `DownloaderService.java`, `MogaHack.java`, `Controller.java`, `AudioHelper.java`, `Base64.java`, `Android_PopJam.java`, `Android_MP/Config/Auth/Analytics.java`, `bluetoothservice.java`.
  - Fixed anonymous/lambda `this.f$0` / `static` inner-class method / non-static inner-class instantiation issues in `Android_F2F.java`, `Android_Utils.java`, `FoxActivity_Core.java`, `foxJniLib.java`, `f2fDownloaderActivity.java`, `netlibDownloader.java`, `bluetoothservice.java`, and `DownloadNotification.java` / `F2F_Dialog.java` `R` imports.

## Native Recompilation (`app/src/main/cpp/`, target `libfox_recompiled.so`)
- `_reference/native-decompiled/arm64-v8a/libfox.so.c` (1,360,827 lines) is the authoritative reference.
- **Bundled third-party libraries (link/replace instead of decompiling):** OpenSSL (`SSL`/`EVP`/`BN`/`EC`/`ASN`/`BIO`), `libwebsockets`, `tinyxml2`, `zlib`, `rapidjson`, Google Breakpad, `std::*`.
- **LPK / `data.obb` format (`am_file.cpp`):**
  - 48-byte header (`"LPK\x00"`), `hash_count` (`int16_t` @ `+6`), `file_count` (`int16_t` @ `+10`), `header_total_size` (`uint32_t` @ `+32`).
  - If wrapped in a ZIP/APK (`"PK"`), `LpkArchive::open` scans the first 1 MiB in 4096-byte steps for `"LPK\x00\x01"`.
  - **CRITICAL QUIRK verified on `../data/sonic4episode2/data.obb`:** `LPK_GetFile` and SEGA's LPK packer only uppercase `'b'..'y'` (`98 <= c <= 121`, leaving `'a'` and `'z'` lowercase — e.g. `NNGLES20SHADER/NNBaSE_VS.VSH`). Standard full uppercase fails lookup!
  - **CRITICAL QUIRK verified on `data.obb`:** `file_count == 1` with `names[0] == ""` and all 2,815 `hash_table_` entries have `(entry & 0x7F) == 0`; exact `hash_table_[lo] == key` matches skip string comparison.
- **Gradle & local C++ verification:**
  - `app/build.gradle` gates `externalNativeBuild` behind `-PbuildNative` so prebuilt `jniLibs/*/libfox.so` stays active for normal `gradle assembleDebug` until `fox_recompiled` is feature-complete.
  - NDK 27 toolchain binaries in `~/.android-sdk/ndk/27.0.12077973` are x86_64, so on ARM64 Termux we compile-check with Termux `clang++`:
    `clang++ --target=aarch64-linux-android21 --sysroot=$SYSROOT -isystem $SYSROOT/usr/include/c++/v1 -std=c++17 -Wall -Wextra -Wno-unused-parameter -fPIC -Iapp/src/main/cpp/include -c ...`
- **Implemented C++17 modules:**
  - `include/fox/types.h`, `am_pad.{h,cpp}`, `am_file.{h,cpp}` (LPK verified on `data.obb`), `am_timer.{h,cpp}`, `am_shader.{h,cpp}`, `gs_main.{h,cpp}`, `f2f_app.h`, `jni/{fox,f2f,gogame}_jni.cpp`.
- **Java/APK fixes already applied on `main`:**
  - `androidResources { noCompress 'obb', 'ogg', 'mp4' }`
  - Removed JADX `while (true)` deadlocks in `foxJniLib.SafeInit` / `SafeExit`
  - Disabled predictive back (`enableOnBackInvokedCallback="false"`), fixed `Android_IntroVideo` Back (`keyCode == 4`), synchronized in-game Back via `foxJniLib.pendingBackKey`
  - Fixed JADX fallthrough closing accepted `BluetoothSocket` in `bluetoothservice.AcceptThread.run()`

## Next Steps
1. Reconstruct `am_mem`, `am_thread`/`am_mutex`, `nn_math`, `am_draw` (`fox_FrameRender` / `foxShaderInit`), and `am_sound` (OpenSL ES) in `app/src/main/cpp/`.
2. Reconstruct `nn*` (models/textures/materials), `Ao*`/`mt*` (task system & action objects), `gs::*`, `dm::*`, `gm::*`, `ss::*`, and clean offline-safe `F2FExtension` / `netlib` bridges.
3. Merge `sonic4ep2`, `sonic4ep2lite`, `sonic4ep2thd`, `sonic4ep2litethd` into `productFlavors` once base & native work stabilize.
