---
name: test-live-update
description: Manually test the live-update plugin end to end with the example app, a Capawesome Cloud test app and Maestro on the iOS simulator and the Android emulator. Part E covers Electron with the example's Electron app. Part P covers provider mode (Ionic Portals) with example-ionic-provider and the Portals demo. Part N covers the native API (LiveUpdateApp) with example-native-api. Use after changing the plugin's check, download, verification, bundle, startup, provider or native API logic, or before releasing.
argument-hint: [paths to cover, e.g. "zip manifest signature"]
allowed-tools: Read, Glob, Grep, Bash, AskUserQuestion
---

# Test Live Update Skill

Drive the example app on both platforms through the plugin's download paths and verify the result on disk, not only on screen.

---

## Prerequisites

- `maestro`, `adb`, `xcrun` and `npx @capawesome/cli` (logged in) available.
- A booted iOS simulator. Ask the user to start the Android emulator from Android Studio; launching it from this session crashes. The commands below name `emulator-5554`. With another emulator, pass its serial everywhere: `--device` for Maestro, `--target` for `npx cap run`, `-s` for `adb`, `ANDROID_SERIAL` for `scripts/webview-eval.mjs` and the last argument of `scripts/device.sh`. On a simulator that was just booted, the first Maestro run may fail with "iOS driver not ready in time". Set `MAESTRO_DRIVER_STARTUP_TIMEOUT=150000` then.
- A Capawesome Cloud organization the user names. Never hard-code ids in this repo.

---

## Setup

1. Create a throwaway Cloud app: `cloud_create_app` (MCP) or `npx @capawesome/cli apps:create`. Note the app id. Channels are created on demand with `cloud_create_app_channel` or `apps:channels:create`.
2. In `packages/live-update`: `npm run build`. In `example`: set `plugins.LiveUpdate.appId` in `capacitor.config.ts` to the test app id. Every `npx cap run` bakes the config into the app, so set it before each deploy and revert it only right before committing.
3. Build marker bundles from the example: change the `<ion-title>` in `src/index.html` to `Capacitor Live Update vN`, `npm run build`, upload, then `git checkout src/index.html` and rebuild so the deployed app stays on v1.
   - ZIP: `npx @capawesome/cli apps:liveupdates:upload --app-id <id> --path dist --channel <channel> --artifact-type zip -y`
   - Manifest: `npx @capawesome/cli apps:liveupdates:generatemanifest --path dist` first, then upload with `--artifact-type manifest`.
   - Signed: generate a throwaway RSA key pair outside the repo, put the public key as a single-line PEM into `plugins.LiveUpdate.publicKey`, upload with `--private-key <path>`.
   - Nested `index.html`: the CLI rejects it. Zip a `www/` wrapper yourself, serve it with `python3 -m http.server 8000 --bind 127.0.0.1` from a directory that holds nothing else, and run `adb reverse tcp:8000 tcp:8000` so both devices reach `http://localhost:8000/<file>.zip`. Take another port when two runs share the machine.
   - Custom properties: add `--custom-property key=value` to the upload, once per property.
   - Moved file: copy one asset of a manifest bundle to a new path inside the next bundle, so both paths hold the same content, then generate the manifest and upload.
   - Self-hosted: serve a ZIP from the local server and register its address with `npx @capawesome/cli apps:liveupdates:register --app-id <id> --url <url> --channel <channel>`.
   - Without a URL template: the server offers some bundles with a plain address only. Ask the user for an app and a channel that serves one, and confirm with a check that its answer has `legacyUrl` and no `urlTemplate`. Switch the app at run time with `setConfig({ appId })` and set it back with `resetConfig()`, in the example with the buttons `Set Config` and `Reset Config`. Name the channel in the `sync`. The bundle is another web app without the buttons of the example, so set the config back before the `reload`, and check the current bundle and `files`, not the title.
   - Manifest from a plain address: the plugin asks for the manifest and for each file as `<url>?href=<path>`, so serve such a bundle with a small server of your own that answers by the `href` value. The cases in `protocol-test-cases/manifest.json` list the manifests that must be refused.
   - Last release: check out the tag of the last release in a second worktree and build the plugin and the example there, so both builds can be installed over each other.
4. Deploy: `npx cap run ios --target <udid>` and `npx cap run android --target emulator-5554` from `example`. If `cap run ios` builds but fails to open the simulator (`Simulator.app does not exist`), install the build yourself: `xcrun simctl install <udid> ios/DerivedData/<udid>/Build/Products/Debug-iphonesimulator/App.app`.

---

## Flows

Flows live in `flows/` next to this file and take parameters via `-e`. `URL` is required for `download`; the other parameters fall back to sensible defaults inside the flows. Never add `env:` defaults to a flow: Maestro lets them override the `-e` values.

```
maestro --device <id> test -e CHANNEL=default flows/sync.yaml
maestro --device <id> test -e TITLE="Capacitor Live Update v2" flows/reload.yaml
maestro --device <id> test -e TITLE="Capacitor Live Update v2" flows/kill-restart.yaml
maestro --device <id> test -e BUNDLE_ID=x -e URL=... -e CHECKSUM=... -e ERROR="Checksum mismatch." flows/download.yaml   # omit ERROR for a download that should succeed
maestro --device <id> test flows/relaunch.yaml
```

Sync completes without a visible signal: poll the bundles directory with `scripts/device.sh <ios|android> bundles` until the bundle id appears, then continue.

The flows above launch the app. A second set does not, so a log capture that is attached to the running app survives. These flows need every parameter of their usage line:

