# Changelog

## 0.6.0

### Minor Changes

- [`2593a5607afef2da950bfff16b1701d62dd5ca54`](https://github.com/capawesome-team/capacitor-plugins/commit/2593a5607afef2da950bfff16b1701d62dd5ca54) ([#1316](https://github.com/capawesome-team/capacitor-plugins/pull/1316)): fix(ios)!: use the `UNAVAILABLE` error code if the iOS version is too old for the method (see `BREAKING.md`)

- [`d40e664647a4ae6acbe48af8cb83c5fbd2001082`](https://github.com/capawesome-team/capacitor-plugins/commit/d40e664647a4ae6acbe48af8cb83c5fbd2001082) ([#1283](https://github.com/capawesome-team/capacitor-plugins/pull/1283)): refactor(android)!: no longer read the Gradle version variables of the native SDKs (see `BREAKING.md`)

- [`11a308bc790a031376a20648f9872108c6a86ae3`](https://github.com/capawesome-team/capacitor-plugins/commit/11a308bc790a031376a20648f9872108c6a86ae3) ([#1268](https://github.com/capawesome-team/capacitor-plugins/pull/1268)): feat!: update to Capacitor 9 (see `BREAKING.md`)

### Patch Changes

- [`da699fc750c49aed0ec561bdf49e6f9afe66d6eb`](https://github.com/capawesome-team/capacitor-plugins/commit/da699fc750c49aed0ec561bdf49e6f9afe66d6eb) ([#1320](https://github.com/capawesome-team/capacitor-plugins/pull/1320)): feat: add `isAvailable` to the result of `isAvailable()` and deprecate `available`

- [`62c96c04410d7aca40aebf6a7d547524377db524`](https://github.com/capawesome-team/capacitor-plugins/commit/62c96c04410d7aca40aebf6a7d547524377db524) ([#1307](https://github.com/capawesome-team/capacitor-plugins/pull/1307)): docs: correct the platforms in the method descriptions

- [`ffc2340b11f56fa61d57c46edcbd501bb21b07ce`](https://github.com/capawesome-team/capacitor-plugins/commit/ffc2340b11f56fa61d57c46edcbd501bb21b07ce) ([#1310](https://github.com/capawesome-team/capacitor-plugins/pull/1310)): refactor: change the message of the `UNIMPLEMENTED` error to "This method is not implemented on this platform."

## 0.5.2

### Patch Changes

- [`c9cd8fc57d78fd989547642aadbb9ae3a950d1b2`](https://github.com/capawesome-team/capacitor-plugins/commit/c9cd8fc57d78fd989547642aadbb9ae3a950d1b2) ([#1241](https://github.com/capawesome-team/capacitor-plugins/pull/1241)): fix(android,ios): pass the error code when a call is rejected

- [`c9cd8fc57d78fd989547642aadbb9ae3a950d1b2`](https://github.com/capawesome-team/capacitor-plugins/commit/c9cd8fc57d78fd989547642aadbb9ae3a950d1b2) ([#1241](https://github.com/capawesome-team/capacitor-plugins/pull/1241)): feat(android): update to Play Age Signals `0.0.6` and support `getRegulatoryRequirements()`, `setNextApplicableAgeFeaturesException(...)` and `setNextApplicableAgeFeaturesResult(...)`

## 0.5.1

### Patch Changes

- [`f114a9e6390697418b0ffd11b8db1db2d307b2dd`](https://github.com/capawesome-team/capacitor-plugins/commit/f114a9e6390697418b0ffd11b8db1db2d307b2dd) ([#1023](https://github.com/capawesome-team/capacitor-plugins/pull/1023)): fix(ios): remove the SPM test target that made the published package unresolvable by SwiftPM

## 0.5.0

### Minor Changes

- [`1c4321dfea9a4673633d323d2a8d17fb259b7dd6`](https://github.com/capawesome-team/capacitor-plugins/commit/1c4321dfea9a4673633d323d2a8d17fb259b7dd6) ([#938](https://github.com/capawesome-team/capacitor-plugins/pull/938)): feat!: update to Play Age Signals `0.0.4` (see `BREAKING.md`)

### Patch Changes

- [`1c4321dfea9a4673633d323d2a8d17fb259b7dd6`](https://github.com/capawesome-team/capacitor-plugins/commit/1c4321dfea9a4673633d323d2a8d17fb259b7dd6) ([#938](https://github.com/capawesome-team/capacitor-plugins/pull/938)): fix(android): map the error codes of the Play Age Signals library

- [`1c4321dfea9a4673633d323d2a8d17fb259b7dd6`](https://github.com/capawesome-team/capacitor-plugins/commit/1c4321dfea9a4673633d323d2a8d17fb259b7dd6) ([#938](https://github.com/capawesome-team/capacitor-plugins/pull/938)): feat(ios): add `getRegulatoryRequirements()` and `showSignificantUpdateAcknowledgment(...)` methods

## 0.4.1

### Patch Changes

- [`8c44f7b82b7c0de3b007a0a415ddefaebe91afcc`](https://github.com/capawesome-team/capacitor-plugins/commit/8c44f7b82b7c0de3b007a0a415ddefaebe91afcc) ([#905](https://github.com/capawesome-team/capacitor-plugins/pull/905)): fix(ios): resolve compile error when building with Xcode 26.4 or older

## 0.4.0

### Minor Changes

- [`68927802008460196e4c0c77d78108a178fbec18`](https://github.com/capawesome-team/capacitor-plugins/commit/68927802008460196e4c0c77d78108a178fbec18) ([#811](https://github.com/capawesome-team/capacitor-plugins/pull/811)): feat!: add `DECLARED` status, `ageRangeDeclaration`, and `SDK_VERSION_OUTDATED` error

## 0.3.3

### Patch Changes

- [`198ceeb1d81c734f198ab100dd9f3ea96fc4a511`](https://github.com/capawesome-team/capacitor-plugins/commit/198ceeb1d81c734f198ab100dd9f3ea96fc4a511) ([#776](https://github.com/capawesome-team/capacitor-plugins/pull/776)): fix(android): AGP 9.0 no longer supports `proguard-android.txt`

## 0.3.2

### Patch Changes

- [`a77b7cbe5dddf35b6edd70ce81b2a129166cc37d`](https://github.com/capawesome-team/capacitor-plugins/commit/a77b7cbe5dddf35b6edd70ce81b2a129166cc37d) ([#724](https://github.com/capawesome-team/capacitor-plugins/pull/724)): feat(android): add methods for testing

## 0.3.1

### Patch Changes

- [`9dcbf9a0d5a9f4158e1646bb28439fca041b4b74`](https://github.com/capawesome-team/capacitor-plugins/commit/9dcbf9a0d5a9f4158e1646bb28439fca041b4b74) ([#715](https://github.com/capawesome-team/capacitor-plugins/pull/715)): feat(ios): add `checkEligibility()` method

## 0.3.0

### Minor Changes

- [`a368efb4160bd515668d96bc6426b3a3b8b5a14e`](https://github.com/capawesome-team/capacitor-plugins/commit/a368efb4160bd515668d96bc6426b3a3b8b5a14e) ([#709](https://github.com/capawesome-team/capacitor-plugins/pull/709)): feat!: update dependencies to the latest versions (see `BREAKING.md`)

- [`12a22f63df48338afc9ed1ef91f7db0ace660540`](https://github.com/capawesome-team/capacitor-plugins/commit/12a22f63df48338afc9ed1ef91f7db0ace660540) ([#705](https://github.com/capawesome-team/capacitor-plugins/pull/705)): feat!: update to Capacitor 8 (see `BREAKING.md`)

## 0.2.0

### Minor Changes

- [`f5ecc64467f4ebc2944fb3115cd1f95517f5875a`](https://github.com/capawesome-team/capacitor-plugins/commit/f5ecc64467f4ebc2944fb3115cd1f95517f5875a) ([#677](https://github.com/capawesome-team/capacitor-plugins/pull/677)): feat(android)!: update to Play Age Signals API 0.0.1-beta02

## 0.1.1

### Patch Changes

- [`eee274390ad6c11f53ea9f9cd66a0470b12817db`](https://github.com/capawesome-team/capacitor-plugins/commit/eee274390ad6c11f53ea9f9cd66a0470b12817db) ([#672](https://github.com/capawesome-team/capacitor-plugins/pull/672)): feat(ios): add implementation

## 0.1.0

### Minor Changes

- [`4524b2d07c0edfa2441b7d3fbeaef7b85fc991fa`](https://github.com/capawesome-team/capacitor-plugins/commit/4524b2d07c0edfa2441b7d3fbeaef7b85fc991fa) ([#638](https://github.com/capawesome-team/capacitor-plugins/pull/638)): Initial release 🎉
