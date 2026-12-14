# Changelog

## 9.0.0

### Major Changes

- [`414b492d83653d3fd614f9f66735f610b866edf5`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/414b492d83653d3fd614f9f66735f610b866edf5) ([#738](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/738)): feat!: update to Capacitor 9 (see `BREAKING.md`)

### Patch Changes

- [`109a2d2948eddf567d01472bf8cb84e83c16eff7`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/109a2d2948eddf567d01472bf8cb84e83c16eff7) ([#730](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/730)): refactor(android): ship the ProGuard rules with the plugin

- [`109a2d2948eddf567d01472bf8cb84e83c16eff7`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/109a2d2948eddf567d01472bf8cb84e83c16eff7) ([#730](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/730)): chore: update the `LICENSE` file

## 8.0.5

### Patch Changes

- [`b6c9145337c31ad4b1b3cee123fc36d4975f08aa`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/b6c9145337c31ad4b1b3cee123fc36d4975f08aa) ([#643](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/643)): fix(android): reject `printFile(...)` and `printPdf(...)` with `File does not exist.` before opening the print dialog when the file is missing

- [`3d7a76468fe447e82d871f4e63dfe526d365477c`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/3d7a76468fe447e82d871f4e63dfe526d365477c) ([#600](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/600)): fix(android): `printBase64(...)`, `printFile(...)` and `printPdf(...)` resolved even if the document could not be written

## 8.0.4

### Patch Changes

- [`d31e7c2b33eeabfaf0635b84b39d069c549bf50c`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/d31e7c2b33eeabfaf0635b84b39d069c549bf50c) ([#555](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/555)): fix(ios): remove the SPM test target that made the published package unresolvable by SwiftPM

## 8.0.3

### Patch Changes

- [`aad38a314f4082c2eefe7d2b38fa4f30596fe367`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/aad38a314f4082c2eefe7d2b38fa4f30596fe367) ([#538](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/538)): fix(ios): `printHtml(...)` never resolved in apps using the scene-based lifecycle

## 8.0.2

### Patch Changes

- [`ae6d88433783c1fdabce08a841078bd4420ea906`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/ae6d88433783c1fdabce08a841078bd4420ea906) ([#434](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/434)): chore: declare package license

- [`cc425a124a9ae2967f9e7a564f1fbfd450dd6464`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/cc425a124a9ae2967f9e7a564f1fbfd450dd6464) ([#455](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/455)): chore: replace LICENSE with the new End User License Agreement (EULA). See https://capawesome.io/legal/eula/ for the current version.

## 8.0.1

### Patch Changes

- [`ae03cf50eb66ad15f91d922443cfb4e9c071ed8f`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/ae03cf50eb66ad15f91d922443cfb4e9c071ed8f) ([#406](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/406)): fix(android): AGP 9.0 no longer supports `proguard-android.txt`

## 8.0.0

### Major Changes

- [`9b4b5a5f34bc17e87543f3ee24ec38c1a6df344d`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/9b4b5a5f34bc17e87543f3ee24ec38c1a6df344d) ([#353](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/353)): feat!: update to Capacitor 8 (see `BREAKING.md`)

- [`c0659be66863400d370b54d99c64e1ae4de484e6`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/c0659be66863400d370b54d99c64e1ae4de484e6) ([#355](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/355)): feat!: update dependencies to the latest versions (see `README.md`)

## 7.1.0

### Minor Changes

- [`041fbf75318ad420a95d77447a26d95261449206`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/041fbf75318ad420a95d77447a26d95261449206) ([#118](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/118)): feat: implement `printBase64(...)` method

- [`9f2cc60e9278de92e512e1985c64f0339cc9bbb2`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/9f2cc60e9278de92e512e1985c64f0339cc9bbb2) ([#120](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/120)): feat: implement `printFile(...)` method

## 7.0.1

### Patch Changes

- [`9c89d10bccaf946a1a19e859e642c6c1d2eb09bf`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/9c89d10bccaf946a1a19e859e642c6c1d2eb09bf) ([#56](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/56)): fix: set correct target paths for SPM support

## 7.0.0

### Major Changes

- [`41f632a3dd08dd520724b0266971b63928f034f0`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/41f632a3dd08dd520724b0266971b63928f034f0) ([#53](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/53)): feat: update to Capacitor 7

### Minor Changes

- [`071c0357b8e944aa6487b963eea7ab325db88b95`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/071c0357b8e944aa6487b963eea7ab325db88b95) ([#49](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/49)): feat: add SPM support

## 6.2.0

### Minor Changes

- [`3902a47`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/3902a47ff2a12708b7ce96f2ceb4bd535443eb9c) ([#42](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/42)): feat(web): add support for the `printWebView` method

## 6.1.0

### Minor Changes

- [`196eb92`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/196eb92e6a34cddc7b4d83f42a00f01d37c3a473): docs: update `LICENSE`

## [6.0.2](https://github.com/capawesome-team/sponsorware/compare/v6.0.1...v6.0.2) (2024-08-22)

### Bug Fixes

- **android:** app crashes on paper format change ([#4](https://github.com/capawesome-team/sponsorware/issues/4)) ([d96d86e](https://github.com/capawesome-team/sponsorware/commit/d96d86e7e12d4806308eacdba266c2961cbbf284))

## [6.0.1](https://github.com/capawesome-team/sponsorware/compare/v6.0.0...v6.0.1) (2024-06-15)

### Bug Fixes

- **ios:** stylesheets in html lead to blank page ([#3](https://github.com/capawesome-team/sponsorware/issues/3)) ([4a0ec5a](https://github.com/capawesome-team/sponsorware/commit/4a0ec5a2146508e0f269e6a06309208be2506e16))

## [6.0.0](https://github.com/capawesome-team/sponsorware/compare/v5.1.0...v6.0.0) (2024-04-16)

### ⚠ BREAKING CHANGES

- This plugin now only supports Capacitor 6.

### Features

- update to Capacitor 6 ([#2](https://github.com/capawesome-team/sponsorware/issues/2)) ([6c54778](https://github.com/capawesome-team/sponsorware/commit/6c54778ce031ba363a9b2e8b8dc4acc8c44ceaec))

## [5.1.0](https://github.com/capawesome-team/capacitor-plugins/compare/v5.0.0...v5.1.0) (2024-01-23)

### Features

- add `printPdf(...)` method ([#1](https://github.com/capawesome-team/capacitor-plugins/issues/1)) ([597c0e2](https://github.com/capawesome-team/capacitor-plugins/commit/597c0e23cfd9e9800535c0373adc70389884aa36))

## 5.0.0 (2024-01-23)

Initial release 🎉
