# Changelog

## 9.0.0

### Major Changes

- [`11a308bc790a031376a20648f9872108c6a86ae3`](https://github.com/capawesome-team/capacitor-plugins/commit/11a308bc790a031376a20648f9872108c6a86ae3) ([#1268](https://github.com/capawesome-team/capacitor-plugins/pull/1268)): feat!: update to Capacitor 9 (see `BREAKING.md`)

- [`9bc79782e69309d6aaa861d6ff542a180008172d`](https://github.com/capawesome-team/capacitor-plugins/commit/9bc79782e69309d6aaa861d6ff542a180008172d) ([#1314](https://github.com/capawesome-team/capacitor-plugins/pull/1314)): fix!: use the right error code for unavailable and unimplemented methods (see `BREAKING.md`)

### Patch Changes

- [`9d2bab859b9476423d3cb5eef1e15b022459917e`](https://github.com/capawesome-team/capacitor-plugins/commit/9d2bab859b9476423d3cb5eef1e15b022459917e) ([#1332](https://github.com/capawesome-team/capacitor-plugins/pull/1332)): fix(ios): add a privacy manifest

## 8.0.2

### Patch Changes

- [`f114a9e6390697418b0ffd11b8db1db2d307b2dd`](https://github.com/capawesome-team/capacitor-plugins/commit/f114a9e6390697418b0ffd11b8db1db2d307b2dd) ([#1023](https://github.com/capawesome-team/capacitor-plugins/pull/1023)): fix(ios): remove the SPM test target that made the published package unresolvable by SwiftPM

## 8.0.1

### Patch Changes

- [`198ceeb1d81c734f198ab100dd9f3ea96fc4a511`](https://github.com/capawesome-team/capacitor-plugins/commit/198ceeb1d81c734f198ab100dd9f3ea96fc4a511) ([#776](https://github.com/capawesome-team/capacitor-plugins/pull/776)): fix(android): AGP 9.0 no longer supports `proguard-android.txt`

## 8.0.0

### Major Changes

- [`12a22f63df48338afc9ed1ef91f7db0ace660540`](https://github.com/capawesome-team/capacitor-plugins/commit/12a22f63df48338afc9ed1ef91f7db0ace660540) ([#705](https://github.com/capawesome-team/capacitor-plugins/pull/705)): feat!: update to Capacitor 8 (see `BREAKING.md`)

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

## [0.2.0](https://github.com/capawesome-team/capacitor-managed-configurations/compare/v0.1.4...v0.2.0) (2022-08-04)

### ⚠ BREAKING CHANGES

- This plugin was renamed to `@capawesome/capacitor-managed-configurations`. Please install the new npm package and run `npx cap sync`.
- This plugin now only supports Capacitor 4.

### Features

- update to Capacitor 4 ([#13](https://github.com/capawesome-team/capacitor-managed-configurations/issues/13)) ([c671919](https://github.com/capawesome-team/capacitor-managed-configurations/commit/c671919c281d286051114cc25ea334245ea51018))

- rename to `@capawesome/capacitor-managed-configurations` ([#14](https://github.com/capawesome-team/capacitor-managed-configurations/issues/14)) ([7b0404b](https://github.com/capawesome-team/capacitor-managed-configurations/commit/7b0404bc8a48de155bc5376acaf1ed7a5543dd38))

## [0.1.4](https://github.com/robingenz/capacitor-managed-configurations/compare/v0.1.3...v0.1.4) (2022-01-26)

### Bug Fixes

- inline source code in esm map files ([0804609](https://github.com/robingenz/capacitor-managed-configurations/commit/08046095a5db2d77368aba261a9e88829ae35c74))

## [0.1.3](https://github.com/robingenz/capacitor-managed-configurations/compare/v0.1.2...v0.1.3) (2021-08-16)

### Bug Fixes

- **ios:** return `null` instead of `undefined` ([#9](https://github.com/robingenz/capacitor-managed-configurations/issues/9)) ([8777954](https://github.com/robingenz/capacitor-managed-configurations/commit/87779549813ecbeda09fd9a11e3ac4f50f0693d6))

## [0.1.2](https://github.com/robingenz/capacitor-managed-configurations/compare/v0.1.1...v0.1.2) (2021-08-12)

### Features

- add iOS support ([#6](https://github.com/robingenz/capacitor-managed-configurations/issues/6)) ([afa71c4](https://github.com/robingenz/capacitor-managed-configurations/commit/afa71c4704f49a0ba2e61e460be4c26a42ad3a37))

## [0.1.1](https://github.com/robingenz/capacitor-managed-configurations/compare/v0.1.0...v0.1.1) (2021-08-12)

### Bug Fixes

- **android:** rename method `getInteger` to `getNumber` ([bf53e93](https://github.com/robingenz/capacitor-managed-configurations/commit/bf53e93b0530d3d55753f2e09b36ad65cc5d2024))

## 0.1.0 (2021-08-11)

Initial release 🎉
