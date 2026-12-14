# Changelog

## 9.0.0

### Major Changes

- [`d40e664647a4ae6acbe48af8cb83c5fbd2001082`](https://github.com/capawesome-team/capacitor-plugins/commit/d40e664647a4ae6acbe48af8cb83c5fbd2001082) ([#1283](https://github.com/capawesome-team/capacitor-plugins/pull/1283)): refactor(android)!: no longer read the Gradle version variables of the native SDKs (see `BREAKING.md`)

- [`11a308bc790a031376a20648f9872108c6a86ae3`](https://github.com/capawesome-team/capacitor-plugins/commit/11a308bc790a031376a20648f9872108c6a86ae3) ([#1268](https://github.com/capawesome-team/capacitor-plugins/pull/1268)): feat!: update to Capacitor 9 (see `BREAKING.md`)

- [`9bc79782e69309d6aaa861d6ff542a180008172d`](https://github.com/capawesome-team/capacitor-plugins/commit/9bc79782e69309d6aaa861d6ff542a180008172d) ([#1314](https://github.com/capawesome-team/capacitor-plugins/pull/1314)): fix!: use the right error code for unavailable and unimplemented methods (see `BREAKING.md`)

### Patch Changes

- [`27b3f30c9f9cfec435882f4cee0c31d8d3c0cce0`](https://github.com/capawesome-team/capacitor-plugins/commit/27b3f30c9f9cfec435882f4cee0c31d8d3c0cce0) ([#1289](https://github.com/capawesome-team/capacitor-plugins/pull/1289)): feat(android): update `play-services-base` to `18.11.1`

## 8.1.1

### Patch Changes

- [`a4726c69959d7513d3ed60a1a769c275e1c2371c`](https://github.com/capawesome-team/capacitor-plugins/commit/a4726c69959d7513d3ed60a1a769c275e1c2371c) ([#1142](https://github.com/capawesome-team/capacitor-plugins/pull/1142)): fix(android): reject `completeFlexibleUpdate()` when the installation fails and keep emitting `onFlexibleUpdateStateChange` until a final install status

## 8.1.0

### Minor Changes

- [`57eaa294ca092baa9457f0be9333dec5cb1faa0f`](https://github.com/capawesome-team/capacitor-plugins/commit/57eaa294ca092baa9457f0be9333dec5cb1faa0f) ([#1111](https://github.com/capawesome-team/capacitor-plugins/pull/1111)): feat(android): add `androidStorePackageName` option to `openAppStore(...)`

## 8.0.5

### Patch Changes

- [`f114a9e6390697418b0ffd11b8db1db2d307b2dd`](https://github.com/capawesome-team/capacitor-plugins/commit/f114a9e6390697418b0ffd11b8db1db2d307b2dd) ([#1023](https://github.com/capawesome-team/capacitor-plugins/pull/1023)): fix(ios): remove the SPM test target that made the published package unresolvable by SwiftPM

## 8.0.4

### Patch Changes

- [`f01a68db2b220e1a1f31b3d9a114682bebcdaaec`](https://github.com/capawesome-team/capacitor-plugins/commit/f01a68db2b220e1a1f31b3d9a114682bebcdaaec) ([#987](https://github.com/capawesome-team/capacitor-plugins/pull/987)): fix(android): resolve the version code via `PackageInfoCompat` to avoid a deprecation warning

## 8.0.3

### Patch Changes

- [`198ceeb1d81c734f198ab100dd9f3ea96fc4a511`](https://github.com/capawesome-team/capacitor-plugins/commit/198ceeb1d81c734f198ab100dd9f3ea96fc4a511) ([#776](https://github.com/capawesome-team/capacitor-plugins/pull/776)): fix(android): AGP 9.0 no longer supports `proguard-android.txt`

## 8.0.2

### Patch Changes

- [`e3d77ea1b43514d08cbc9ba55a5398bb7cb26b89`](https://github.com/capawesome-team/capacitor-plugins/commit/e3d77ea1b43514d08cbc9ba55a5398bb7cb26b89) ([#745](https://github.com/capawesome-team/capacitor-plugins/pull/745)): chore: remove deprecated code

## 8.0.1

### Patch Changes

- [`a9d94f8a7aa8f07baf8d96565b19b359bd10088b`](https://github.com/capawesome-team/capacitor-plugins/commit/a9d94f8a7aa8f07baf8d96565b19b359bd10088b) ([#742](https://github.com/capawesome-team/capacitor-plugins/pull/742)): fix(android): replace deprecated method call

## 8.0.0

### Major Changes

- [`a368efb4160bd515668d96bc6426b3a3b8b5a14e`](https://github.com/capawesome-team/capacitor-plugins/commit/a368efb4160bd515668d96bc6426b3a3b8b5a14e) ([#709](https://github.com/capawesome-team/capacitor-plugins/pull/709)): feat!: update dependencies to the latest versions (see `BREAKING.md`)

- [`12a22f63df48338afc9ed1ef91f7db0ace660540`](https://github.com/capawesome-team/capacitor-plugins/commit/12a22f63df48338afc9ed1ef91f7db0ace660540) ([#705](https://github.com/capawesome-team/capacitor-plugins/pull/705)): feat!: update to Capacitor 8 (see `BREAKING.md`)

## 7.2.0

### Minor Changes

- [`9b3afe18db73c55c6caf15130122c851aa30b773`](https://github.com/capawesome-team/capacitor-plugins/commit/9b3afe18db73c55c6caf15130122c851aa30b773): feat(android): add `androidPackageName` option

## 7.1.0

### Minor Changes

- [`98c4a921c0ef3d445e7cc0fd70877c85e5454262`](https://github.com/capawesome-team/capacitor-plugins/commit/98c4a921c0ef3d445e7cc0fd70877c85e5454262) ([#648](https://github.com/capawesome-team/capacitor-plugins/pull/648)): feat(android): support `appId` option

## 7.0.1

### Patch Changes

- [`1dc1fe3626a199a0f5dec2685443d74589cf43e5`](https://github.com/capawesome-team/capacitor-plugins/commit/1dc1fe3626a199a0f5dec2685443d74589cf43e5) ([#407](https://github.com/capawesome-team/capacitor-plugins/pull/407)): fix: set correct target paths for SPM support

## 7.0.0

### Major Changes

- [`a8a9e276492df2176b327c6eedae5325ea0442ea`](https://github.com/capawesome-team/capacitor-plugins/commit/a8a9e276492df2176b327c6eedae5325ea0442ea) ([#402](https://github.com/capawesome-team/capacitor-plugins/pull/402)): feat: update to Capacitor 7

- [`80487793c0f452339289ac11f310e26d63e3abc6`](https://github.com/capawesome-team/capacitor-plugins/commit/80487793c0f452339289ac11f310e26d63e3abc6) ([#390](https://github.com/capawesome-team/capacitor-plugins/pull/390)): refactor: remove deprecated code (see `BREAKING.md`)

### Minor Changes

- [`fdbcd817f6ab89525149685045f6ea7b78606b45`](https://github.com/capawesome-team/capacitor-plugins/commit/fdbcd817f6ab89525149685045f6ea7b78606b45) ([#382](https://github.com/capawesome-team/capacitor-plugins/pull/382)): feat: add SPM support

## 6.1.0

### Minor Changes

- [`ad2c68f`](https://github.com/capawesome-team/capacitor-plugins/commit/ad2c68fc84e85275639b8ee7e6b6509980178294) ([#339](https://github.com/capawesome-team/capacitor-plugins/pull/339)): feat(ios): add `appId` property to `OpenAppStoreOptions`

## 6.0.0

### Major Changes

- [`7033a8a`](https://github.com/capawesome-team/capacitor-plugins/commit/7033a8a42984523902f125239c3623e1e872b489) ([#159](https://github.com/capawesome-team/capacitor-plugins/pull/159)): feat: update to Capacitor 6

* [`a8e0940`](https://github.com/capawesome-team/capacitor-plugins/commit/a8e0940e1240907162ca55843d8de151f412919f) ([#150](https://github.com/capawesome-team/capacitor-plugins/pull/150)): refactor: remove `currentVersion` and `availableVersion` properties

## 5.1.0

### Minor Changes

- [`be586c0`](https://github.com/capawesome-team/capacitor-plugins/commit/be586c09b3c5189bb4f578b28f539929607255f7) ([#137](https://github.com/capawesome-team/capacitor-plugins/pull/137)): feat: add `currentVersionName`, `availableVersionName`, ...

### Patch Changes

- [`d091ddf`](https://github.com/capawesome-team/capacitor-plugins/commit/d091ddfd16a07b77d72b853d1163f80472dad8e7) ([#135](https://github.com/capawesome-team/capacitor-plugins/pull/135)): fix(android): replace deprecated method

## 5.0.1

### Patch Changes

- [`0f2a592`](https://github.com/capawesome-team/capacitor-plugins/commit/0f2a5929697a3018a79b5727b5b016312d3a0059) ([#47](https://github.com/capawesome-team/capacitor-plugins/pull/47)): fix(android): replace `com.google.android.play:core` as dependency

## 5.0.0

### Major Changes

- [`be60559`](https://github.com/capawesome-team/capacitor-plugins/commit/be6055988799282a56ef696d09d34e3eaa9c6e2d) ([#22](https://github.com/capawesome-team/capacitor-plugins/pull/22)): refactor(android)!: rename project variable `androidPlayCore` to `androidPlayCoreVersion`

* [`3442479`](https://github.com/capawesome-team/capacitor-plugins/commit/3442479e9927c8a9641b0f27c04268d2bdb189a4) ([#20](https://github.com/capawesome-team/capacitor-plugins/pull/20)): feat!: update to Capacitor 5

## [2.1.1](https://github.com/capawesome-team/capacitor-app-update/compare/v2.1.0...v2.1.1) (2023-03-30)

### Bug Fixes

- **android:** catch native errors ([beb8070](https://github.com/capawesome-team/capacitor-app-update/commit/beb8070581a67df2a360a8a694c0ecf8b1d97b36))
- **android:** check if Google Play Services are available ([#64](https://github.com/capawesome-team/capacitor-app-update/issues/64)) ([e336da9](https://github.com/capawesome-team/capacitor-app-update/commit/e336da9b2256fcbba96391ea765974d8c7da51cb))
- **android:** replace deprecated `NativePlugin` ([5330f2c](https://github.com/capawesome-team/capacitor-app-update/commit/5330f2c7c5deb8a7c9878267a22e6ea7f5d7c1bb))

## [2.1.0](https://github.com/capawesome-team/capacitor-app-update/compare/v2.0.1...v2.1.0) (2023-01-21)

### Features

- add `removeAllListeners` method ([#62](https://github.com/capawesome-team/capacitor-app-update/issues/62)) ([bd4e948](https://github.com/capawesome-team/capacitor-app-update/commit/bd4e948533717b7ff373a1409edaf297c0daefde))

## [2.0.1](https://github.com/capawesome-team/capacitor-app-update/compare/v2.0.0...v2.0.1) (2022-11-03)

### Bug Fixes

- **ios:** prevent caching of lookup requests ([#56](https://github.com/capawesome-team/capacitor-app-update/issues/56)) ([4033edd](https://github.com/capawesome-team/capacitor-app-update/commit/4033eddfe709c627f99ba5efcfbcc75441299921))

## [2.0.0](https://github.com/capawesome-team/capacitor-app-update/compare/v1.3.1...v2.0.0) (2022-08-04)

### ⚠ BREAKING CHANGES

- rename to `@capawesome/capacitor-app-update` (#49)
- This plugin now only supports Capacitor 4.

### Features

- update to Capacitor 4 ([#48](https://github.com/capawesome-team/capacitor-app-update/issues/48)) ([ab47fa5](https://github.com/capawesome-team/capacitor-app-update/commit/ab47fa50ffc8972296b6f392666db47a172dc31a))

- rename to `@capawesome/capacitor-app-update` ([#49](https://github.com/capawesome-team/capacitor-app-update/issues/49)) ([66c16ba](https://github.com/capawesome-team/capacitor-app-update/commit/66c16bada83bf1f7f5de62bebc3679a8241f2a94))

## [1.3.1](https://github.com/robingenz/capacitor-app-update/compare/v1.3.0...v1.3.1) (2022-01-26)

### Bug Fixes

- **android:** `NullPointerException` ([#36](https://github.com/robingenz/capacitor-app-update/issues/36)) ([dfa918e](https://github.com/robingenz/capacitor-app-update/commit/dfa918e1e2826f970907138f804fefc077ec417c))
- inline source code in esm map files ([895fe1c](https://github.com/robingenz/capacitor-app-update/commit/895fe1cdb215f183d82f23d9b1376ed4cf9fc86f))

## [1.3.0](https://github.com/robingenz/capacitor-app-update/compare/v1.2.0...v1.3.0) (2021-12-15)

### Features

- **ios:** expose `minimumOsVersion` ([#31](https://github.com/robingenz/capacitor-app-update/issues/31)) ([1b8fe82](https://github.com/robingenz/capacitor-app-update/commit/1b8fe82036978dd59870e9914fd45634426cf239))

## [1.2.0](https://github.com/robingenz/capacitor-app-update/compare/v1.1.0...v1.2.0) (2021-12-09)

### Features

- **android:** expose `clientVersionStalenessDays` ([#29](https://github.com/robingenz/capacitor-app-update/issues/29)) ([0ae0dd6](https://github.com/robingenz/capacitor-app-update/commit/0ae0dd617241d5c563957c6f7992e4f9a57a933c))
- **android:** expose `installStatus` ([#30](https://github.com/robingenz/capacitor-app-update/issues/30)) ([20701e8](https://github.com/robingenz/capacitor-app-update/commit/20701e81e6a4c1749aee2ade8ad7cda11ae18878))

## [1.1.0](https://github.com/robingenz/capacitor-app-update/compare/v1.0.0...v1.1.0) (2021-10-30)

### Features

- **ios:** add `country` property ([#26](https://github.com/robingenz/capacitor-app-update/issues/26)) ([101c7dc](https://github.com/robingenz/capacitor-app-update/commit/101c7dcbdc7a171a39df3aad9ec9b270b2ef954f))

## [1.0.0](https://github.com/robingenz/capacitor-app-update/compare/v1.0.0-alpha.3...v1.0.0) (2021-08-23)

### Bug Fixes

- **android:** unregister listener on update complete ([#21](https://github.com/robingenz/capacitor-app-update/issues/21)) ([659103a](https://github.com/robingenz/capacitor-app-update/commit/659103af743b338a0c1f82a04431952152620d95))

## [1.0.0-alpha.3](https://github.com/robingenz/capacitor-app-update/compare/v1.0.0-alpha.2...v1.0.0-alpha.3) (2021-07-23)

### ⚠ BREAKING CHANGES

- Update to Capacitor 3

### Features

- add Capacitor 3 support ([#13](https://github.com/robingenz/capacitor-app-update/issues/13)) ([b9f0ae5](https://github.com/robingenz/capacitor-app-update/commit/b9f0ae5281ff87f880e903da806d64a02658a4c5))

## [1.0.0-alpha.2](https://github.com/robingenz/capacitor-app-update/compare/v1.0.0-alpha.1...v1.0.0-alpha.2) (2021-05-07)

### Bug Fixes

- **android:** various typos ([18be5a5](https://github.com/robingenz/capacitor-app-update/commit/18be5a5bebb21060994c0c1e9eb3fad28720c680))

## [1.0.0-alpha.1](https://github.com/robingenz/capacitor-app-update/compare/v1.0.0-alpha.0...v1.0.0-alpha.1) (2021-04-06)

### Bug Fixes

- **android:** set correct request codes ([#16](https://github.com/robingenz/capacitor-app-update/issues/16)) ([7fec630](https://github.com/robingenz/capacitor-app-update/commit/7fec63040cc26580249ab938c57819afe41d85f2))
- update peer dependency version ([#11](https://github.com/robingenz/capacitor-app-update/issues/11)) ([2ad63e3](https://github.com/robingenz/capacitor-app-update/commit/2ad63e3f884508e02e2f2b5d6577567abcaaa05b))

## 1.0.0-alpha.0 (2021-02-21)

Initial release 🎉