```
maestro --device <id> test -e CHANNEL=<channel> flows/enter-channel.yaml
maestro --device <id> test -e BUTTON="Sync" flows/tap.yaml                              # scrolls down to the button
maestro --device <id> test -e BUTTON="Fetch Latest Bundle" flows/tap-up.yaml            # scrolls up to the button
maestro --device <id> test -e BUTTON="Fetch Latest Bundle" -e TIMES=<n> flows/tap-repeat.yaml
maestro --device <id> test -e BUTTON="Sync" flows/double-tap.yaml                       # two calls at the same time
maestro --device <id> test -e TYPE=Manifest -e BUNDLE_ID=x -e URL=... flows/download-no-launch.yaml   # TYPE is Zip or Manifest, CHECKSUM and SIGNATURE are optional
```

`Download Latest Bundle` uses the channel of the form and writes the returned bundle id into the form, so `Set Next Bundle` and `reload` finish the manual flow. For a self-hosted bundle, `Fetch Latest Bundle` fills the form with the registered address, so `Download Bundle`, `Set Next Bundle` and `reload` finish it. `download` and `download-no-launch` need an empty form, so stop the app and start it again before each download.

On Android, call the plugin through the WebView DevTools socket to get the exact result or error of a call:

```
node scripts/webview-eval.mjs 'Capacitor.Plugins.LiveUpdate.sync({ channel: "<channel>" })'
node scripts/webview-eval.mjs 'Capacitor.Plugins.LiveUpdate.fetchLatestBundle({ channel: "<channel>" })'
node scripts/webview-eval.mjs 'Capacitor.Plugins.LiveUpdate.downloadLatestBundle({ channel: "<channel>" })'
```

It prints `{"ok":true,"value":...}` or `{"ok":false,"code":...,"message":...}`. Set `ANDROID_SERIAL` for another device and `APP` for another app. Prefer it over the flows on Android, where the page title is not always part of what Maestro sees, so a flow that waits for it can fail.

On iOS read the result of a call from the console capture. A rejected call shows there as a line that starts with `ERROR MESSAGE:` and holds the `code` and the `message`.

Logs: on Android `adb logcat -s LiveUpdate`. On iOS the plugin writes to stdout only, so start the app with `xcrun simctl launch --console-pty <udid> com.example.plugin > <file> 2>&1` in the background and use the flows that do not launch the app. To send the iOS app to the background and back without losing the capture, run `xcrun simctl launch <udid> com.apple.Preferences`, wait, then `xcrun simctl launch <udid> com.example.plugin`, which resumes the same process.

---

## Matrix

The checklist in `packages/live-update/docs/testing.md` is the source of truth for behavior; the rows below add the storage checks. Run each on both platforms and inspect with `scripts/device.sh <platform> inspect` after every step; `scripts/device.sh <platform> files` lists every installed bundle's files and title for the rows that assert bundle contents. "Clean" means the plugin-owned downloads folder is empty or absent and no stray files sit in the cache root.

Rows marked "config" need a change to `plugins.LiveUpdate` in the example config and a redeploy of both apps; group them to save deploys.

