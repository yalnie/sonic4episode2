# Sonic 4 Episode 2 (Android Decompilation Cleanup)

Cleaned Android Studio / Gradle project based on the latest SEGA Forever release of **Sonic the Hedgehog 4: Episode II** (`com.sega.sonic4episode2`, v3.0.0 / `versionCode 109`), prepared for modern Android builds and native recompilation.

## Project Structure
- `app/src/main/java/` — Cleaned game, SEGA F2F extension, GoGame, downloader/licensing, and controller sources (decompiled third-party libraries replaced with Gradle dependencies).
- `app/src/main/jniLibs/` — Prebuilt `libfox.so` (`arm64-v8a`, `armeabi-v7a`).
- `app/src/main/res/` — App resources with duplicate AAR resources and `public.xml` pruned.
- `app/src/main/aidl/` — GreenThrottle controller `.aidl` definitions (for reference; `IGTController*.java` stubs are included directly in `java/`).
- `_reference/native-decompiled/` — Decompiled C output (`libfox.so.c`) for `arm64-v8a` and `armeabi-v7a` for future native recompilation.
- `_reference/apk-metadata/` — Original APK `META-INF`, `dexopt`, and Kotlin metadata for reference.

## Building
Requires Android SDK (`compileSdk 36`, `targetSdk 36`, `minSdk 21`), JDK 17/21, and Gradle 9.x:

```bash
gradle assembleDebug
```

> **Note:** On ARM64 Termux hosts, configure `android.aapt2FromMavenOverride` in `~/.gradle/gradle.properties` to point to a native ARM64 `aapt2` binary.

## Roadmap
- Merge older store variants (`sonic4ep2`, `sonic4ep2lite`, `sonic4ep2thd`, `sonic4ep2litethd`) as Gradle `productFlavors`.
- Optionally strip remaining ad/tracking SDKs.
- Recompile `libfox.so` from `_reference/native-decompiled/` C sources.
