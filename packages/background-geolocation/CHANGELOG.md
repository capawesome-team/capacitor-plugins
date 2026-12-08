# Changelog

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