| Path | Config | Steps | Expect |
|------|--------|-------|--------|
| ZIP sync | | `sync` on a ZIP channel, poll, `reload` | bundle installed, clean, new title |
| Restart applies the update | | `sync`, poll, `force-stop`, `kill-restart` | new title on cold start, clean |
| Network failure | | `download` from a closed port, `ERROR` = the connection error text of the platform: `"Failed to connect.*"` on Android, `"Could not connect to the server."` on iOS. Then `download` of an address that answers 404, `ERROR="Bundle could not be downloaded."` | toast with that text, the code is `REQUEST_FAILED` both times, clean |
| Malformed URL | | `download` with `URL="not a valid url"`, `ERROR=".*scheme.*"` on Android, `ERROR="unsupported URL"` on iOS | toast, clean |
| Checksum mismatch | | `download` with a wrong `CHECKSUM` | "Checksum mismatch.", clean |
| Nested ZIP | | `download` with the local nested ZIP and its real `CHECKSUM` and no `ERROR`, poll, `set-next-bundle`, `reload` | `files` shows `index.html` at the bundle root, clean |
| Manifest, fresh | | `sync` on a manifest channel, poll, `reload` | `files` shows the manifest file next to `index.html`, clean |
| Manifest, incremental | | second manifest bundle on the same channel or on a channel of its own, `sync-keep-state`, poll, `reload` | `files` shows every asset of the new bundle, clean |
| Manifest, moved file | | a manifest bundle that holds one file of the current bundle under a new path, `sync-keep-state`, poll, `reload` | `files` shows the file under both paths with the same content, clean |
| Manual flow, ZIP | | `Fetch Latest Bundle` on a ZIP channel, then `Download Latest Bundle`, `inspect`, `Set Next Bundle`, `reload` | the fetch result holds the bundle id and no `artifactType`, `checksum`, `downloadUrl` or `signature`. `Download Latest Bundle` returns the same bundle id, and `inspect` shows the bundle on the device with the next bundle unchanged. New title after `reload`, clean |
| Manual flow, manifest | | the same on a manifest channel | `files` shows every asset, clean |
| Manual flow, self-hosted | | `Fetch Latest Bundle` on a channel with a bundle address that was registered with `--path`, so the bundle has a checksum, then `Download Bundle`, `Set Next Bundle`, `reload` | the fetch result holds `artifactType` and `downloadUrl`, the download from that address works, new title, clean |
| Latest bundle already on the device | | right after `Download Latest Bundle` of a manual flow row and before `Set Next Bundle`: `Download Latest Bundle` again | the same bundle id, and the downloads folder stays empty or absent |
| Latest bundle is the current bundle | | after `reload` of a manual flow row: `Download Latest Bundle` | `bundleId` is `null`, nothing is downloaded |
| Up to date | | bundle with custom properties: `sync`, `reload`, then `Fetch Latest Bundle` and `sync` on the same channel | the result holds the bundle with its custom properties, `sync` returns no next bundle and downloads nothing, the log says "The app is up to date." |
| Without a URL template | | `sync` on a channel whose check answer has no `urlTemplate`, poll, `reload` | bundle installed, clean |
| Self-hosted bundle | | `sync` on a channel with a registered bundle address, poll, `reload` | bundle installed from that address, clean |
| Manifest refused | | `download-no-launch` with `TYPE=Manifest` and the address of a manifest that must be refused | "The bundle manifest could not be read.", no bundle, clean |
| Bundle already exists | | `download` of the same bundle twice | second call rejects with the code `BUNDLE_ALREADY_EXISTS` |
| Bundle not found | | `Set Next Bundle` with an id that is not on the device | rejects with the code `BUNDLE_NOT_FOUND` |
| Sync in progress | | two `sync` calls at the same time on a channel whose bundle is not on the device yet: on iOS `double-tap` on `Sync`, on Android `Promise.allSettled` of both calls through `webview-eval.mjs`. Two single taps are too far apart | one rejects with the code `SYNC_IN_PROGRESS`, one bundle installed |
| Download in progress | | on a channel whose bundle is not on the device yet: on Android `Promise.allSettled` of one `sync` call and one `downloadLatestBundle` call through `webview-eval.mjs`, on iOS `double-tap` on `Download Latest Bundle` | one call rejects with the code `SYNC_IN_PROGRESS`, the bundle is on the device once |
| Rate limit | | `tap-repeat` on `Fetch Latest Bundle` until the log shows an answer with status 429, then `sync`. Stop after about 20 calls without a 429 and use a server of your own instead: set it as `serverDomain` and let it answer the check with status 429, once with the header `Retry-After: 3` and once without it | no error, the log then says "No check was made because the server asked to wait." With `Retry-After: 3` a call 4 seconds later reaches the server again. Without the header the plugin waits 15 minutes, until the app restarts |
| Signature ok | `publicKey` = key A | `sync` on a channel signed with key A, `reload` | new title, clean |
| Wrong public key | `publicKey` = key B | `sync` on the channel signed with key A, then `sync` again | both reject with "Signature verification failed.", no bundle, clean. With a `urlTemplate` in the check answer, the second `sync` downloads nothing, stores no new failure and the log says "Bundle failed the signature verification with this public key before and will not be downloaded." |
| Invalid signature | `publicKey` set | `download` of the nested ZIP with `SIGNATURE=AAAA`, `ERROR="Signature verification failed."` | toast, clean |
| Rollback without `ready()` | `readyTimeout: 10000`, `autoBlockRolledBackBundles: true` | `sync`, poll, `reload`, do not tap Ready, `expect-title` with the default title and `TIMEOUT=30000` | back on the default bundle |
| No rollback with `ready()` | `readyTimeout: 10000` | `sync`, poll, `reload`, `ready`, wait in the shell for longer than the timeout, `expect-title` with the new title | `ready` returns `rollback: false`, still on the new bundle, `inspect` agrees |
| No rollback on the built-in bundle | `readyTimeout: 10000` | fresh install, wait longer than the timeout on the built-in bundle, then `ready` | the log says "App is not ready. Default bundle is already in use.", `ready` returns `rollback: false` |
| Rolled-back bundle blocked | same deploy as the rollback row | right after the rollback row, without `ready` and without a restart of the app, because the plugin keeps the `rollback` flag in memory: `enter-channel`, then `tap` with `BUTTON="Sync"` (on Android `sync` through `webview-eval.mjs`), wait 30 s. Then `ready` on the default bundle | the log says "Bundle is blocked and will not be downloaded.", no next bundle, "Get Blocked Bundles" lists it, `ready` returns `rollback: true` with the rolled back bundle as `previousBundleId`. A `Download Latest Bundle` on the same channel returns `bundleId: null` with the same log line |
| Failure reported | same deploy as the rollback row | read the log of the `sync` of the row above. iOS does not log the body of the check and the status of the answer, so add a temporary print of both for this row and remove it again | the check body holds `failure` with the bundle id and the reason `readiness_timed_out`, and the answer has status 200 |
| Server error | `serverDomain: "example.com"` | `sync` | "The check failed with status 405.", no bundle |
| Timeout error | `serverDomain: "10.255.255.1"`, `httpTimeout: 1000` | `sync` | "Request timed out." |
| Background auto update | `autoUpdateStrategy: "background"` | `relaunch`, poll without tapping Sync. Then send the app to the background and back, once right away and once after more than 15 minutes. Upload a newer bundle to the channel between the two resumes | on start the bundle is downloaded and set as the next bundle. The first resume logs "Auto-update skipped. Last check was less than 15 minutes ago.", the second one makes a new check and downloads the newer bundle |
| Startup sweep | | `scripts/device.sh <platform> plant-leftover`, `relaunch` | downloads folder gone |
| Update in place | | install the build of the last release, `sync`, `reload`, `ready`, set a channel and a custom id, note the device id. Then install the new build over it without clearing the data (`adb install -r`, `xcrun simctl install`) and start it | same device id, same title and current bundle, channel and custom id kept, a `sync` on a channel with a newer bundle installs it |
| Update in place with state | `readyTimeout: 10000`, `autoBlockRolledBackBundles: true` in both builds | on the build of the last release: `sync`, `reload`, `ready`. Then `sync` a second bundle, `reload` and let it roll back. Then `sync` a third bundle without `reload`. Install the new build over it without clearing the data and start it | the start shows the third bundle, `Get Blocked Bundles` lists the second one, `Ready` reports the previous bundle, and the prefs still hold `blockedBundleIds` and `previousBundleId` in the keys of the main app (`CapawesomeLiveUpdate.xml` on Android, the `CapawesomeLiveUpdate.*` user defaults on iOS) |

A 500 response from the update server needs a server you control that answers over HTTPS; cover it when such a server is available.

## Pitfalls

