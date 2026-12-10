#!/bin/bash
# Builds out/jain-panchang.apk without Gradle.
# Needs a JDK (17+) and the Android SDK with build-tools 34 and platform 34:
#   ANDROID_SDK=~/Library/Android/sdk ./build.sh
# Signing: set KEYSTORE, KEYSTORE_PASS and KEY_ALIAS for a release build; otherwise a local
# debug key (debug.keystore, never committed) is made and used.
set -euo pipefail
cd "$(dirname "$0")"
SDK="${ANDROID_SDK:-${ANDROID_HOME:-$HOME/Library/Android/sdk}}"
BT="$SDK/build-tools/34.0.0"
JAR="$SDK/platforms/android-34/android.jar"
JAVA="${JAVA_HOME:+$JAVA_HOME/bin/}java"
JAVAC="${JAVA_HOME:+$JAVA_HOME/bin/}javac"
OUT=out

rm -rf "$OUT" && mkdir -p "$OUT/res" "$OUT/classes" "$OUT/gen"
"$BT/aapt2" compile --dir res -o "$OUT/res/res.zip"
"$BT/aapt2" link -o "$OUT/unsigned.apk" -I "$JAR" --manifest AndroidManifest.xml -A assets \
  --java "$OUT/gen" "$OUT/res/res.zip" --min-sdk-version 24 --target-sdk-version 34
"$JAVAC" --release 8 -classpath "$JAR" -Xlint:-options -encoding UTF-8 -d "$OUT/classes" \
  $(find src "$OUT/gen" -name '*.java')
"$JAVA" -cp "$BT/lib/d8.jar" com.android.tools.r8.D8 --release --min-api 24 \
  --lib "$JAR" --output "$OUT" $(find "$OUT/classes" -name '*.class')
(cd "$OUT" && zip -q -j unsigned.apk classes.dex)
"$BT/zipalign" -f -p 4 "$OUT/unsigned.apk" "$OUT/aligned.apk"

if [ -n "${KEYSTORE:-}" ]; then
  KS="$KEYSTORE"; PASS="${KEYSTORE_PASS:?set KEYSTORE_PASS}"; ALIAS="${KEY_ALIAS:-release}"
else
  KS=debug.keystore; PASS=android; ALIAS=debug
  [ -f "$KS" ] || keytool -genkeypair -keystore "$KS" -storepass android -keypass android -alias debug \
    -keyalg RSA -keysize 2048 -validity 10000 -dname "CN=Jain Panchang Debug" >/dev/null 2>&1
fi
"$JAVA" -jar "$BT/lib/apksigner.jar" sign --ks "$KS" --ks-pass "pass:$PASS" --ks-key-alias "$ALIAS" \
  --out "$OUT/jain-panchang.apk" "$OUT/aligned.apk"
ls -l "$OUT/jain-panchang.apk"
