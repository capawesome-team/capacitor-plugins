# Changelog

## 9.0.0

### Major Changes

- [`d40e664647a4ae6acbe48af8cb83c5fbd2001082`](https://github.com/capawesome-team/capacitor-plugins/commit/d40e664647a4ae6acbe48af8cb83c5fbd2001082) ([#1283](https://github.com/capawesome-team/capacitor-plugins/pull/1283)): refactor(android)!: no longer read the Gradle version variables of the native SDKs (see `BREAKING.md`)

- [`7cc3f7e9485d666e7f50a586be20f4643af98789`](https://github.com/capawesome-team/capacitor-plugins/commit/7cc3f7e9485d666e7f50a586be20f4643af98789) ([#1318](https://github.com/capawesome-team/capacitor-plugins/pull/1318)): fix(web)!: reject with `UNAVAILABLE` if the browser has no Badging API (see `BREAKING.md`)

- [`11a308bc790a031376a20648f9872108c6a86ae3`](https://github.com/capawesome-team/capacitor-plugins/commit/11a308bc790a031376a20648f9872108c6a86ae3) ([#1268](https://github.com/capawesome-team/capacitor-plugins/pull/1268)): feat!: update to Capacitor 9 (see `BREAKING.md`)

### Minor Changes

- [`da699fc750c49aed0ec561bdf49e6f9afe66d6eb`](https://github.com/capawesome-team/capacitor-plugins/commit/da699fc750c49aed0ec561bdf49e6f9afe66d6eb) ([#1320](https://github.com/capawesome-team/capacitor-plugins/pull/1320)): feat: add `isAvailable()` and deprecate `isSupported()`

### Patch Changes

- [`5435099ab07a7e64fa86b1a396dd4786d0b61e26`](https://github.com/capawesome-team/capacitor-plugins/commit/5435099ab07a7e64fa86b1a396dd4786d0b61e26) ([#1136](https://github.com/capawesome-team/capacitor-plugins/pull/1136)): fix(ios): only request permission when the badge count is greater than `0`

- [`7cc3f7e9485d666e7f50a586be20f4643af98789`](https://github.com/capawesome-team/capacitor-plugins/commit/7cc3f7e9485d666e7f50a586be20f4643af98789) ([#1318](https://github.com/capawesome-team/capacitor-plugins/pull/1318)): fix(android): declare the package visibility queries that the plugin needs on Android 11 and newer

- [`9d2bab859b9476423d3cb5eef1e15b022459917e`](https://github.com/capawesome-team/capacitor-plugins/commit/9d2bab859b9476423d3cb5eef1e15b022459917e) ([#1332](https://github.com/capawesome-team/capacitor-plugins/pull/1332)): fix(ios): add a privacy manifest

- [`b702efaed4ea4fa42c2e66297fdfefb14cd7307f`](https://github.com/capawesome-team/capacitor-plugins/commit/b702efaed4ea4fa42c2e66297fdfefb14cd7307f) ([#1346](https://github.com/capawesome-team/capacitor-plugins/pull/1346)): fix(android): keep the launcher badgers of ShortcutBadger in release builds with R8

## 8.0.4

### Patch Changes

- [`191ad4a8a199e206a87c630ae92f146b61b85269`](https://github.com/capawesome-team/capacitor-plugins/commit/191ad4a8a199e206a87c630ae92f146b61b85269) ([#1119](https://github.com/capawesome-team/capacitor-plugins/pull/1119)): fix(ios): remove unreachable `catch` blocks that caused Xcode warnings

## 8.0.3

### Patch Changes

- [`f114a9e6390697418b0ffd11b8db1db2d307b2dd`](https://github.com/capawesome-team/capacitor-plugins/commit/f114a9e6390697418b0ffd11b8db1db2d307b2dd) ([#1023](https://github.com/capawesome-team/capacitor-plugins/pull/1023)): fix(ios): remove the SPM test target that made the published package unresolvable by SwiftPM

## 8.0.2

### Patch Changes

- [`fe76197ce195a3a5107ceee2d57ffef74e2a5bec`](https://github.com/capawesome-team/capacitor-plugins/commit/fe76197ce195a3a5107ceee2d57ffef74e2a5bec) ([#835](https://github.com/capawesome-team/capacitor-plugins/pull/835)): fix(ios): clear badge on cold launch when `autoClear` is enabled

## 8.0.1

### Patch Changes

- [`198ceeb1d81c734f198ab100dd9f3ea96fc4a511`](https://github.com/capawesome-team/capacitor-plugins/commit/198ceeb1d81c734f198ab100dd9f3ea96fc4a511) ([#776](https://github.com/capawesome-team/capacitor-plugins/pull/776)): fix(android): AGP 9.0 no longer supports `proguard-android.txt`

## 8.0.0

### Major Changes

- [`12a22f63df48338afc9ed1ef91f7db0ace660540`](https://github.com/capawesome-team/capacitor-plugins/commit/12a22f63df48338afc9ed1ef91f7db0ace660540) ([#705](https://github.com/capawesome-team/capacitor-plugins/pull/705)): feat!: update to Capacitor 8 (see `BREAKING.md`)

### Patch Changes

- [`aeb4ff6a90542288bbaa7e4ddcb6043698eb4f9d`](https://github.com/capawesome-team/capacitor-plugins/commit/aeb4ff6a90542288bbaa7e4ddcb6043698eb4f9d) ([#653](https://github.com/capawesome-team/capacitor-plugins/pull/653)): fix(ios): replace `applicationIconBadgeNumber` usage with `setBadgeCount`

## 7.0.1

### Patch Changes

- [`1dc1fe3626a199a0f5dec2685443d74589cf43e5`](https://github.com/capawesome-team/capacitor-plugins/commit/1dc1fe3626a199a0f5dec2685443d74589cf43e5) ([#407](https://github.com/capawesome-team/capacitor-plugins/pull/407)): fix: set correct target paths for SPM support

## 7.0.0

### Major Changes

- [`a8a9e276492df2176b327c6eedae5325ea0442ea`](https://github.com/capawesome-team/capacitor-plugins/commit/a8a9e276492df2176b327c6eedae5325ea0442ea) ([#402](https://github.com/capawesome-team/capacitor-plugins/pull/402)): feat: update to Capacitor 7

### Minor Changes

- [`fdbcd817f6ab89525149685045f6ea7b78606b45`](https://github.com/capawesome-team/capacitor-plugins/commit/fdbcd817f6ab89525149685045f6ea7b78606b45) ([#382](https://github.com/capawesome-team/capacitor-plugins/pull/382)): feat: add SPM support

## 6.0.0

### Major Changes

- [`7033a8a`](https://github.com/capawesome-team/capacitor-plugins/commit/7033a8a42984523902f125239c3623e1e872b489) ([#159](https://github.com/capawesome-team/capacitor-plugins/pull/159)): feat: update to Capacitor 6

## 5.0.0

### Major Changes

- [`3442479`](https://github.com/capawesome-team/capacitor-plugins/commit/3442479e9927c8a9641b0f27c04268d2bdb189a4) ([#20](https://github.com/capawesome-team/capacitor-plugins/pull/20)): feat!: update to Capacitor 5

### Patch Changes

- [`8bbaee3`](https://github.com/capawesome-team/capacitor-plugins/commit/8bbaee353a38afe598f3482cbccb9c949a05ab5b) ([#27](https://github.com/capawesome-team/capacitor-plugins/pull/27)): fix(badge): import `UserNotifications` to support MacOS

## [2.0.2](https://github.com/capawesome-team/capacitor-badge/compare/v2.0.1...v2.0.2) (2022-10-04)

### Bug Fixes

- **ios:** `getConfigValue` is deprecated ([#44](https://github.com/capawesome-team/capacitor-badge/issues/44)) ([f212ac0](https://github.com/capawesome-team/capacitor-badge/commit/f212ac022cbb11dd73b3a180101a00b16e5899c1))

## [2.0.1](https://github.com/capawesome-team/capacitor-badge/compare/v2.0.0...v2.0.1) (2022-09-28)

### Bug Fixes

- **ios:** notifications are deleted ([#39](https://github.com/capawesome-team/capacitor-badge/issues/39)) ([4aecd5c](https://github.com/capawesome-team/capacitor-badge/commit/4aecd5cc0e1b061014589306e368c701cf00fb2d))

## [2.0.0](https://github.com/capawesome-team/capacitor-badge/compare/v1.2.1...v2.0.0) (2022-08-04)

### ⚠ BREAKING CHANGES

- This plugin was renamed to `@capawesome/capacitor-badge`. Please install the new npm package and run `npx cap sync`.
- This plugin now only supports Capacitor 4.

### Features

- update to Capacitor 4 ([#34](https://github.com/capawesome-team/capacitor-badge/issues/34)) ([6a062fd](https://github.com/capawesome-team/capacitor-badge/commit/6a062fdb261580f36941f390ff770208224d53dc))

- rename to `@capawesome/capacitor-badge` ([#35](https://github.com/capawesome-team/capacitor-badge/issues/35)) ([6f83041](https://github.com/capawesome-team/capacitor-badge/commit/6f830415d2be28adca0e99078be08dcfa07d9b51))

## [1.2.1](https://github.com/robingenz/capacitor-badge/compare/v1.2.0...v1.2.1) (2022-01-26)

### Bug Fixes

- inline source code in esm map files ([224c0db](https://github.com/robingenz/capacitor-badge/commit/224c0db7bc303d69d2158f658d0b3856822efae2))

## [1.2.0](https://github.com/robingenz/capacitor-badge/compare/v1.1.0...v1.2.0) (2021-07-27)

### Features

- add `autoClear` configuration option ([#23](https://github.com/robingenz/capacitor-badge/issues/23)) ([81adfd8](https://github.com/robingenz/capacitor-badge/commit/81adfd81da9e81fc3e39e4ae883ebc13e55a3d40))
- add `persist` configuration option ([#22](https://github.com/robingenz/capacitor-badge/issues/22)) ([f87eb95](https://github.com/robingenz/capacitor-badge/commit/f87eb95548085bde04e1a3794655baf3fba65855))

## [1.1.0](https://github.com/robingenz/capacitor-badge/compare/v1.0.0...v1.1.0) (2021-07-27)

### Features

- add `increase` and `decrease` methods ([#20](https://github.com/robingenz/capacitor-badge/issues/20)) ([c6c377c](https://github.com/robingenz/capacitor-badge/commit/c6c377c9ea189d96e0b2304463dca3a635c999a0))
- add `isSupported` method ([#21](https://github.com/robingenz/capacitor-badge/issues/21)) ([490c1cd](https://github.com/robingenz/capacitor-badge/commit/490c1cd71c37d3c1902eddfd5de21521b2dc5d10))

## 1.0.0 (2021-03-23)

Initial release 🎉
