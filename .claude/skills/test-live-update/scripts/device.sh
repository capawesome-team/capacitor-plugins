#!/usr/bin/env bash
# Inspect or manipulate the example app's plugin storage on a device.
# Usage: device.sh <ios|android> <inspect|bundles|files|apps|prefs|plant-leftover|force-stop> [simulator udid | adb serial]
# apps lists the bundle IDs of each app ID of the native API (LiveUpdateApp).
# prefs prints the provider state and the state of each app ID of the native API.
# Set APP to inspect another app, for example the Portals demo (io.ionic.portals.ecommerce / io.ionic.demo.ecommerce).
# Fails loudly when the device or the app is not reachable; only a missing directory is reported as absent.
set -euo pipefail
platform=$1; action=$2; device=${3:-}
app=${APP:-com.example.plugin}
downloads=capawesome_capacitor_live_update_downloads
apps_name=capawesome_capacitor_live_update_apps

title_of() { grep -o '<ion-title>[^<]*</ion-title>' | head -1; }

if [ "$platform" = ios ]; then
  container=$(xcrun simctl get_app_container "${device:-booted}" "$app" data)
  bundles="$container/Library/NoCloud/ionic_built_snapshots"
  apps="$container/Library/NoCloud/$apps_name"
  cache="$container/Library/Caches"
  plist="$container/Library/Preferences/$app.plist"
  case $action in
    bundles) [ -d "$bundles" ] && ls "$bundles" || true ;;
    apps)
      [ -n "$(ls -A "$apps" 2>/dev/null)" ] || { echo "no apps"; exit 0; }
      for a in $(ls "$apps"); do echo "== $a: $(ls "$apps/$a" | tr '\n' ' ')"; done ;;
    files)
      [ -d "$bundles" ] || { echo "no bundles installed"; exit 0; }
      for b in "$bundles"/*/; do echo "== $(basename "$b") | title: $(title_of < "$b/index.html" 2>/dev/null || echo none)"; (cd "$b" && find . -type f | sort | sed 's#^\./#  #'); done ;;
    inspect)
      echo "bundles: $([ -d "$bundles" ] && ls "$bundles" | tr '\n' ' ')"
      if [ -d "$cache/$downloads" ]; then echo "downloads dir: [$(ls "$cache/$downloads" | tr '\n' ' ')] (empty = clean)"; else echo "downloads dir: absent (clean)"; fi
      echo "stray zips in cache root: $(ls "$cache" | grep -c '\.zip$' || true)" ;;
    prefs)
      plutil -p "$plist" | grep '"CapawesomeLiveUpdate\.' || echo "no plugin prefs"
      plutil -p "$plist" | grep CapawesomeLiveUpdateIonicProvider || echo "no provider prefs"
      # The app state is JSON stored as data, which plutil -p shows only as bytes.
      keys=$(plutil -p "$plist" 2>/dev/null | grep -o "\"${apps_name}_[^\"]*\"" | tr -d '"' || true)
      [ -n "$keys" ] || echo "no app prefs"
      for key in $keys; do echo "$key: $(plutil -extract "$key" raw -o - "$plist" | base64 -D)"; done ;;
    plant-leftover) mkdir -p "$cache/$downloads/leftover" && echo x > "$cache/$downloads/leftover/bundle.zip" && echo planted ;;
    force-stop) xcrun simctl terminate "${device:-booted}" "$app" ;;
    *) echo "unknown action: $action" >&2; exit 2 ;;
  esac
else
  adb=(adb ${device:+-s "$device"})
  "${adb[@]}" shell run-as "$app" true >/dev/null 2>&1 || { echo "cannot run-as $app on ${device:-the connected device}: is the app installed and the device online?" >&2; exit 1; }
  ra() { "${adb[@]}" shell run-as "$app" "$@"; }
  prefs_of() { ra cat "shared_prefs/$1.xml" 2>/dev/null | grep -v '^<?xml\|^<map\|^</map'; }
  bundles=files/_capacitor_live_update_bundles
  apps=files/$apps_name
  case $action in
    bundles) ra test -d $bundles && ra ls $bundles || true ;;
    apps)
      [ -n "$(ra ls $apps 2>/dev/null | tr -d '\r')" ] || { echo "no apps"; exit 0; }
      for a in $(ra ls $apps | tr -d '\r'); do echo "== $a: $(ra ls $apps/$a | tr -d '\r' | tr '\n' ' ')"; done ;;
    files)
      ra test -d $bundles || { echo "no bundles installed"; exit 0; }
      for b in $(ra ls $bundles | tr -d '\r'); do echo "== $b | title: $(ra cat $bundles/$b/index.html 2>/dev/null | title_of || echo none)"; ra find $bundles/$b -type f | tr -d '\r' | sed "s#^$bundles/$b/#  #" | sort; done ;;
    inspect)
      echo "bundles: $(ra test -d $bundles && ra ls $bundles | tr '\n' ' ')"
      if ra test -d cache/$downloads; then echo "downloads dir: [$(ra ls cache/$downloads | tr '\n' ' ')] (empty = clean)"; else echo "downloads dir: absent (clean)"; fi
      echo "cache root: $(ra ls cache | tr '\n' ' ')"
      echo "serverBasePath: $(ra cat shared_prefs/CapWebViewSettings.xml 2>/dev/null | grep -o 'serverBasePath[^<]*' | head -1 || true)" ;;
    prefs)
      prefs_of CapawesomeLiveUpdate || echo "no plugin prefs"
      prefs_of CapawesomeLiveUpdateIonicProvider || echo "no provider prefs"
      prefs_of $apps_name | sed 's/&quot;/"/g' || echo "no app prefs" ;;
    plant-leftover) ra mkdir -p cache/$downloads/leftover; ra touch cache/$downloads/leftover/bundle.zip; echo planted ;;
    force-stop) "${adb[@]}" shell am force-stop "$app" ;;
    *) echo "unknown action: $action" >&2; exit 2 ;;
  esac
fi