- Maestro often asserts before the WebView's accessibility tree refreshes after a reload or cold start. Retry once and check `serverBasePath` from `inspect` before blaming the plugin.
- The Android WebView exposes a form input by its HTML id but not its label, iOS the other way around. Tap inputs through `flows/_tap-input.yaml` with `INPUT_ID` and `INPUT_LABEL`, never with `tapOn: "<label>"`.
- `clearState` and an install over the app give the iOS app a new container. Resolve the path again after them. `scripts/device.sh` does.
- The example sends empty strings for blank inputs and the plugin verifies an empty checksum. Manual downloads that should succeed need the real checksum.
- Maestro logs env placeholders unsubstituted, for example `Assert that "${TITLE}" is visible... COMPLETED`. Filter on `COMPLETED` and `FAILED`, never on the expected value.
- Release branches may default `readyTimeout` to 10 seconds. There, run `ready` right after `reload` or the bundle rolls back before you look.
- Maestro needs 10–15 s to start a flow, longer than a 10 s `readyTimeout`. Put `reload` and `ready` into one flow; a separate `ready` flow arrives after the rollback.
- Maestro matches text partially, so `expect-title` with `Capacitor Live Update` also matches `Capacitor Live Update v2`. To prove a rollback, wait until the new title is gone (`extendedWaitUntil` with `notVisible`) instead of asserting the default title.
- The background auto update row needs `defaultChannel` set to your channel, because the plugin otherwise syncs the Cloud `default` channel.
- Run the rate limit row last. After an answer with status 429 the plugin makes no check for the time the server asks for.
- A fresh install gives the app a new device id and a clean state.
- A toast stays for 5 seconds and a new Maestro flow needs longer to start. Put the action and the check for its toast into one flow.
- The plugin stores its records a moment after a call returns. If a read right after a call shows the old value, read again after a few seconds before you call it a failure.
- The console of the iOS simulator cuts long log lines. A missing field in a cut line proves nothing. Read the full answer another way.
- When a flow fails, stop the row. A `sync` after a failed `enter-channel` goes out without the channel.
- On iOS the log line with the result of a call is cut off after about 250 characters. Read long results from the form fields with `maestro --device <id> hierarchy`, or add a temporary print and remove it again.

---

## Part E: Electron

The Electron platform runs on the engine `@capawesome/electron-live-update`. It supports ZIP bundles only, and it has its own storage and its own rollback at the next start. So it needs its own run.

### Setup

1. Check that the engine on disk is the version that `packages/live-update/package.json` asks for: `grep '"version"' node_modules/@capawesome/electron-live-update/package.json` in the repo root. A copy in `packages/live-update/node_modules` wins over it. If the engine is older, run `npm install` in the repo root first, or the run tests the wrong engine. The row "Check answered with an error" only proves an engine that knows the error code. To tell two versions apart at run time, compare a result that changed between them, for example the keys that `fetchLatestBundle` returns for a Cloud bundle.
2. In `packages/live-update`: `npm run build`. In `example`: set `plugins.LiveUpdate.appId` in `capacitor.config.ts`, then `npm run build`, `npx cap sync @capawesome/capacitor-electron` and `npx tsc -p electron/tsconfig.json`. Options that only Electron should get go into `electron/capacitor.electron.config.ts`.
3. Start the app by hand with `npx electron electron` from `example`. The first start downloads the Electron binary when it is missing. The plugin and the engine log to the terminal with the prefix `[LiveUpdate]`.
4. To call plugin methods from a script, reuse the helpers of the end-to-end tests in `example/test/electron/support/harness.mjs`: `launch(userDataDir)` starts the app with its own data folder, `callPlugin(page, method, options)` calls a method in the renderer and returns its result, and `writeLiveUpdateConfig({ appId, ... })` sets the options without `npx cap sync`. Write such a script outside the repo. Things to know:
   - `writeLiveUpdateConfig` uses the app id of the mock server unless you pass `appId`.
   - `callPlugin` rejects with the message only. To read the code of an error, call the method inside `page.evaluate`, catch the error there and return its `code` and `message`.
   - `activeBundleVersion` reads a meta tag that only the bundles of the end-to-end tests have. For a marker bundle read the text of `ion-title`.
5. The data lives in `capawesome-live-update` inside the user data folder of the app: `bundles/<bundleId>/`, `staging/` for running downloads and `state.json` for the current bundle, the next bundle, the blocked bundles, the device id, the channel and the custom id. Delete the data folders you created when the run is done.

### Matrix

