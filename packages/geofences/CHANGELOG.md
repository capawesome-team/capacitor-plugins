# Changelog

## 0.4.0

### Minor Changes

- [`b4eed20062cea5c719f907cc3da60f69b30c3fc8`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/b4eed20062cea5c719f907cc3da60f69b30c3fc8) ([#758](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/758)): refactor(android)!: no longer read the Gradle version variables of the native SDKs (see `BREAKING.md`)

- [`414b492d83653d3fd614f9f66735f610b866edf5`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/414b492d83653d3fd614f9f66735f610b866edf5) ([#738](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/738)): feat!: update to Capacitor 9 (see `BREAKING.md`)

- [`f922686f274e40e72f3746d45d643b91db7488b3`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/f922686f274e40e72f3746d45d643b91db7488b3) ([#686](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/686)): feat(ios)!: trigger an enter transition immediately if the device is already inside a geofence that was just added, as on Android (see `BREAKING.md`)

- [`f922686f274e40e72f3746d45d643b91db7488b3`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/f922686f274e40e72f3746d45d643b91db7488b3) ([#686](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/686)): feat!: replace the displayed notification of the same geofence and transition type instead of adding a second one (see `BREAKING.md`)

- [`f922686f274e40e72f3746d45d643b91db7488b3`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/f922686f274e40e72f3746d45d643b91db7488b3) ([#686](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/686)): feat!: replace the `notification` option with `notifications`, which holds one notification per transition type (see `BREAKING.md`)

- [`f922686f274e40e72f3746d45d643b91db7488b3`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/f922686f274e40e72f3746d45d643b91db7488b3) ([#686](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/686)): refactor!: rename the `geofenceTransition` event to `transitionDetected` (see `BREAKING.md`)

- [`343f40809430287662be4dbfa6c0a5fce0214e0d`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/343f40809430287662be4dbfa6c0a5fce0214e0d) ([#761](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/761)): feat(android)!: update the default of the `androidxWorkVersion` variable to `2.12.0` (see `BREAKING.md`)

### Patch Changes

- [`109a2d2948eddf567d01472bf8cb84e83c16eff7`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/109a2d2948eddf567d01472bf8cb84e83c16eff7) ([#730](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/730)): refactor(android): ship the ProGuard rules with the plugin

- [`f922686f274e40e72f3746d45d643b91db7488b3`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/f922686f274e40e72f3746d45d643b91db7488b3) ([#686](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/686)): feat(android): upload queued transitions as expedited work

- [`f922686f274e40e72f3746d45d643b91db7488b3`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/f922686f274e40e72f3746d45d643b91db7488b3) ([#686](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/686)): fix(android): ignore the initial enter transition for geofences with `notifyOnEnter: false`

- [`f922686f274e40e72f3746d45d643b91db7488b3`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/f922686f274e40e72f3746d45d643b91db7488b3) ([#686](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/686)): fix(android): upload a new transition right away instead of waiting for the backoff of a failed attempt

- [`f922686f274e40e72f3746d45d643b91db7488b3`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/f922686f274e40e72f3746d45d643b91db7488b3) ([#686](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/686)): feat(ios): display geofence notifications while the app is in the foreground, as on Android

- [`f922686f274e40e72f3746d45d643b91db7488b3`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/f922686f274e40e72f3746d45d643b91db7488b3) ([#686](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/686)): feat: open the app when a geofence notification is tapped and emit the `notificationActionPerformed` event

- [`f922686f274e40e72f3746d45d643b91db7488b3`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/f922686f274e40e72f3746d45d643b91db7488b3) ([#686](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/686)): feat: add the `id` option to `GeofenceNotification`

- [`f922686f274e40e72f3746d45d643b91db7488b3`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/f922686f274e40e72f3746d45d643b91db7488b3) ([#686](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/686)): fix(ios): add a privacy manifest

- [`ea281259bd43a670060cf871510dec394526f834`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/ea281259bd43a670060cf871510dec394526f834) ([#774](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/774)): docs: correct the platforms in the method descriptions

- [`75d18fbc4d22f63bdc4c61c15dc561c7e8766cbe`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/75d18fbc4d22f63bdc4c61c15dc561c7e8766cbe) ([#772](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/772)): refactor: change the message of the `UNAVAILABLE` error to "This method is not available on this device."

- [`13be6e91a27145d495ac1ac3284570e279bdc246`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/13be6e91a27145d495ac1ac3284570e279bdc246) ([#780](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/780)): refactor: use one message for each of the `UNAVAILABLE` and `UNIMPLEMENTED` errors

- [`109a2d2948eddf567d01472bf8cb84e83c16eff7`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/109a2d2948eddf567d01472bf8cb84e83c16eff7) ([#730](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/730)): chore: update the `LICENSE` file

## 0.3.1

### Patch Changes

- [`6752b79063fa8695c0e191d98b9a3a1c1196fcff`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/6752b79063fa8695c0e191d98b9a3a1c1196fcff) ([#723](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/723)): fix(android): AGP 9.0 no longer supports `proguard-android.txt`

## 0.3.0

### Minor Changes

- [`c62a0866be52f16e4badac0c35297ce837439b63`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/c62a0866be52f16e4badac0c35297ce837439b63) ([#629](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/629)): feat!: remove the `androidExpirationDuration` option; geofences no longer expire automatically (see `BREAKING.md`)

### Patch Changes

- [`f92b2a280362c0b802531818f10f03edecf8b642`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/f92b2a280362c0b802531818f10f03edecf8b642) ([#611](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/611)): fix(ios): reject `addGeofences(...)` if a geofence could not be registered, settle the call on every failure and keep previously monitored regions

- [`18cfa11e390b4a822a271d056fa65f7080f44fb1`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/18cfa11e390b4a822a271d056fa65f7080f44fb1) ([#610](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/610)): fix(android): make `removeAllGeofences()` remove every registered geofence even when the store is unreadable

- [`18cfa11e390b4a822a271d056fa65f7080f44fb1`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/18cfa11e390b4a822a271d056fa65f7080f44fb1) ([#610](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/610)): fix(android): skip unreadable geofences instead of failing every read of the store

## 0.2.1

### Patch Changes

- [`d31e7c2b33eeabfaf0635b84b39d069c549bf50c`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/d31e7c2b33eeabfaf0635b84b39d069c549bf50c) ([#555](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/555)): fix(ios): remove the SPM test target that made the published package unresolvable by SwiftPM

## 0.2.0

### Minor Changes

- [`49627f959ebc811974cfec03fbbf5b01bcb12974`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/49627f959ebc811974cfec03fbbf5b01bcb12974) ([#542](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/542)): feat!: add a durable transition queue that survives app termination (see `BREAKING.md`)

## 0.1.0

### Minor Changes

- [`d730357dccdf6363e58ec478e4ed98bcdbc2565a`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/d730357dccdf6363e58ec478e4ed98bcdbc2565a) ([#491](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/491)): Initial release 🎉
