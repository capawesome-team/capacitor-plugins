# Changelog

## 9.0.0

### Major Changes

- [`414b492d83653d3fd614f9f66735f610b866edf5`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/414b492d83653d3fd614f9f66735f610b866edf5) ([#738](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/738)): feat!: update to Capacitor 9 (see `BREAKING.md`)

- [`343f40809430287662be4dbfa6c0a5fce0214e0d`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/343f40809430287662be4dbfa6c0a5fce0214e0d) ([#761](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/761)): feat(android)!: update the default of the `androidMediaVersion` variable to `1.8.0` (see `BREAKING.md`)

- [`13be6e91a27145d495ac1ac3284570e279bdc246`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/13be6e91a27145d495ac1ac3284570e279bdc246) ([#780](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/780)): fix!: use the right error code for unavailable and unimplemented methods (see `BREAKING.md`)

- [`ea281259bd43a670060cf871510dec394526f834`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/ea281259bd43a670060cf871510dec394526f834) ([#774](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/774)): fix!: use the right error code for unavailable and unimplemented methods (see `BREAKING.md`)

### Patch Changes

- [`109a2d2948eddf567d01472bf8cb84e83c16eff7`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/109a2d2948eddf567d01472bf8cb84e83c16eff7) ([#730](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/730)): chore: update the `LICENSE` file

## 8.4.3

### Patch Changes

- [`1b6943a6d11668b62125b98c533840ac417d9c41`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/1b6943a6d11668b62125b98c533840ac417d9c41) ([#625](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/625)): docs: document that the `artwork` metadata is also supported on Android

- [`5c10ccd5aa175edaeb071f745f58586cdfaa2f01`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/5c10ccd5aa175edaeb071f745f58586cdfaa2f01) ([#617](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/617)): fix(android): load the artwork of `setMetadata(...)` on a background thread with a timeout

- [`b3d2b7da7ed0d57fa98b2436986dc8dc76fa2751`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/b3d2b7da7ed0d57fa98b2436986dc8dc76fa2751) ([#616](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/616)): fix(android): stop the media playback service and remove its notification when the plugin is destroyed

## 8.4.2

### Patch Changes

- [`d31e7c2b33eeabfaf0635b84b39d069c549bf50c`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/d31e7c2b33eeabfaf0635b84b39d069c549bf50c) ([#555](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/555)): fix(ios): remove the SPM test target that made the published package unresolvable by SwiftPM

## 8.4.1

### Patch Changes

- [`7b95f6535c3af617e6f3628d3c3e871fb32458b8`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/7b95f6535c3af617e6f3628d3c3e871fb32458b8) ([#529](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/529)): docs: clarify that this plugin is designed for playback that runs inside the web view and recommend the built-in media session integration of the Audio Player plugin for native audio playback

## 8.4.0

### Minor Changes

- [`aad79bcb73641013bee17ec8ca2e995b3d6a04fd`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/aad79bcb73641013bee17ec8ca2e995b3d6a04fd): feat(android): support custom notification action icons via the new `playIcon`, `pauseIcon`, `previousTrackIcon`, `nextTrackIcon`, `seekBackwardIcon`, `seekForwardIcon` and `stopIcon` configuration options

## 8.3.1

### Patch Changes

- [`074bff47ca544735db1148a8fc16665964adc323`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/074bff47ca544735db1148a8fc16665964adc323) ([#445](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/445)): fix(android): prevent `ForegroundServiceDidNotStartInTimeException` crash when triggered from native media controls

## 8.3.0

### Minor Changes

- [`cfd83abaf5639f53d009addc40664361e14da0e5`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/cfd83abaf5639f53d009addc40664361e14da0e5) ([#456](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/456)): feat: support custom seek offset on Android and iOS

## 8.2.2

### Patch Changes

- [`ae6d88433783c1fdabce08a841078bd4420ea906`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/ae6d88433783c1fdabce08a841078bd4420ea906) ([#434](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/434)): chore: declare package license

- [`cc425a124a9ae2967f9e7a564f1fbfd450dd6464`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/cc425a124a9ae2967f9e7a564f1fbfd450dd6464) ([#455](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/455)): chore: replace LICENSE with the new End User License Agreement (EULA). See https://capawesome.io/legal/eula/ for the current version.

## 8.2.1

### Patch Changes

- [`ae03cf50eb66ad15f91d922443cfb4e9c071ed8f`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/ae03cf50eb66ad15f91d922443cfb4e9c071ed8f) ([#406](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/406)): fix(android): AGP 9.0 no longer supports `proguard-android.txt`

## 8.2.0

### Minor Changes

- [`6677d4f79acd822c45ddbb86b787bfab1de43cb9`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/6677d4f79acd822c45ddbb86b787bfab1de43cb9) ([#372](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/372)): feat: add support for album artwork in notifications

## 8.1.0

### Minor Changes

- [`c076da73e29a1f3f7ce97f501b5ff1e2ae02a6cd`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/c076da73e29a1f3f7ce97f501b5ff1e2ae02a6cd) ([#365](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/365)): feat(android): add `smallIcon` configuration option

## 8.0.0

### Major Changes

- [`9b4b5a5f34bc17e87543f3ee24ec38c1a6df344d`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/9b4b5a5f34bc17e87543f3ee24ec38c1a6df344d) ([#353](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/353)): feat!: update to Capacitor 8 (see `BREAKING.md`)

- [`968064d3ca529d7094aecd28ed56ccfcd1e7ee85`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/968064d3ca529d7094aecd28ed56ccfcd1e7ee85): fix!: throw correct error code (see `BREAKING.md`)

## 0.1.2

### Patch Changes

- [`8d764977cbe12ee9552570881d10f793837c7b5b`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/8d764977cbe12ee9552570881d10f793837c7b5b) ([#335](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/335)): fix(android): stop media session if app gets destroyed

## 0.1.1

### Patch Changes

- [`91eb87236a17cb0d365fa6fbbae2c24daa8d3902`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/91eb87236a17cb0d365fa6fbbae2c24daa8d3902) ([#325](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/325)): fix(ios): do not change audio category at startup

## 0.1.0

### Minor Changes

- [`00ac7f4cdd6aac0aaa12596e3cdf9451a5a09679`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/00ac7f4cdd6aac0aaa12596e3cdf9451a5a09679) ([#308](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/308)): Initial release 🎉