| Case | Config | Steps | Expect |
|------|--------|-------|--------|
| ZIP sync | | `sync` on a ZIP channel, `reload` | new title, `bundles` holds the bundle, `staging` is empty |
| Restart applies the update | | `sync`, close the app, start it again | new title after the start |
| Custom properties | | `fetchLatestBundle` and `sync` on a channel whose bundle has custom properties | both results hold them |
| Manual flow | | on a channel whose bundle has custom properties: `fetchLatestBundle`, `downloadLatestBundle`, `getNextBundle`, `setNextBundle` with the returned id, `reload` | the fetch result holds no `artifactType`, `checksum`, `downloadUrl` or `signature`, `downloadLatestBundle` returns the bundle id and its custom properties, the next bundle is unchanged until `setNextBundle`, new title after `reload` |
| Rollback without `ready()` | `readyTimeout: 10000`, `autoBlockRolledBackBundles: true` | `sync`, `reload`, do not call `ready` | back on the default bundle after the timeout, `state.json` holds `pendingFailure` with the reason `readiness_timed_out`, the next `ready` returns `rollback: true` |
| Rollback at the next start | `readyTimeout: 10000` | `sync`, `reload`, close the app before the timeout, start it again | the default bundle is shown, `state.json` holds `pendingFailure` with the reason `app_crashed` |
| No rollback with `ready()` | `readyTimeout: 10000` | `sync`, `reload`, `ready`, wait longer than the timeout | still on the new bundle |
| Rolled-back bundle blocked | same run as the first rollback row | `sync` again | bundle not installed again, `getBlockedBundles` lists it |
| Failure reported | after each of the two rollback rows and after the Wrong public key row | read `state.json`, `sync` again, read it once more. To see the body of the report, do not `sync` first: close the app, set `serverDomain` to a local server that records the body of each check and answers with the result `up_to_date`, start the app with the same data folder and `sync` twice | `pendingFailure` holds the bundle id and the reason before the `sync` and is `null` after it, and the `sync` gives no error. After the Wrong public key row the `sync` fails again with "Signature verification failed.", because the channel still offers the same bundle. With a `urlTemplate` in the check answer, it downloads nothing, stores no new failure and logs that the bundle failed the signature verification with this public key before. Without one, it stores the failure again: use the local server for that row then. With the local server, the first recorded body holds `failure` with the bundle id and the reason, the second one holds none |
| Wait after a 429 | `serverDomain` = a local server that answers the first check with status 429 and `Retry-After: 3` | `sync`, then `sync` again as soon as the first one has returned, then once more after 4 s | the first two give no next bundle and the server sees one request, the third one reaches the server |
| Signature ok | `publicKey` = key A, once with line breaks and once in one line | `sync` on a channel signed with key A, `reload` | new title both times |
| Wrong public key | `publicKey` = key B | `sync` on the channel signed with key A | "Signature verification failed.", no bundle |
| Manifest refused | | `downloadBundle` with `artifactType: 'manifest'` | "The manifest artifact type is not supported." |
| Error codes | | `downloadBundle` of the same bundle twice, `setNextBundle` with an unknown id, two `sync` calls at once | `BUNDLE_ALREADY_EXISTS`, `BUNDLE_NOT_FOUND`, `SYNC_IN_PROGRESS` |
| Timeout error | `serverDomain: "10.255.255.1"`, `httpTimeout: 1000` | `sync` | "Request timed out." with the code `REQUEST_FAILED` |
| Check answered with an error | `serverDomain: "example.com"` | `sync`, `fetchLatestBundle` | both reject with "The check failed with status 405." and the code `REQUEST_FAILED` |
| Update in place | | start the build of the last release with a data folder, `sync`, `reload`, `ready`, set a channel and a custom id, close it. Start the new build with the same data folder | same device id, channel, custom id, title and current bundle, `state.json` keeps its values, a `sync` on a channel with a newer bundle installs it |

Run `npm run e2e:electron` in `example` as well. It covers the first sync and both rollback rows against a local mock server.

---

## Part P: Provider mode

Provider mode constructs `LiveUpdateIonicManager` directly, without a Capacitor bridge. The manager is a thin layer on `LiveUpdateApp`, so its bundles and its state are the ones of Part N. `packages/live-update/docs/testing.md` lists the cases. Two apps cover them:

- `packages/live-update/example-ionic-provider`: a plain Capacitor app (bundle id `com.example.plugin`) whose form takes `appId` and `channel` and offers the buttons `Is Provider Available?`, `Get Latest App Directory` and `Sync Manager`. Every case except code signing runs here.
- `../ionic-portals-ecommerce-demo`: a real Portals host (iOS `io.ionic.portals.ecommerce`, Android `io.ionic.demo.ecommerce`). The managers sit in `ios/Portals Ecommerce/Portals Ecommerce/AppDelegate.swift` and `android/PortalsEcommerce/app/src/main/java/io/ionic/demo/ecommerce/EcommerceApp.java`. Each portal syncs on launch, so a new bundle shows on the second launch. Code signing and the shared bundle of portals with the same app ID and channel run here.

### Rules

- One chain per device. Part P edits shared web and native files, so two device agents must not run it at the same time: create a lock file in the scratchpad with your platform name before Part P, wait while the other platform holds it, remove it when done.
- Back up every file you change with `cp -p` to a folder outside the repos, restore it the same way at the end and verify with `cmp`. Never `git checkout` these files: they may carry uncommitted changes. Files to expect: `src/index.html` and `capacitor.config.ts` of the provider example, the demo's `AppDelegate.swift`, `EcommerceApp.java`, `app/build.gradle` and `project.pbxproj`, and the demo's `web/src` marker pages.
- Use your own Cloud channels, for example `provider-<platform>-<case>`. Never upload to `default`: the auto-mode permission check blocks it as a production deploy.
- The `example` and `example-ionic-provider` apps share the bundle id `com.example.plugin`. Uninstall one before installing the other.
- `pod install` after every plugin change in the demo. The plugin's iOS sources come in as a pod there, and new files are not seen otherwise. Delete `ios/App/build` before `npx cap sync ios`.
- The two example apps use Swift Package Manager. `npx cap sync` and `npx cap run ios` rewrite the plugin's own `Package.swift` to a local Capacitor path. Back up `packages/live-update/Package.swift` and restore it like the other files.
- The demo hosts need JDK 21: `export JAVA_HOME=/opt/homebrew/opt/openjdk@21`.

### Setup

