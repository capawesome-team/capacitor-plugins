# Changelog

## 0.3.0

### Minor Changes

- [`b4eed20062cea5c719f907cc3da60f69b30c3fc8`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/b4eed20062cea5c719f907cc3da60f69b30c3fc8) ([#758](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/758)): refactor(android)!: no longer read the Gradle version variables of the native SDKs (see `BREAKING.md`)

- [`414b492d83653d3fd614f9f66735f610b866edf5`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/414b492d83653d3fd614f9f66735f610b866edf5) ([#738](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/738)): feat!: update to Capacitor 9 (see `BREAKING.md`)

### Patch Changes

- [`076a08906cb5f8f08ac02c63fd0e394c8f5dbc5f`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/076a08906cb5f8f08ac02c63fd0e394c8f5dbc5f) ([#819](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/819)): fix(ios): add a privacy manifest

- [`109a2d2948eddf567d01472bf8cb84e83c16eff7`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/109a2d2948eddf567d01472bf8cb84e83c16eff7) ([#730](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/730)): refactor(android): ship the ProGuard rules with the plugin

- [`13be6e91a27145d495ac1ac3284570e279bdc246`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/13be6e91a27145d495ac1ac3284570e279bdc246) ([#780](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/780)): refactor: use one message for each of the `UNAVAILABLE` and `UNIMPLEMENTED` errors

- [`ca18560f2eef00febb0d2fcadf5542e0df4d8988`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/ca18560f2eef00febb0d2fcadf5542e0df4d8988) ([#777](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/777)): refactor: change the message of the `UNIMPLEMENTED` error to "This method is not implemented on this platform."

- [`109a2d2948eddf567d01472bf8cb84e83c16eff7`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/109a2d2948eddf567d01472bf8cb84e83c16eff7) ([#730](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/730)): chore: update the `LICENSE` file

## 0.2.3

### Patch Changes

- [`6752b79063fa8695c0e191d98b9a3a1c1196fcff`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/6752b79063fa8695c0e191d98b9a3a1c1196fcff) ([#723](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/723)): fix(android): AGP 9.0 no longer supports `proguard-android.txt`

## 0.2.2

### Patch Changes

- [`6f52d428b5d8ccb888162bb942fa02ba47371a87`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/6f52d428b5d8ccb888162bb942fa02ba47371a87) ([#579](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/579)): fix(android): no longer count a position that could not be stored, which caused queued positions to be deleted

- [`6f52d428b5d8ccb888162bb942fa02ba47371a87`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/6f52d428b5d8ccb888162bb942fa02ba47371a87) ([#579](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/579)): fix(android): fix a crash when an upload completes after the service has been destroyed

- [`6f52d428b5d8ccb888162bb942fa02ba47371a87`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/6f52d428b5d8ccb888162bb942fa02ba47371a87) ([#579](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/579)): fix(ios): fix a crash when `extras` contains a value that cannot be persisted

## 0.2.1

### Patch Changes

- [`d31e7c2b33eeabfaf0635b84b39d069c549bf50c`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/d31e7c2b33eeabfaf0635b84b39d069c549bf50c) ([#555](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/555)): fix(ios): remove the SPM test target that made the published package unresolvable by SwiftPM

## 0.2.0

### Minor Changes

- [`49627f959ebc811974cfec03fbbf5b01bcb12974`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/49627f959ebc811974cfec03fbbf5b01bcb12974) ([#542](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/542)): feat!: add a durable position queue that survives app termination (see `BREAKING.md`)

### Patch Changes

- [`49627f959ebc811974cfec03fbbf5b01bcb12974`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/49627f959ebc811974cfec03fbbf5b01bcb12974) ([#542](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/542)): feat(android): support the `androidForceLocationManager` option in `getCurrentPosition(...)`

- [`49627f959ebc811974cfec03fbbf5b01bcb12974`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/49627f959ebc811974cfec03fbbf5b01bcb12974) ([#542](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/542)): fix(android): resolve or reject every method call if the background service cannot be connected

## 0.1.0

### Minor Changes

- [`d730357dccdf6363e58ec478e4ed98bcdbc2565a`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/d730357dccdf6363e58ec478e4ed98bcdbc2565a) ([#491](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/491)): Initial release 🎉
