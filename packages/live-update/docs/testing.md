# Testing

The following test cases should be covered when testing the plugin:

- [ ] Verify that the live update fails when the wrong public key is used.
- [ ] Verify that after a signature verification failure of a bundle with a URL template, the next `sync()` with the same public key rejects with "Signature verification failed." without a download and without a new failure report, that another public key downloads the bundle again, and that a new bundle is downloaded.
- [ ] Verify that with a `publicKey`, a bundle with a URL template and without a signature fails with "Bundle does not contain a signature.", and a public key that cannot be read fails with "Invalid public key.", both before the download.
- [ ] Verify that the live update fails when the checksum of the downloaded file does not match the expected checksum.
- [ ] Verify that a rollback is performed when the `ready()` method is not called within the `readyTimeout` period.
- [ ] Verify that no rollback is performed when the `ready()` method is called within the `readyTimeout` period.
- [ ] Verify that the live update is still applied after restarting the app.
- [ ] Verify that `sync()` and `fetchLatestBundle()` reject with `REQUEST_FAILED` when the server answers the update check with an error, for example with status 404 or 500.
- [ ] Verify that `sync()`, `downloadLatestBundle()` and `fetchLatestBundle()` resolve with no update when the server answers the update check with status 429 or 503, and that no further check is made while the wait lasts.
- [ ] Verify that a rollback and a failed download are reported with the next update check.
- [ ] Verify that `ready()` reports no rollback when the `readyTimeout` period ran out while the built-in bundle was in use.
- [ ] Verify that the correct timeout error is thrown when the server does not respond within the `timeout` period.
- [ ] Verify that the `background` auto update strategy performs updates in the background on app start and resumes.
- [ ] Verify that rolled back bundles are blocked from being applied again if `autoBlockRolledBackBundles` is set to true, also when `sync()` runs before the next `ready()` call.
- [ ] Verify that the live update is applied after calling `reload()`.
- [ ] Verify that a ZIP bundle whose `index.html` sits in a subfolder is unwrapped and applied.
- [ ] Verify that a manifest update reuses the unchanged files of the current bundle, also under a new path, and the resulting bundle is complete.
- [ ] Verify that the temporary download files are deleted after the bundle has been added (ZIP and manifest).
- [ ] Verify that the temporary download files are deleted when a download fails (network error, malformed URL, checksum mismatch, signature verification failure).
- [ ] Verify that a file download is tried again up to two times after a lost connection and after a status from 500 to 599, for a ZIP and a manifest bundle, and that the bundle is complete.
- [ ] Verify that a file download fails after one request when the server answers with status 404, when the request times out and, on Android, when the disk is full.
- [ ] Verify that leftovers of interrupted downloads are deleted on plugin load.
- [ ] Verify that the manual flow with `fetchLatestBundle()`, `downloadLatestBundle()` and `setNextBundle()` installs a ZIP bundle and a manifest bundle, and that `downloadLatestBundle()` does not set the next bundle.
- [ ] Verify that `downloadLatestBundle()` returns the latest bundle without a download when the bundle is already on the device, and returns no bundle when the bundle is blocked or is the current bundle.
- [ ] Verify that `fetchLatestBundle()` returns `artifactType`, `checksum`, `downloadUrl` and `signature` only for a self-hosted bundle, and that the manual flow with `downloadBundle()` installs such a bundle.
- [ ] Verify that `fetchLatestBundle()` returns the latest bundle with its custom properties when the app already uses it, and that `sync()` then downloads nothing.
- [ ] Verify that a bundle whose check answer has no URL template is installed from its plain address.
- [ ] Verify that a self-hosted bundle is installed from its registered address.
- [ ] Verify that a manifest with a file path outside of the bundle is rejected.
- [ ] Verify that `downloadBundle()`, `setNextBundle()` and `sync()` reject with the error codes `BUNDLE_ALREADY_EXISTS`, `BUNDLE_NOT_FOUND` and `SYNC_IN_PROGRESS`, and that `downloadLatestBundle()` rejects with `SYNC_IN_PROGRESS` while a sync is in progress.
- [ ] Verify that an app that is updated from the last release keeps its device ID, its current bundle, its next bundle, its blocked bundles, its channel and its custom ID.