1. Provider example: `npm run build && npx cap sync`, then iOS `cd ios/App` and `xcodebuild -project App.xcodeproj -scheme App -destination 'platform=iOS Simulator,id=<udid>' -derivedDataPath build CODE_SIGNING_ALLOWED=NO build` followed by `xcrun simctl install`. Android: `npx cap run android --target emulator-5554` or gradle plus `adb install -r`.
2. Marker bundles: change the `<ion-title>` in `example-ionic-provider/src/index.html` to `Provider vN`, `npm run build`, upload `dist` with `--artifact-type zip` to your channel, restore `src/index.html`, rebuild. The bundle id in the sync result equals the Cloud build id.
3. Config variants (`serverDomain`, `httpTimeout`, `publicKey`) are not in the form. Add them under `plugins.LiveUpdate` in `example-ionic-provider/capacitor.config.ts`, `npx cap copy <platform>`, rebuild, restore.
4. Demo: the hosts take their seed from `web/build` and `featured-component/build`. Only when those are missing, run `./scripts/seed-portals.sh` from the repo root. It installs the dependencies again with `npm ci`. Point the managers at the test app and your channel, then iOS `pod install` and `xcodebuild -workspace "Portals Ecommerce.xcworkspace" -scheme "Portals Ecommerce" -configuration Debug -destination 'platform=iOS Simulator,id=<udid>' -derivedDataPath build CODE_SIGNING_ALLOWED=NO build` (the Podfile hook sets the deployment target), Android `./gradlew :app:assembleDebug`. For code signing add `"publicKey"` next to `"channel"` in both configuration maps (single-line PEM) and rebuild. Demo markers live in `web/src/pages/CheckoutPage/CheckoutPage.tsx` (`Checkout v2`), `web/src/pages/HelpPage/HelpPage.tsx` (`Get Assistance`) and `featured-component/src/components/NewFeatured.tsx` (iOS only). Build a marker bundle with `BUILD_PATH=<folder outside the repo> npm run build` in `web`, so the seed in `web/build` stays as it is.
5. Native update reset: bump `versionCode` or `versionName` in `android/app/build.gradle`, or `CURRENT_PROJECT_VERSION` or `MARKETING_VERSION` in `project.pbxproj`, reinstall without clearing data (`adb install -r`, `xcrun simctl install`), then restore the file. On Android the next build with the old `versionCode` needs an uninstall first.
6. Plugin swap in the demo: each host takes the plugin from its own `node_modules/@capawesome/capacitor-live-update`. Run `npm pack` in `packages/live-update`, move the package folder of the host to a folder outside the repos, unpack the tarball in its place and rebuild. Move the folder back at the end.

### Flows

```
maestro --device <id> test -e BUTTON="Sync Manager" -e APPID=<app id> -e CHANNEL=<channel> -e RELAUNCH=yes -e TWICE=no flows/provider-action.yaml
scripts/example-log.sh <id>                                   # prints the entries of the example's log output
scripts/device.sh <ios|android> prefs                        # state records per app ID, after force-stop on iOS
scripts/device.sh <ios|android> apps                         # bundle folders per app ID
maestro --device <id> test -e OUT=<name> flows/demo-markers-<ios|android>.yaml   # help and checkout screenshots of the demo
APP=io.ionic.portals.ecommerce scripts/device.sh ios prefs   # same for the demo (Android: APP=io.ionic.demo.ecommerce)
```

`BUTTON` takes the visible button label. Maestro reads it as a pattern, so escape a question mark: `BUTTON='Is Provider Available\?'`. `TWICE=yes` double taps it for the concurrent case, so both calls overlap. Leave `APPID` or `CHANNEL` empty to keep the form value. A filled field is not always cleared fully, so pass `RELAUNCH=yes` when you change one of them. Launch the demo with `xcrun simctl launch --console-pty <udid> io.ionic.portals.ecommerce` (the sync result lines go to stdout, not to the unified log) or `adb logcat -s EcommerceApp LiveUpdate`. On Android start the log capture into a file before the first launch, because a Maestro flow fills the log buffer. `OUT` is a plain name, not a path. The screenshots land in a `takeScreenshot` folder of the run under `~/.maestro/tests/`. Find them by their name, because the newest folder can belong to another run.

On Android the provider example can be called through the WebView DevTools socket as well, which gives the exact result: `node scripts/webview-eval.mjs 'Capacitor.Plugins.IonicProviderTest.syncManager({ appId: "<app id>", channel: "<channel>" })'`. The test plugin of the example does not pass the error code on, so `code` is always `null` there.

The state of a manager is the record of its app ID with `bundleId`, `nativeVersion` and `pendingFailure`. Its bundles live in the folder of its app ID, apart from the bundles of standalone mode, so use `apps` and not `bundles`. The keys `lastSyncedBundleId.<key>`, `lastVersionCode.<key>` and `supersededBundleIds.<key>` with `<key>` = `<appId>` or `<appId>.<channel>` only exist on a device that ran version 8 of the plugin. On iOS they carry the prefix `CapawesomeLiveUpdateIonicProvider.` in the user defaults, on Android they sit without a prefix in `shared_prefs/CapawesomeLiveUpdateIonicProvider.xml`. `prefs` prints them as well, together with the plugin's own preferences of the main web app (`CapawesomeLiveUpdate`).

### Matrix

Run each row on both platforms. "Log" is `scripts/example-log.sh`, "prefs" is `scripts/device.sh <platform> prefs`.

