#!/usr/bin/env bash
# Crea apk/Zapila-VR.apk en Ubuntu. Herramientas:
#   sudo apt install openjdk-21-jdk-headless aapt apksigner zipalign dalvik-exchange android-sdk-platform-23
# La llave queda fuera del repositorio. Guárdala: sin ella no podrás actualizar la app sin desinstalarla.
set -euo pipefail
cd "$(dirname "$0")"
JAR=${ANDROID_JAR:-/usr/lib/android-sdk/platforms/android-23/android.jar}
LLAVE=${SAPILLA_LLAVE:-$HOME/.sapilla/sapilla.jks}
T=$(mktemp -d); trap 'rm -rf "$T"' EXIT
mkdir -p "$T/clases" "$T/assets" apk
if [ ! -f "$LLAVE" ]; then
  mkdir -p "$(dirname "$LLAVE")"; (umask 077; openssl rand -hex 16 > "$LLAVE.clave")
  keytool -genkeypair -keystore "$LLAVE" -alias sapilla -keyalg RSA -keysize 3072 -validity 10000 -dname "CN=SAPILLA" -storepass:file "$LLAVE.clave" -keypass:file "$LLAVE.clave"
fi
cp -r web "$T/assets/web"
javac -nowarn -source 8 -target 8 -bootclasspath "$JAR" -encoding UTF-8 -d "$T/clases" android/src/com/sapilla/juego/*.java
dalvik-exchange --dex --min-sdk-version=24 --output="$T/classes.dex" "$T/clases"
aapt package -f -0 arsc -M android/AndroidManifest.xml -S android/res -A "$T/assets" -I "$JAR" -F "$T/a.apk"
(cd "$T" && aapt add a.apk classes.dex >/dev/null)
zipalign -f 4 "$T/a.apk" "$T/b.apk"
apksigner sign --ks "$LLAVE" --ks-pass "file:$LLAVE.clave" --out apk/Zapila-VR.apk "$T/b.apk"
rm -f apk/Zapila-VR.apk.idsig
apksigner verify --verbose apk/Zapila-VR.apk | grep -E '^Verif|v[123] scheme'
ls -lh apk/Zapila-VR.apk
