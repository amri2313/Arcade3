USB LINK TEST (Stage 1) - Android Studio project, UNTESTED (written without a compiler or phones)

BUILD
1. Install Android Studio (needs internet once to download Gradle and the Android SDK).
2. File > Open > choose this UsbLink folder. Let Gradle sync.
3. Build > Build APK(s). The debug APK appears in app/build/outputs/apk/debug/.
4. Copy the APK to both Samsungs (Quick Share or cable) and install it (allow "install unknown apps").

TEST
1. Open the app on both phones.
2. Connect them with a USB-C to USB-C DATA cable.
3. On the phone you want as host, tap "Host: find and connect".
   If it says no device seen, this phone is not the USB host: tap the USB notification on either phone and look for a
   role/"controlled by" option, or unplug and replug, then try the other phone as host.
4. Accept the prompts (USB access on the host, "open with USB Link Test" on the other phone).
5. When both screens say CONNECTED, tap "Send ping". "USB LINK WORKS" means the cable path is good.