| Case | App | Steps | Expect |
|------|-----|-------|--------|
| Provider available | example | `Is Provider Available?` | log `available: true` |
| First sync | example | `Sync Manager` with your channel, then `Get Latest App Directory` | log shows the bundle id and a directory below the folder of the app ID, `apps` lists it, prefs hold the record with `bundleId` and `nativeVersion` |
| Sync unchanged | example | `Sync Manager` again | log `null`, no error |
| State restore | example | `force-stop`, `Get Latest App Directory` with `RELAUNCH=yes` | same directory, no sync |
| New bundle | example | upload `Provider v3`, `Sync Manager`, `apps`, `force-stop`, `Get Latest App Directory` | new id; before the relaunch `apps` lists both bundles, after it only the new one |
| Native update reset | example | bump the version code, reinstall, `Get Latest App Directory`. Repeat with the version name | log `null`, the record has no `bundleId` and the new `nativeVersion`, old bundle deleted. Only the app ID of the manager that is constructed is reset |
| Version name | demo | add `"versionName": "1.0.0"` next to `"channel"` in both configuration maps, launch twice, bump the version code, install over it, launch once. Then set `"versionName": "2.0.0"`, install over it, launch twice | after the version code bump the first launch still shows the bundle. After the new version name the first launch shows the seed and the second one the bundle |
| JavaScript API | example | after a sync install `example` over the provider example (the data stays), call `Get Bundles`, `Sync`, `Delete Bundle` with the id of the manager's bundle and `Ready` there. `autoDeleteBundles` is a config option, so `Ready` needs a build of `example` with `autoDeleteBundles: true`. Install the provider example back, `Get Latest App Directory` | the JavaScript API lists none of the manager's bundles and refuses to delete one as not found, `apps` is unchanged, same directory |
| Concurrent sync | example | a channel whose bundle is not on the device yet, `Sync Manager` with `TWICE=yes` | no error, both results name the same directory, one bundle directory |
| Offline | example | `serverDomain: "10.255.255.1"` and `httpTimeout: 1000` via config variant, `Sync Manager` | log shows an error, not `null` |
| Unknown app ID | example | `Sync Manager` with a random UUID as `APPID` | log shows "The check failed with status 404." |
| Without a URL template | example | `Sync Manager` with an app and a channel whose check answer has no `urlTemplate` | log shows the bundle id and a directory |
| Update in place | example | install the build of the last release, `Sync Manager`, note the directory and the prefs. Install the new build over it without clearing the data, `Get Latest App Directory`, `Sync Manager` | same directory without a sync, then log `null` and no error, prefs unchanged |
| Update in place | demo | build the demo with the plugin of the last release, fresh install, launch twice. Swap the plugin, rebuild, install over it, launch twice | the host compiles, same content, same bundle directory, prefs unchanged, no error in the log |
| Update from version 8 | example | install a build of version 8, `Sync Manager`, note the bundle id. Install the new build over it, `Get Latest App Directory`, `Sync Manager`, `bundles`, `apps`, prefs | log `null` first, then the bundle id and a directory below the folder of the app ID. `bundles` no longer lists the old bundle, the `CapawesomeLiveUpdateIonicProvider` keys of the app ID are gone |
| Update from version 8 | demo | build the demo with version 8 of the plugin, fresh install, launch twice. Swap the plugin, rebuild, install over it, launch three times | the host compiles. Launch one shows the seed and downloads, the next ones show the bundle. No error in the log |
| Shared bundle | demo | fresh install, launch twice, `demo-markers` | help and checkout show the channel marker, one bundle directory per app ID |
| Native channel | demo | remove `"channel"` from both configuration maps and set the native channel of the host app to your channel (`capawesome_live_update_default_channel` in `strings.xml`, `CapawesomeLiveUpdateDefaultChannel` in `Info.plist`), fresh install, launch twice. Then write another channel into the stored channel of the plugin (key `channel` in `shared_prefs/CapawesomeLiveUpdate.xml`, key `CapawesomeLiveUpdate.channel` in the user defaults) and launch twice | the marker of your channel shows both times |
| Signed, correct key | demo | channel with a bundle uploaded with `--private-key`, `publicKey` set, launch twice | marker of the signed bundle |
| Wrong key | demo | rebuild with another public key, fresh install, launch twice | log `Signature verification failed.` at both launches, the seed content stays, no bundle directory. With a `urlTemplate` in the check answer, the second launch downloads nothing and logs `Bundle failed the signature verification with this public key before and will not be downloaded.` |
| Unsigned with key | demo | back on the right key with the signed bundle active, upload an unsigned bundle to the same channel, launch twice | log `Bundle does not contain a signature.`, marker unchanged. With a `urlTemplate` in the check answer, nothing is downloaded |

### Pitfalls

- iOS writes user defaults when the app terminates. Run `scripts/device.sh ios force-stop` before `prefs`, or the pointer looks stale.
- After the JavaScript API row the provider example starts into the page of the bundle that `example` made current, because both apps share one bundle id. Tap `Reset` on that page and restart before you go on.
- The demo hosts pin a Capacitor version through the Portals library. A host on an older Capacitor major does not build with the plugin, so the demo rows need a Portals version for the Capacitor version of the plugin.
- Read the whole output of `prefs`. On a device that ran version 8, the ids of `supersededBundleIds` sit on their own lines on Android, so a filter for the key hides them.
- The demo does not reload a portal after its sync. Count launches: launch one downloads, launch two shows the bundle. Stop the app before each counted launch, because a launch of a running app does not sync. The iOS featured portal is created on the Shop tab at startup and needs the second launch as well.
- The demo's cart tab has no accessibility id on Android; `demo-markers-android.yaml` taps it by position.
- The shop of the demo shows products in a random order, so `demo-markers-ios.yaml` taps the first product card by position. Its marker checks are optional. Read the markers from the screenshots.
- On iOS the log of the demo ends when the app is stopped. Start a new `--console-pty` capture for each counted launch.
- The seed of the demo shows the same markers as the bundle of the demo's own channel. So the markers prove a bundle only for a marker build of your own. For the demo's own channel check `bundles` and the prefs.

---

## Part N: Native API

The native class `LiveUpdateApp` updates another web app in the same native app, with its own bundles and its own state per app ID. `packages/live-update/docs/testing.md` lists the cases. One app covers them:

- `packages/live-update/example-native-api`: a plain Capacitor app (bundle id `com.example.plugin`) without a `LiveUpdate` configuration. Its form takes `appId`, `channel`, `versionName` and `versionCode` and offers the buttons `Fetch Latest Bundle`, `Sync`, `Rollback`, `Get Bundle Directory` and `Get Bundle ID`. Each tap creates a new `LiveUpdateApp` from the form.

### Rules

The rules of Part P hold here too: one chain per device with the lock file, back up every file you change and restore it with `cp -p`, use your own channels, uninstall the other example apps first, and back up the plugin's `Package.swift` before `npx cap sync`.

### Setup

1. Build and install like the provider example in Part P, from `example-native-api`.
2. Marker bundles: any web build works, because the example only reads the folder and never shows the bundle. Change the `<ion-title>` in `example-native-api/src/index.html` to `Native API vN`, `npm run build`, upload `dist` with `--artifact-type zip` to your channel, restore the file. Add `--custom-property forced=true` for the check before the download.
3. The row with two apps needs a second Cloud app with its own bundle.
4. Native update reset: as in Part P, step 5.

