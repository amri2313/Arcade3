# USB Minigames — Android starter project

This is a native Android Studio project (Java + Android Gradle Plugin), not a website or WebView.

## Build an APK
1. Open this folder in Android Studio (JDK 17; Android SDK 35).
2. Allow Gradle sync to finish.
3. Select **Build → Build Bundle(s) / APK(s) → Build APK(s)**.
4. The debug APK is at `app/build/outputs/apk/debug/app-debug.apk`.

You can also push this project to GitHub. The workflow in `.github/workflows/build.yml` builds the debug APK and uploads it under the Actions run's Artifacts section.

## Important USB limitation
This first build is only a USB visibility/link diagnostic. It enumerates USB devices that Android exposes through `UsbManager`. It does not yet implement two-phone data transport or multiplayer.

A USB-C cable does not automatically make one Android phone a USB accessory for another. Direct phone-to-phone communication depends on USB-C host/device role negotiation, Android USB role support, and the specific phone firmware/cable/adapter. The connection must be tested on the actual two phones before choosing a transport implementation. Do not treat a detected cable or charging icon as proof that app data can pass between phones.
