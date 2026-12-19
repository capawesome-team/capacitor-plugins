# Changelog

## 9.0.1

### Patch Changes

- [`56b27ead6e880a8f289b8a55302faac5f5534f33`](https://github.com/capawesome-team/capacitor-plugins/commit/56b27ead6e880a8f289b8a55302faac5f5534f33) ([#1371](https://github.com/capawesome-team/capacitor-plugins/pull/1371)): fix(android): format and parse `value`, `min` and `max` with a fixed locale, the same as iOS

## 9.0.0

### Major Changes

- [`11a308bc790a031376a20648f9872108c6a86ae3`](https://github.com/capawesome-team/capacitor-plugins/commit/11a308bc790a031376a20648f9872108c6a86ae3) ([#1268](https://github.com/capawesome-team/capacitor-plugins/pull/1268)): feat!: update to Capacitor 9 (see `BREAKING.md`)

### Patch Changes

- [`fe4158c280a39db7eea0cd568f2862f7973d95ca`](https://github.com/capawesome-team/capacitor-plugins/commit/fe4158c280a39db7eea0cd568f2862f7973d95ca) ([#1281](https://github.com/capawesome-team/capacitor-plugins/pull/1281)): fix(android): apply the `androidDatePickerMode` and `androidTimePickerMode` configuration options

## 8.2.0

### Minor Changes

- [`5d0a6e534c354e066c5e068cb1bb15673f8abafe`](https://github.com/capawesome-team/capacitor-plugins/commit/5d0a6e534c354e066c5e068cb1bb15673f8abafe) ([#1105](https://github.com/capawesome-team/capacitor-plugins/pull/1105)): feat(ios): use the Liquid Glass design on iOS 26

## 8.1.5

### Patch Changes

- [`1a1b5e3cd24d8e3a924250411356ae7b2cee9bbf`](https://github.com/capawesome-team/capacitor-plugins/commit/1a1b5e3cd24d8e3a924250411356ae7b2cee9bbf) ([#1042](https://github.com/capawesome-team/capacitor-plugins/pull/1042)): fix(android): dismiss the picker when the system language, font scale or layout direction changes to avoid an unresponsive dialog

## 8.1.4

### Patch Changes

- [`3df3e8ccc10dcc360925530c73bedc25ff81d4b4`](https://github.com/capawesome-team/capacitor-plugins/commit/3df3e8ccc10dcc360925530c73bedc25ff81d4b4) ([#1037](https://github.com/capawesome-team/capacitor-plugins/pull/1037)): fix: republish the package because the previous version was missing the `dist/` folder on the Capawesome npm registry

## 8.1.3

### Patch Changes

- [`f114a9e6390697418b0ffd11b8db1db2d307b2dd`](https://github.com/capawesome-team/capacitor-plugins/commit/f114a9e6390697418b0ffd11b8db1db2d307b2dd) ([#1023](https://github.com/capawesome-team/capacitor-plugins/pull/1023)): fix(ios): remove the SPM test target that made the published package unresolvable by SwiftPM

## 8.1.2

### Patch Changes

- [`fc6c32db1b10f084550ac450213f5ed447ea709f`](https://github.com/capawesome-team/capacitor-plugins/commit/fc6c32db1b10f084550ac450213f5ed447ea709f) ([#981](https://github.com/capawesome-team/capacitor-plugins/pull/981)): fix(ios): present pickers from the Capacitor bridge view controller to support scene-based apps

## 8.1.1

### Patch Changes

- [`d374ae0f958276c7d3e89a90cce4f6d0d090c7b0`](https://github.com/capawesome-team/capacitor-plugins/commit/d374ae0f958276c7d3e89a90cce4f6d0d090c7b0) ([#880](https://github.com/capawesome-team/capacitor-plugins/pull/880)): fix(android): show the picker dialog on the UI thread to prevent crashes (`CalledFromWrongThreadException`/`WindowLeaked`) on configuration changes

## 8.1.0

### Minor Changes

- [`20f261efb405e6d6b1a90452a632a53e63ad3a07`](https://github.com/capawesome-team/capacitor-plugins/commit/20f261efb405e6d6b1a90452a632a53e63ad3a07) ([#862](https://github.com/capawesome-team/capacitor-plugins/pull/862)): feat: add `month` mode to `present(...)` for month and year selection

## 8.0.1

### Patch Changes

- [`198ceeb1d81c734f198ab100dd9f3ea96fc4a511`](https://github.com/capawesome-team/capacitor-plugins/commit/198ceeb1d81c734f198ab100dd9f3ea96fc4a511) ([#776](https://github.com/capawesome-team/capacitor-plugins/pull/776)): fix(android): AGP 9.0 no longer supports `proguard-android.txt`

## 8.0.0

### Major Changes

- [`12a22f63df48338afc9ed1ef91f7db0ace660540`](https://github.com/capawesome-team/capacitor-plugins/commit/12a22f63df48338afc9ed1ef91f7db0ace660540) ([#705](https://github.com/capawesome-team/capacitor-plugins/pull/705)): feat!: update to Capacitor 8 (see `BREAKING.md`)

## 7.2.0

### Minor Changes

- [`4c129d99a633c0e7cffc0fa4fb81de0bf17059a2`](https://github.com/capawesome-team/capacitor-plugins/commit/4c129d99a633c0e7cffc0fa4fb81de0bf17059a2) ([#661](https://github.com/capawesome-team/capacitor-plugins/pull/661)): feat: add `cancel()` method

## 7.1.0

### Minor Changes

- [`43cf6c300382db3c3af8d5e64ebe38deb6821b93`](https://github.com/capawesome-team/capacitor-plugins/commit/43cf6c300382db3c3af8d5e64ebe38deb6821b93) ([#616](https://github.com/capawesome-team/capacitor-plugins/pull/616)): feat(ios): add `minuteInterval` option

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

## 5.1.1

### Patch Changes

- [`4701f7a`](https://github.com/capawesome-team/capacitor-plugins/commit/4701f7a27888b960c2e5f6087cb2e076a67e35b4) ([#77](https://github.com/capawesome-team/capacitor-plugins/pull/77)): fix(android): missing null check on `max`

## 5.1.0

### Minor Changes

- [`202bfb9`](https://github.com/capawesome-team/capacitor-plugins/commit/202bfb98697d6ebc1baa98c3b4daeda711f7697d) ([#51](https://github.com/capawesome-team/capacitor-plugins/pull/51)): feat(android): support spinner mode

## 5.0.0

### Major Changes

- [`3442479`](https://github.com/capawesome-team/capacitor-plugins/commit/3442479e9927c8a9641b0f27c04268d2bdb189a4) ([#20](https://github.com/capawesome-team/capacitor-plugins/pull/20)): feat!: update to Capacitor 5

### Patch Changes

- [`595add4`](https://github.com/capawesome-team/capacitor-plugins/commit/595add4a991d454370fd1bb4df947279ff2d0b0a) ([#23](https://github.com/capawesome-team/capacitor-plugins/pull/23)): fix(ios): `getConfigValue` is deprecated

## [0.2.2](https://github.com/capawesome-team/sponsorware/compare/v0.2.1...v0.2.2) (2023-02-14)

### Bug Fixes

- **ios:** respect safe area at the bottom ([#11](https://github.com/capawesome-team/sponsorware/issues/11)) ([facae16](https://github.com/capawesome-team/sponsorware/commit/facae162ab69d9120a4d7d41dba4f1b0d29e0148))

## [0.2.1](https://github.com/capawesome-team/sponsorware/compare/v0.2.0...v0.2.1) (2022-09-28)

### Bug Fixes

- **ios:** font not visible with certain dark/light mode combination ([#10](https://github.com/capawesome-team/sponsorware/issues/10)) ([fafd18f](https://github.com/capawesome-team/sponsorware/commit/fafd18f0c21bccdd8d9c892922be2b622cdab638))

## [0.2.0](https://github.com/capawesome-team/sponsorware/compare/v0.1.0...v0.2.0) (2022-08-24)

### ⚠ BREAKING CHANGES

- feat: throw error on cancel or dismiss (#8)

### Features

- feat: throw error on cancel or dismiss ([#8](https://github.com/capawesome-team/sponsorware/issues/8)) ([6649042](https://github.com/capawesome-team/sponsorware/commit/66490423c769a3560fa2120fa290b07ebdd30678))

## [0.1.0](https://github.com/capawesome-team/sponsorware/compare/v0.0.2...v0.1.0) (2022-08-20)

### ⚠ BREAKING CHANGES

- update to Capacitor 4 (#1)

### Features

- update to Capacitor 4 ([#1](https://github.com/capawesome-team/sponsorware/issues/1)) ([1caa23f](https://github.com/capawesome-team/sponsorware/commit/1caa23fa30d57a11ea319e8e89a7ffd8028476b5))

## [0.0.2](https://github.com/capawesome-team/sponsorware/compare/v0.0.1...v0.0.2) (2022-08-14)

### Features

- add `locale` option ([#5](https://github.com/capawesome-team/sponsorware/issues/5)) ([6b95812](https://github.com/capawesome-team/sponsorware/commit/6b95812b68c86bae10c9c9ba6d376feffc533980))
- **ios:** switch to `inline` style ([8f0bd7c](https://github.com/capawesome-team/sponsorware/commit/8f0bd7c077af4a077e950c0c646e7ef74ea07b0a))

## 0.0.1 (2022-08-12)

Initial release 🎉
