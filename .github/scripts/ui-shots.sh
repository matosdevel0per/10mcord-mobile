#!/usr/bin/env bash
set -uo pipefail
mkdir -p shots
adb wait-for-device
sleep 5
pkg=$(aapt dump badging installer.apk | sed -n "s/package: name='\([^']*\)'.*/\1/p" 2>/dev/null || true)
[ -n "$pkg" ] || pkg=$(unzip -p installer.apk AndroidManifest.xml >/dev/null; echo com.tenmcord.installer)
echo "package: $pkg"
adb install -r -g installer.apk || exit 1
sleep 3

shot() { sleep 3; adb exec-out screencap -p > "shots/$1.png"; }
find_desc() { # prints "x y" of the first node whose content-desc or text contains $1
  adb shell uiautomator dump /sdcard/u.xml >/dev/null 2>&1
  adb shell cat /sdcard/u.xml | tr '>' '\n' | grep -i "$1" | head -1 |
    sed -n 's/.*bounds="\[\([0-9]*\),\([0-9]*\)\]\[\([0-9]*\),\([0-9]*\)\]".*/\1 \2 \3 \4/p' |
    awk '{print int(($1+$3)/2), int(($2+$4)/2)}'
}
tap_desc() { local xy; xy=$(find_desc "$1"); [ -n "$xy" ] && adb shell input tap $xy; echo "tap $1 -> $xy"; }

adb logcat -c
adb shell monkey -p "$pkg" -c android.intent.category.LAUNCHER 1 >/dev/null
shot 01-home
tap_desc "Open about"
shot 02-settings
tap_desc "Appearance"
shot 03-appearance
adb shell input keyevent KEYCODE_BACK; sleep 2
tap_desc "Advanced"
shot 04-advanced
adb shell input keyevent KEYCODE_BACK; sleep 2
tap_desc "About"
shot 05-about
adb shell input keyevent KEYCODE_BACK; sleep 1
adb shell input keyevent KEYCODE_BACK; sleep 1
adb shell uiautomator dump /sdcard/u.xml >/dev/null 2>&1; adb shell cat /sdcard/u.xml > shots/last-ui.xml
adb logcat -d > shots/logcat.txt
