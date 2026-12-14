# Changelog

## 0.3.0

### Minor Changes

- [`b4eed20062cea5c719f907cc3da60f69b30c3fc8`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/b4eed20062cea5c719f907cc3da60f69b30c3fc8) ([#758](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/758)): refactor(android)!: no longer read the Gradle version variables of the native SDKs (see `BREAKING.md`)

- [`414b492d83653d3fd614f9f66735f610b866edf5`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/414b492d83653d3fd614f9f66735f610b866edf5) ([#738](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/738)): feat!: update to Capacitor 9 (see `BREAKING.md`)

- [`43839a0e950ce1a1c46ef4da2e28bd5594a26d63`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/43839a0e950ce1a1c46ef4da2e28bd5594a26d63) ([#741](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/741)): refactor!: no longer repeat the error code in `error.data` (see `BREAKING.md`)

- [`343f40809430287662be4dbfa6c0a5fce0214e0d`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/343f40809430287662be4dbfa6c0a5fce0214e0d) ([#761](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/761)): feat(android)!: update OkHttp to `5.5.1` (see `BREAKING.md`)

- [`13be6e91a27145d495ac1ac3284570e279bdc246`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/13be6e91a27145d495ac1ac3284570e279bdc246) ([#780](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/780)): fix!: use the right error code for unavailable and unimplemented methods (see `BREAKING.md`)

- [`ea281259bd43a670060cf871510dec394526f834`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/ea281259bd43a670060cf871510dec394526f834) ([#774](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/774)): fix!: use the right error code for unavailable and unimplemented methods (see `BREAKING.md`)

### Patch Changes

- [`109a2d2948eddf567d01472bf8cb84e83c16eff7`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/109a2d2948eddf567d01472bf8cb84e83c16eff7) ([#730](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/730)): refactor(android): ship the ProGuard rules with the plugin

- [`076a08906cb5f8f08ac02c63fd0e394c8f5dbc5f`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/076a08906cb5f8f08ac02c63fd0e394c8f5dbc5f) ([#819](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/819)): fix(ios): add a privacy manifest

- [`109a2d2948eddf567d01472bf8cb84e83c16eff7`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/109a2d2948eddf567d01472bf8cb84e83c16eff7) ([#730](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/730)): chore: update the `LICENSE` file

## 0.2.3

### Patch Changes

- [`6752b79063fa8695c0e191d98b9a3a1c1196fcff`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/6752b79063fa8695c0e191d98b9a3a1c1196fcff) ([#723](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/723)): fix(android): AGP 9.0 no longer supports `proguard-android.txt`

## 0.2.2

### Patch Changes

- [`94763e9aaf1121abc16770780fc8693da0b77327`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/94763e9aaf1121abc16770780fc8693da0b77327) ([#717](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/717)): fix: set the error code on `error.code`, not only on `error.data.code`

## 0.2.1

### Patch Changes

- [`2d98302f71e61f726608156cfc5ebe00423b5e69`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/2d98302f71e61f726608156cfc5ebe00423b5e69) ([#684](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/684)): fix(android): keep the foreground service running when the next transfer starts right after the last one finished instead of dropping it or crashing with `Context.startForegroundService() did not then call Service.startForeground()`

## 0.2.0

### Minor Changes

- [`ff6e374b7e8aada397fa113e3d82afd6f9b9806f`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/ff6e374b7e8aada397fa113e3d82afd6f9b9806f) ([#679](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/679)): feat!: report transfers stopped by the system in the new `interrupted` state with an `interruptionReason` and a `transferInterrupted` event instead of `failed` (see `BREAKING.md`)

- [`ff6e374b7e8aada397fa113e3d82afd6f9b9806f`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/ff6e374b7e8aada397fa113e3d82afd6f9b9806f) ([#679](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/679)): feat(android)!: show one notification for all running transfers, configured with the new `setConfig(...)` method, instead of one per transfer (see `BREAKING.md`)

### Patch Changes

- [`ff6e374b7e8aada397fa113e3d82afd6f9b9806f`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/ff6e374b7e8aada397fa113e3d82afd6f9b9806f) ([#679](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/679)): fix(android): stop the foreground service when the daily `dataSync` time limit is reached on Android 15+ instead of crashing, and interrupt the running transfers

## 0.1.2

### Patch Changes

- [`199280c219b257841100e6d323d828c684ce35ef`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/199280c219b257841100e6d323d828c684ce35ef) ([#613](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/613)): fix(android): run a transfer that starts while the app is in the background without the foreground service instead of failing it

- [`42e8df2f26bfb79e16e222a81a30ade24f29028d`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/42e8df2f26bfb79e16e222a81a30ade24f29028d) ([#612](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/612)): fix(android): send an empty body for `POST` downloads instead of failing with `NETWORK_ERROR`

- [`199280c219b257841100e6d323d828c684ce35ef`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/199280c219b257841100e6d323d828c684ce35ef) ([#613](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/613)): fix(android): prevent `resumeTransferById(...)` from starting a second worker for a transfer whose resume is still queued

- [`199280c219b257841100e6d323d828c684ce35ef`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/199280c219b257841100e6d323d828c684ce35ef) ([#613](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/613)): fix(ios): mark a transfer whose task was canceled by the OS as `failed` instead of leaving it `running`

## 0.1.1

### Patch Changes

- [`d31e7c2b33eeabfaf0635b84b39d069c549bf50c`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/d31e7c2b33eeabfaf0635b84b39d069c549bf50c) ([#555](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/555)): fix(ios): remove the SPM test target that made the published package unresolvable by SwiftPM

## 0.1.0

### Minor Changes

- [`d730357dccdf6363e58ec478e4ed98bcdbc2565a`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/d730357dccdf6363e58ec478e4ed98bcdbc2565a) ([#491](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/491)): Initial release 🎉
