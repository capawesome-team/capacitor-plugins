# Changelog

## 9.0.0

### Major Changes

- [`d40e664647a4ae6acbe48af8cb83c5fbd2001082`](https://github.com/capawesome-team/capacitor-plugins/commit/d40e664647a4ae6acbe48af8cb83c5fbd2001082) ([#1283](https://github.com/capawesome-team/capacitor-plugins/pull/1283)): refactor(android)!: no longer read the Gradle version variables of the native SDKs (see `BREAKING.md`)

- [`11a308bc790a031376a20648f9872108c6a86ae3`](https://github.com/capawesome-team/capacitor-plugins/commit/11a308bc790a031376a20648f9872108c6a86ae3) ([#1268](https://github.com/capawesome-team/capacitor-plugins/pull/1268)): feat!: update to Capacitor 9 (see `BREAKING.md`)

- [`60a4f317ad7243849292f1b9c904cc8dc3f4a11b`](https://github.com/capawesome-team/capacitor-plugins/commit/60a4f317ad7243849292f1b9c904cc8dc3f4a11b) ([#1284](https://github.com/capawesome-team/capacitor-plugins/pull/1284)): feat!: update the PostHog SDKs to version 4 (see `BREAKING.md`)

- [`8c278c392ada425814878a0df7db0ba12f146f52`](https://github.com/capawesome-team/capacitor-plugins/commit/8c278c392ada425814878a0df7db0ba12f146f52) ([#1355](https://github.com/capawesome-team/capacitor-plugins/pull/1355)): fix!: reject `register(...)` with "value must be provided." on all platforms if the value is `null` or missing (see `BREAKING.md`)

### Patch Changes

- [`f9a7c8dd562d1895683aaa0e6b350520bdf26b72`](https://github.com/capawesome-team/capacitor-plugins/commit/f9a7c8dd562d1895683aaa0e6b350520bdf26b72) ([#1352](https://github.com/capawesome-team/capacitor-plugins/pull/1352)): fix(android): keep the string "null" as a string in properties

- [`55be5d4b1615692b1e59208d4f1de497d4eb9b58`](https://github.com/capawesome-team/capacitor-plugins/commit/55be5d4b1615692b1e59208d4f1de497d4eb9b58) ([#1353](https://github.com/capawesome-team/capacitor-plugins/pull/1353)): fix(android): reject `register(...)` with "value must be provided." if the value is missing

## 8.6.2

### Patch Changes

- [`30775ca1aec066ddba0efd8ca980cb8591b37963`](https://github.com/capawesome-team/capacitor-plugins/commit/30775ca1aec066ddba0efd8ca980cb8591b37963) ([#1056](https://github.com/capawesome-team/capacitor-plugins/pull/1056)): fix: reference the SDK by its real global name in the IIFE bundle

## 8.6.1

### Patch Changes

- [`f114a9e6390697418b0ffd11b8db1db2d307b2dd`](https://github.com/capawesome-team/capacitor-plugins/commit/f114a9e6390697418b0ffd11b8db1db2d307b2dd) ([#1023](https://github.com/capawesome-team/capacitor-plugins/pull/1023)): fix(ios): remove the SPM test target that made the published package unresolvable by SwiftPM

## 8.6.0

### Minor Changes

- [`7f10190199117f724a54dd89a8ba3228899a6189`](https://github.com/capawesome-team/capacitor-plugins/commit/7f10190199117f724a54dd89a8ba3228899a6189) ([#1011](https://github.com/capawesome-team/capacitor-plugins/pull/1011)): feat: add `getSessionId()` method

- [`7f10190199117f724a54dd89a8ba3228899a6189`](https://github.com/capawesome-team/capacitor-plugins/commit/7f10190199117f724a54dd89a8ba3228899a6189) ([#1011](https://github.com/capawesome-team/capacitor-plugins/pull/1011)): feat: add `setPersonProperties()` method

- [`7f10190199117f724a54dd89a8ba3228899a6189`](https://github.com/capawesome-team/capacitor-plugins/commit/7f10190199117f724a54dd89a8ba3228899a6189) ([#1011](https://github.com/capawesome-team/capacitor-plugins/pull/1011)): feat: add `surveys` and `preloadFeatureFlags` options

- [`7f10190199117f724a54dd89a8ba3228899a6189`](https://github.com/capawesome-team/capacitor-plugins/commit/7f10190199117f724a54dd89a8ba3228899a6189) ([#1011](https://github.com/capawesome-team/capacitor-plugins/pull/1011)): feat(web): add `webConfig` option to forward additional posthog-js configuration options

### Patch Changes

- [`7f10190199117f724a54dd89a8ba3228899a6189`](https://github.com/capawesome-team/capacitor-plugins/commit/7f10190199117f724a54dd89a8ba3228899a6189) ([#1011](https://github.com/capawesome-team/capacitor-plugins/pull/1011)): fix(android): `setup()` no longer rejects when `sessionReplayConfig` omits `debouncerDelay`

- [`7f10190199117f724a54dd89a8ba3228899a6189`](https://github.com/capawesome-team/capacitor-plugins/commit/7f10190199117f724a54dd89a8ba3228899a6189) ([#1011](https://github.com/capawesome-team/capacitor-plugins/pull/1011)): fix: `captureNetworkTelemetry` now defaults to `false` as documented

- [`7f10190199117f724a54dd89a8ba3228899a6189`](https://github.com/capawesome-team/capacitor-plugins/commit/7f10190199117f724a54dd89a8ba3228899a6189) ([#1011](https://github.com/capawesome-team/capacitor-plugins/pull/1011)): fix(ios): start session recording when `enableSessionReplay` is set via `setup()`

- [`7f10190199117f724a54dd89a8ba3228899a6189`](https://github.com/capawesome-team/capacitor-plugins/commit/7f10190199117f724a54dd89a8ba3228899a6189) ([#1011](https://github.com/capawesome-team/capacitor-plugins/pull/1011)): fix(web): disable session recording when `enableSessionReplay` is `false` or not set

## 8.5.1

### Patch Changes

- [`a84a011d0af745476991caaa9748424c0ac37482`](https://github.com/capawesome-team/capacitor-plugins/commit/a84a011d0af745476991caaa9748424c0ac37482) ([#975](https://github.com/capawesome-team/capacitor-plugins/pull/975)): fix(android): implement `startSessionRecording()` and `stopSessionRecording()`

## 8.5.0

### Minor Changes

- [`a34394c79d35caadd06910a2efdefb88010b8d33`](https://github.com/capawesome-team/capacitor-plugins/commit/a34394c79d35caadd06910a2efdefb88010b8d33) ([#892](https://github.com/capawesome-team/capacitor-plugins/pull/892)): feat: add error tracking with `captureException(...)` method and `autoCaptureExceptions` configuration option

## 8.4.2

### Patch Changes

- [`08b79b083fcda8bd07783a88752e42a81085a66d`](https://github.com/capawesome-team/capacitor-plugins/commit/08b79b083fcda8bd07783a88752e42a81085a66d) ([#816](https://github.com/capawesome-team/capacitor-plugins/pull/816)): fix(android): read `sessionReplayConfig` from Capacitor Configuration file

## 8.4.1

### Patch Changes

- [`e2df0974e263d1da6c859245ca91e3531d5fafc5`](https://github.com/capawesome-team/capacitor-plugins/commit/e2df0974e263d1da6c859245ca91e3531d5fafc5) ([#822](https://github.com/capawesome-team/capacitor-plugins/pull/822)): fix(ios): align PostHog SDK version rule across Podfile and podspec

## 8.4.0

### Minor Changes

- [`666ca4a88dc1af7bdbe1c3b8e8c0861607c0198f`](https://github.com/capawesome-team/capacitor-plugins/commit/666ca4a88dc1af7bdbe1c3b8e8c0861607c0198f) ([#805](https://github.com/capawesome-team/capacitor-plugins/pull/805)): feat: add `captureApplicationLifecycleEvents` configuration option

## 8.3.0

### Minor Changes

- [`578fce907bc01da7bb8e17b7e9aa69c84bcd04f4`](https://github.com/capawesome-team/capacitor-plugins/commit/578fce907bc01da7bb8e17b7e9aa69c84bcd04f4) ([#797](https://github.com/capawesome-team/capacitor-plugins/pull/797)): feat: add `apiHost` and `uiHost` configuration options

## 8.2.1

### Patch Changes

- [`198ceeb1d81c734f198ab100dd9f3ea96fc4a511`](https://github.com/capawesome-team/capacitor-plugins/commit/198ceeb1d81c734f198ab100dd9f3ea96fc4a511) ([#776](https://github.com/capawesome-team/capacitor-plugins/pull/776)): fix(android): AGP 9.0 no longer supports `proguard-android.txt`

## 8.2.0

### Minor Changes

- [`957183564aab64d8cbc4dd4da973ce64377d5747`](https://github.com/capawesome-team/capacitor-plugins/commit/957183564aab64d8cbc4dd4da973ce64377d5747) ([#773](https://github.com/capawesome-team/capacitor-plugins/pull/773)): feat: add `getDistinctId()` method

## 8.1.0

### Minor Changes

- [`8c4b07162156689dd9d80ed5af890d9f51e69456`](https://github.com/capawesome-team/capacitor-plugins/commit/8c4b07162156689dd9d80ed5af890d9f51e69456) ([#694](https://github.com/capawesome-team/capacitor-plugins/pull/694)): feat: add consent management and cookieless tracking support

## 8.0.0

### Major Changes

- [`a368efb4160bd515668d96bc6426b3a3b8b5a14e`](https://github.com/capawesome-team/capacitor-plugins/commit/a368efb4160bd515668d96bc6426b3a3b8b5a14e) ([#709](https://github.com/capawesome-team/capacitor-plugins/pull/709)): feat!: update dependencies to the latest versions (see `BREAKING.md`)

- [`12a22f63df48338afc9ed1ef91f7db0ace660540`](https://github.com/capawesome-team/capacitor-plugins/commit/12a22f63df48338afc9ed1ef91f7db0ace660540) ([#705](https://github.com/capawesome-team/capacitor-plugins/pull/705)): feat!: update to Capacitor 8 (see `BREAKING.md`)

- [`2b46fb7f217f45a90b8cc50fb02b45df5ffe4a8a`](https://github.com/capawesome-team/capacitor-plugins/commit/2b46fb7f217f45a90b8cc50fb02b45df5ffe4a8a) ([#710](https://github.com/capawesome-team/capacitor-plugins/pull/710)): feat!: update `posthog-js` peer dependency to version `^1.306.2`

## 7.4.0

### Minor Changes

- [`d22b726226f2426fa652ee67a47a350d9abd16e9`](https://github.com/capawesome-team/capacitor-plugins/commit/d22b726226f2426fa652ee67a47a350d9abd16e9) ([#666](https://github.com/capawesome-team/capacitor-plugins/pull/666)): feat(posthog): accept strings and primitives as super property values in register method

## 7.3.0

### Minor Changes

- [`419231d7f385bb2bd707c064fb908042e9fc3340`](https://github.com/capawesome-team/capacitor-plugins/commit/419231d7f385bb2bd707c064fb908042e9fc3340) ([#632](https://github.com/capawesome-team/capacitor-plugins/pull/632)): feat: support session replay

## 7.2.0

### Minor Changes

- [`e2e3bc772d9c49117a1b6dbb63f71fa1ce59c99d`](https://github.com/capawesome-team/capacitor-plugins/commit/e2e3bc772d9c49117a1b6dbb63f71fa1ce59c99d) ([#561](https://github.com/capawesome-team/capacitor-plugins/pull/561)): feat: add configuration options for setup

## 7.1.0

### Minor Changes

- [`06c5318c6d476bb3a434ce076ff970fca137ec3e`](https://github.com/capawesome-team/capacitor-plugins/commit/06c5318c6d476bb3a434ce076ff970fca137ec3e) ([#445](https://github.com/capawesome-team/capacitor-plugins/pull/445)): feat: add `getFeatureFlagPayload(...)` method

## 7.0.1

### Patch Changes

- [`1dc1fe3626a199a0f5dec2685443d74589cf43e5`](https://github.com/capawesome-team/capacitor-plugins/commit/1dc1fe3626a199a0f5dec2685443d74589cf43e5) ([#407](https://github.com/capawesome-team/capacitor-plugins/pull/407)): fix: set correct target paths for SPM support

## 7.0.0

### Major Changes

- [`a8a9e276492df2176b327c6eedae5325ea0442ea`](https://github.com/capawesome-team/capacitor-plugins/commit/a8a9e276492df2176b327c6eedae5325ea0442ea) ([#402](https://github.com/capawesome-team/capacitor-plugins/pull/402)): feat: update to Capacitor 7

- [`d5d0d711a2aa16c2ea6fd1c88b3156225dd08933`](https://github.com/capawesome-team/capacitor-plugins/commit/d5d0d711a2aa16c2ea6fd1c88b3156225dd08933) ([#400](https://github.com/capawesome-team/capacitor-plugins/pull/400)): chore(deps): update third party SDKs to the latest version

### Minor Changes

- [`b301d031f9a6a1455ab35d735e7b2349584b8371`](https://github.com/capawesome-team/capacitor-plugins/commit/b301d031f9a6a1455ab35d735e7b2349584b8371) ([#388](https://github.com/capawesome-team/capacitor-plugins/pull/388)): feat: support feature flags

- [`fdbcd817f6ab89525149685045f6ea7b78606b45`](https://github.com/capawesome-team/capacitor-plugins/commit/fdbcd817f6ab89525149685045f6ea7b78606b45) ([#382](https://github.com/capawesome-team/capacitor-plugins/pull/382)): feat: add SPM support

## 6.0.0

### Major Changes

- [`f15231c`](https://github.com/capawesome-team/capacitor-plugins/commit/f15231c5dc5007116b75a8a68b276d04e216545c) ([#287](https://github.com/capawesome-team/capacitor-plugins/pull/287)): Initial release 🎉