## Electron

The Electron platform has its own engine, its own storage and its own rollback at the next start. It supports ZIP bundles only. These cases need their own run:

- [ ] Verify that a ZIP bundle is applied after `reload()` and after a restart of the app.
- [ ] Verify that a rollback is performed when `ready()` is not called within the `readyTimeout` period, in the same session and at the next start.
- [ ] Verify that rolled back bundles are blocked from being applied again if `autoBlockRolledBackBundles` is set to true.
- [ ] Verify that the live update fails when the wrong public key is used.
- [ ] Verify that after a signature verification failure of a bundle with a URL template, the next `sync()` with the same public key rejects with "Signature verification failed." without a download and without a new failure report, that another public key downloads the bundle again, and that a new bundle is downloaded.
- [ ] Verify that a signed bundle installs with a `publicKey` that is written in one line.
- [ ] Verify that a rollback and a failed download are reported with the next update check.
- [ ] Verify that `sync()` and `fetchLatestBundle()` resolve with no update when the server answers the update check with status 429 or 503, and that no further check is made while the wait lasts.
- [ ] Verify that a manifest bundle is rejected.
- [ ] Verify that `sync()` returns the custom properties of the next bundle.
- [ ] Verify that `downloadLatestBundle()` downloads a ZIP bundle without setting it as the next bundle.
- [ ] Verify the error codes `BUNDLE_ALREADY_EXISTS`, `BUNDLE_NOT_FOUND`, `SYNC_IN_PROGRESS` and `REQUEST_FAILED`.
- [ ] Verify that an app that is updated from the last release keeps its device ID, its current bundle, its channel and its custom ID.

## Provider mode

In provider mode, an Ionic Portals host constructs `LiveUpdateIonicManager` directly and calls `sync()` on it. There is no Capacitor bridge and no JavaScript API. The manager is a thin layer on `LiveUpdateApp` and keeps its bundles and its state per app ID, so these cases need their own run:

- [ ] Verify that `sync()` installs the bundle of the channel and returns its metadata.
- [ ] Verify that a second `sync()` without a new bundle returns no update and no error.
- [ ] Verify that the latest app directory is restored after a restart without a sync.
- [ ] Verify that a newer bundle replaces the current one and the old bundle is deleted at the next start of the app.
- [ ] Verify that a native app update (new version code or new version name) forgets the latest app directory and deletes the old bundle.
- [ ] Verify that a manager with `versionName` or `versionCode` keeps its bundle after a native app update and forgets it when the value changes.
- [ ] Verify that two concurrent syncs for the same app ID download the bundle once and do not fail.
- [ ] Verify that `sync()` fails with an error when the device is offline.
- [ ] Verify that `sync()` fails with an error for an unknown app ID.
- [ ] Verify that `sync()` installs a bundle whose check answer has no URL template.
- [ ] Verify that a manager without `channel` that the host constructs itself uses the native channel configuration, and that a value set via `setChannel()` has no effect on it.
- [ ] Verify that `getBundles()`, `deleteBundle()` and `ready()` with `autoDeleteBundles` do not reach the bundles of a manager.
- [ ] Verify that a host that is updated from the last release of the plugin still compiles, keeps its latest app directory and reports no update on the next `sync()`. This holds from version 9 on.
- [ ] Verify that a host that is updated from version 8 of the plugin still compiles, serves the seed content once, downloads its bundle again with the next `sync()`, and no longer holds the bundles that version 8 stored for the manager.
- [ ] Verify that a signed bundle installs with the correct `publicKey`, and that an unsigned bundle or a wrong `publicKey` fails with a signature error and keeps the current bundle.

Two apps cover these cases:

- `example-ionic-provider` is a plain Capacitor app with a small test plugin. Its form takes an app ID and a channel and offers the buttons `Is Provider Available?`, `Get Latest App Directory` and `Sync Manager`. Use it for every case except code signing, because the form has no `publicKey` field.
- The [`ionic-portals-ecommerce-demo`](https://github.com/capawesome-team/ionic-portals-ecommerce-demo) repository is a real Portals host. It syncs each portal on launch, so a bundle shows up on the second launch. Use it for code signing (set `publicKey` in the manager configuration) and for the shared bundle of portals with the same app ID.

Check the result on each platform:

- iOS: launch with `xcrun simctl launch --console-pty <udid> <bundle id>` to see the sync result lines. Bundles live in `Library/NoCloud/capawesome_capacitor_live_update_apps/<app ID>` of the app container, the state in the app's user defaults under `capawesome_capacitor_live_update_apps_<app ID>`.
- Android: filter logcat with the tag `LiveUpdate`. Bundles live in `files/capawesome_capacitor_live_update_apps/<app ID>`, the state in `shared_prefs/capawesome_capacitor_live_update_apps.xml` (read both with `adb shell run-as <package>`).
- Take screenshots with Maestro to confirm which bundle a portal shows.

## Native API

The native class `LiveUpdateApp` updates another web app in the same native app. It has its own bundles and its own state per app ID, next to the JavaScript API. These cases need their own run:

- [ ] Verify that `sync()` installs the bundle of the channel into the folder of the app ID and returns its bundle ID and its custom properties.
- [ ] Verify that a second `sync()` without a new bundle returns no bundle and no error.
- [ ] Verify that the bundle directory is restored after a restart without a sync.
- [ ] Verify that a newer bundle replaces the current one and the old bundle is deleted at the next start of the app.
- [ ] Verify that `fetchLatestBundle()` returns the latest bundle with its custom properties and downloads nothing.
- [ ] Verify that two app IDs side by side keep their own bundle and their own state.
- [ ] Verify that the JavaScript API keeps its own current bundle next to a `LiveUpdateApp`, and that `getBundles()`, `deleteBundle()` and `ready()` with `autoDeleteBundles` do not reach the bundles of a `LiveUpdateApp`.
- [ ] Verify that a native app update (new version code or new version name) forgets the bundle and deletes it.
- [ ] Verify that with `versionName` or `versionCode` the update check sends this value in place of the value of the native app, the bundle survives a native app update, and the bundle is forgotten when the value changes.
- [ ] Verify that `sync()` works in an app that has no `LiveUpdate` configuration, and that the plugin does nothing else in such an app.
- [ ] Verify that an app ID that is not a UUID is rejected.
- [ ] Verify that a failed download is reported with the next update check of the same app ID.
- [ ] Verify that `rollback(...)` blocks the given bundle and leaves the app without a bundle, that a later `sync()` does not install this bundle again, and that the next update check reports it as failed.
- [ ] Verify that `rollback(...)` with the ID of another bundle than the one in use does not block the bundle in use, and that the next `sync()` uses that bundle again without a download.
- [ ] Verify that the download progress listener is called during a `sync()` that downloads a bundle, and not for a bundle that is already on the device.
- [ ] Verify that `fetchLatestBundle()` and `sync()` return the custom properties of the bundle.
- [ ] Verify that another Capacitor plugin can use `LiveUpdateApp` with the setup of the [guide](./native-api.md#use-it-in-your-own-plugin).

The `example-native-api` app covers these cases. It is a plain Capacitor app with a small test plugin. Its form takes an app ID, a channel, a version name and a version code and offers one button per function of `LiveUpdateApp`. Bundles and state live in the same places as in provider mode.

The `test-live-update` skill in `.claude/skills/test-live-update` runs these cases with Maestro on the iOS simulator and the Android emulator. Electron is Part E of the skill and runs without Maestro. Provider mode is Part P. The native API is Part N.