### Flows

```
maestro --device <id> test -e BUTTON="Sync" -e APPID=<app id> -e CHANNEL=<channel> -e VERSIONNAME= -e VERSIONCODE= -e RELAUNCH=yes -e TWICE=no flows/app-action.yaml
scripts/example-log.sh <id>                  # prints the entries of the example's log output
scripts/device.sh <ios|android> apps         # bundle folders per app ID
scripts/device.sh <ios|android> prefs        # state records per app ID, after force-stop on iOS
```

`BUTTON` takes the visible button label. Leave `APPID`, `CHANNEL`, `VERSIONNAME` or `VERSIONCODE` empty to keep the form value, and pass `RELAUNCH=yes` when you change one of them. The test plugin writes the download progress of a `Sync` to the native log, one line `Download progress: <bytes>/<total>` per value. On Android the test plugin can be called through the WebView DevTools socket as well: `node scripts/webview-eval.mjs 'Capacitor.Plugins.LiveUpdateAppTest.sync({ appId: "<app id>", channel: "<channel>" })'`.

### Matrix

Run each row on both platforms. "Log" is `scripts/example-log.sh`.

| Case | Steps | Expect |
|------|-------|--------|
| No configuration | fresh install, launch, read the device log before the first tap | no update check and no error from the plugin |
| Invalid app ID | `Sync` with `APPID=abc` | log shows "appId must be a UUID." |
| Unknown app ID | `Sync` with a random UUID as `APPID` | log shows "The check failed with status 404.", `apps` lists no bundle |
| First sync | `Sync` with your app ID and channel, then `Get Bundle Directory` | log shows `nextBundleId` and a directory below the folder of the app ID, `apps` lists the bundle, prefs hold the record with `bundleId` and `nativeVersion` |
| Sync unchanged | `Sync` again | `nextBundleId` is `null`, no error |
| State restore | `force-stop`, `Get Bundle Directory` with `RELAUNCH=yes` | same directory, no sync |
| Check before download | upload `Native API v2` with a custom property, `Fetch Latest Bundle`, `Get Bundle ID` | log shows the new id and the custom properties, then the old id. `apps` is unchanged |
| New bundle | `Sync`, `apps`, `force-stop`, `Get Bundle ID` with `RELAUNCH=yes` | new id. Before the relaunch `apps` lists both bundles, after it only the new one |
| Two apps | `Sync` with the second app ID | `apps` lists two folders, each with its own bundle. prefs hold two records |
| Concurrent sync | a channel whose bundle is not on the device yet, `Sync` with `TWICE=yes` | no error, both results name the same bundle, one bundle directory |
| JavaScript API | after a sync install `example` over this example (the data stays), call `Sync`, `Get Bundles` and `Ready` there. `autoDeleteBundles` is a config option, so `Ready` needs a build of `example` with `autoDeleteBundles: true`. Install this example back, `Get Bundle Directory` | the JavaScript API lists only its own bundle, `apps` is unchanged, same directory |
| Native update reset | bump the version code, reinstall, `Get Bundle ID`. Repeat with the version name | `null`, the record has no `bundleId` and the new `nativeVersion`, old bundle deleted |
| Version name | `Sync` with `VERSIONNAME=1.0.0`, bump the version code, reinstall, `Get Bundle ID` with `VERSIONNAME=1.0.0`, then with `VERSIONNAME=2.0.0` | first the same id, then `null`. The device of the app in Capawesome Cloud shows `1.0.0` as its app version name |
| Version code | `Sync` with `VERSIONCODE=7`, prefs, then `Get Bundle ID` with `VERSIONCODE=8` | the record holds `nativeVersion` `(7)` and the bundle, then `null`. The device of the app in Capawesome Cloud shows `7` as its app version code |
| Failed download | a channel whose bundle cannot be installed, `Sync`, prefs, `Fetch Latest Bundle`, prefs | `Sync` shows an error. The record holds `pendingFailure` after it and no longer after the next check |
| Rollback | after a sync: `Rollback` (the page passes the bundle in use), `Get Bundle ID`, prefs, `Sync`, `Fetch Latest Bundle`, prefs | `null` after the rollback. The record holds `blockedBundleIds` and `pendingFailure`. The `Sync` installs nothing and the device log says "Bundle is blocked and will not be downloaded.". The record no longer holds `pendingFailure` after the next check |
| Rollback of another bundle | Android only, through `webview-eval.mjs`: after a sync call `LiveUpdateAppTest.rollback({ appId, bundleId: "<another id>" })`, then `getBundleId`, then `sync` | `null` after the rollback, the record blocks only the given id. The `sync` returns the bundle from before and the native log shows no download progress line |
| Download progress | a channel whose bundle is not on the device yet, `Sync`, read the native log, then `Sync` once more | the log shows lines `Download progress:` that end at the total. The second `Sync` adds no such line |

### Pitfalls

- A tap on `Get Bundle Directory` or `Get Bundle ID` with a new `versionName` or `versionCode` already forgets the bundle, because every tap creates a `LiveUpdateApp`.
- iOS writes user defaults when the app terminates. Run `scripts/device.sh ios force-stop` before `prefs`.
- The old bundle of the row "New bundle" is deleted at the first tap after the relaunch, not at the launch itself.
- After the JavaScript API row this example starts into the page of the bundle that `example` made current. Tap `Reset` on that page and restart before you go on.

---

## Cleanup

Revert `capacitor.config.ts`, stop the local server, `adb reverse --remove tcp:8000`, and delete the Cloud app with `npx @capawesome/cli apps:delete --app-id <id> -y` unless the user wants to keep it. After Part E, revert `electron/capacitor.electron.config.ts` and delete the data folders you created. After Part P and Part N, restore the backed-up files, remove the lock file and uninstall the example apps and the demo from both devices.
