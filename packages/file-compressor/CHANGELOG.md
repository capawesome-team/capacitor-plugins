# Changelog

## 9.0.0

### Major Changes

- [`414b492d83653d3fd614f9f66735f610b866edf5`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/414b492d83653d3fd614f9f66735f610b866edf5) ([#738](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/738)): feat!: update to Capacitor 9 (see `BREAKING.md`)

### Patch Changes

- [`109a2d2948eddf567d01472bf8cb84e83c16eff7`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/109a2d2948eddf567d01472bf8cb84e83c16eff7) ([#730](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/730)): refactor(android): ship the ProGuard rules with the plugin

- [`109a2d2948eddf567d01472bf8cb84e83c16eff7`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/109a2d2948eddf567d01472bf8cb84e83c16eff7) ([#730](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/730)): chore: update the `LICENSE` file

## 8.0.4

### Patch Changes

- [`826b4aedab906c9f85394f0671dcffcd450b763e`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/826b4aedab906c9f85394f0671dcffcd450b763e) ([#596](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/596)): fix(android): reduce the memory needed to compress large images

- [`5f18e58bed1b56d337acb96ab73c79cca1a40e42`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/5f18e58bed1b56d337acb96ab73c79cca1a40e42) ([#624](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/624)): fix(android): reject `compressImage(...)` with `File does not exist.` for a content URI whose file is missing

- [`5f18e58bed1b56d337acb96ab73c79cca1a40e42`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/5f18e58bed1b56d337acb96ab73c79cca1a40e42) ([#624](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/624)): fix(android): reject `compressImage(...)` with `File does not exist.` when a file path does not exist

- [`5f18e58bed1b56d337acb96ab73c79cca1a40e42`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/5f18e58bed1b56d337acb96ab73c79cca1a40e42) ([#624](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/624)): fix(android): reject with `The file could not be read.` when the image stream cannot be opened

- [`5f18e58bed1b56d337acb96ab73c79cca1a40e42`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/5f18e58bed1b56d337acb96ab73c79cca1a40e42) ([#624](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/624)): fix(android): reject `compressImage(...)` with `The image could not be encoded.` when the bitmap cannot be compressed

- [`eec7032990abb27916582c4a1eda71f15dd6f11e`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/eec7032990abb27916582c4a1eda71f15dd6f11e) ([#627](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/627)): fix(ios): reject `compressImage(...)` when the image cannot be decoded or written instead of resolving with a missing file

## 8.0.3

### Patch Changes

- [`d31e7c2b33eeabfaf0635b84b39d069c549bf50c`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/d31e7c2b33eeabfaf0635b84b39d069c549bf50c) ([#555](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/555)): fix(ios): remove the SPM test target that made the published package unresolvable by SwiftPM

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

- [`a5af42a248c73dba33ce0c6593080049f6cf52ff`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/a5af42a248c73dba33ce0c6593080049f6cf52ff) ([#326](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/326)): refactor(android)!: return URI instead of absolute path on Android

## 7.1.0

### Minor Changes

- [`af423bacb185d0a15b8fa7de8070a45c8be4fae7`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/af423bacb185d0a15b8fa7de8070a45c8be4fae7) ([#192](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/192)): feat: add `width` and `height` to `CompressImageOptions`

## 7.0.1

### Patch Changes

- [`9c89d10bccaf946a1a19e859e642c6c1d2eb09bf`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/9c89d10bccaf946a1a19e859e642c6c1d2eb09bf) ([#56](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/56)): fix: set correct target paths for SPM support

## 7.0.0

### Major Changes

- [`41f632a3dd08dd520724b0266971b63928f034f0`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/41f632a3dd08dd520724b0266971b63928f034f0) ([#53](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/53)): feat: update to Capacitor 7

### Minor Changes

- [`071c0357b8e944aa6487b963eea7ab325db88b95`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/071c0357b8e944aa6487b963eea7ab325db88b95) ([#49](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/49)): feat: add SPM support

## 6.1.0

### Minor Changes

- [`196eb92`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/196eb92e6a34cddc7b4d83f42a00f01d37c3a473): docs: update `LICENSE`

## [6.0.0](https://github.com/capawesome-team/sponsorware/compare/v5.0.2...v6.0.0) (2024-04-16)

### ⚠ BREAKING CHANGES

- This plugin now only supports Capacitor 6.

### Features

- update to Capacitor 6 ([#2](https://github.com/capawesome-team/sponsorware/issues/2)) ([185f3f4](https://github.com/capawesome-team/sponsorware/commit/185f3f495319b6e8b714d76b17b9e50170c75146))

## [5.0.2](https://github.com/capawesome-team/sponsorware/compare/v5.0.1...v5.0.2) (2024-01-14)

## [5.0.1](https://github.com/capawesome-team/sponsorware/compare/v5.0.0...v5.0.1) (2024-01-12)

### Bug Fixes

- **ios:** `compressImage(...)` now returns the absolute path ([57b0fb8](https://github.com/capawesome-team/sponsorware/commit/57b0fb8c0a56f6ed45be1ab06d7e1cf737fd3378))

## 5.0.0 (2023-11-06)

Initial release 🎉
