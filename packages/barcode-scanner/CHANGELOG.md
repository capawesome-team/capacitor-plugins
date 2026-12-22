# Changelog

## 0.2.1

### Patch Changes

- [`199fc61f29e800d8e12bf38fabbcc0f4671338c1`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/199fc61f29e800d8e12bf38fabbcc0f4671338c1) ([#855](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/855)): fix(android): detect dense barcodes by using a higher camera resolution

## 0.2.0

### Minor Changes

- [`b4eed20062cea5c719f907cc3da60f69b30c3fc8`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/b4eed20062cea5c719f907cc3da60f69b30c3fc8) ([#758](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/758)): refactor(android)!: no longer read the Gradle version variables of the native SDKs (see `BREAKING.md`)

- [`414b492d83653d3fd614f9f66735f610b866edf5`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/414b492d83653d3fd614f9f66735f610b866edf5) ([#738](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/738)): feat!: update to Capacitor 9 (see `BREAKING.md`)

- [`43839a0e950ce1a1c46ef4da2e28bd5594a26d63`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/43839a0e950ce1a1c46ef4da2e28bd5594a26d63) ([#741](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/741)): refactor!: no longer repeat the error code in `error.data` (see `BREAKING.md`)

- [`343f40809430287662be4dbfa6c0a5fce0214e0d`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/343f40809430287662be4dbfa6c0a5fce0214e0d) ([#761](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/761)): feat(android)!: update the default of the `androidxCameraVersion` variable to `1.7.0` (see `BREAKING.md`)

- [`a22d5c28598b5b0c1473e14e9cce7d2044b965a1`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/a22d5c28598b5b0c1473e14e9cce7d2044b965a1) ([#781](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/781)): fix!: use the right error code for unavailable and unimplemented methods (see `BREAKING.md`)

### Patch Changes

- [`109a2d2948eddf567d01472bf8cb84e83c16eff7`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/109a2d2948eddf567d01472bf8cb84e83c16eff7) ([#730](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/730)): refactor(android): ship the ProGuard rules with the plugin

- [`a42af5cbc5631098b0c09fdfcd81985b91cf6f99`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/a42af5cbc5631098b0c09fdfcd81985b91cf6f99) ([#784](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/784)): feat: add `isAvailable` to the result of `isAvailable()` and deprecate `available`

- [`361625ffe65db13ce9320ae0a09a6f380cc13663`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/361625ffe65db13ce9320ae0a09a6f380cc13663) ([#834](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/834)): fix(android): keep ML Kit working in release builds with R8 and AGP 9

- [`109a2d2948eddf567d01472bf8cb84e83c16eff7`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/109a2d2948eddf567d01472bf8cb84e83c16eff7) ([#730](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/730)): chore: update the `LICENSE` file

## 0.1.8

### Patch Changes

- [`6752b79063fa8695c0e191d98b9a3a1c1196fcff`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/6752b79063fa8695c0e191d98b9a3a1c1196fcff) ([#723](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/723)): fix(android): AGP 9.0 no longer supports `proguard-android.txt`

## 0.1.7

### Patch Changes

- [`94763e9aaf1121abc16770780fc8693da0b77327`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/94763e9aaf1121abc16770780fc8693da0b77327) ([#717](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/717)): fix: set the error code on `error.code`, not only on `error.data.code`

## 0.1.6

### Patch Changes

- [`7dd428d3e6f991ad848d94a888587b4df7dac248`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/7dd428d3e6f991ad848d94a888587b4df7dac248) ([#700](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/700)): feat(ios): detect barcodes from the camera frames with the Vision framework

## 0.1.5

### Patch Changes

- [`5bfa400346f51925636bf104622fb6a028d2d77a`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/5bfa400346f51925636bf104622fb6a028d2d77a) ([#648](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/648)): fix(ios): detect barcodes in the whole detection area on iPads with the front camera on the landscape edge

## 0.1.4

### Patch Changes

- [`65c52879f9ef80973863a369312d123bface993d`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/65c52879f9ef80973863a369312d123bface993d) ([#594](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/594)): fix(android): deduplicate barcodes without a text value by their raw bytes

## 0.1.3

### Patch Changes

- [`c2b1f69295ae237d9845c0af3a7c12c765acedf7`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/c2b1f69295ae237d9845c0af3a7c12c765acedf7) ([#574](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/574)): fix(ios): fix a crash when the scan is stopped while the capture session is still shutting down

## 0.1.2

### Patch Changes

- [`d31e7c2b33eeabfaf0635b84b39d069c549bf50c`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/d31e7c2b33eeabfaf0635b84b39d069c549bf50c) ([#555](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/555)): fix(ios): remove the SPM test target that made the published package unresolvable by SwiftPM

## 0.1.1

### Patch Changes

- [`1baa682e09d47d26ca1a67b0e9f347c40100efb7`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/1baa682e09d47d26ca1a67b0e9f347c40100efb7) ([#547](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/547)): feat: add `getAvailableCameras()` method to get the cameras available on the device

## 0.1.0

### Minor Changes

- [`d730357dccdf6363e58ec478e4ed98bcdbc2565a`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/d730357dccdf6363e58ec478e4ed98bcdbc2565a) ([#491](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/491)): Initial release 🎉
