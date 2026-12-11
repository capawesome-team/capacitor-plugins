# Changelog

## 0.2.0

### Minor Changes

- [`d40e664647a4ae6acbe48af8cb83c5fbd2001082`](https://github.com/capawesome-team/capacitor-plugins/commit/d40e664647a4ae6acbe48af8cb83c5fbd2001082) ([#1283](https://github.com/capawesome-team/capacitor-plugins/pull/1283)): refactor(android)!: no longer read the Gradle version variables of the native SDKs (see `BREAKING.md`)

- [`11a308bc790a031376a20648f9872108c6a86ae3`](https://github.com/capawesome-team/capacitor-plugins/commit/11a308bc790a031376a20648f9872108c6a86ae3) ([#1268](https://github.com/capawesome-team/capacitor-plugins/pull/1268)): feat!: update to Capacitor 9 (see `BREAKING.md`)

- [`9b61702310c5d3842258ff40075e86fd75f36ccc`](https://github.com/capawesome-team/capacitor-plugins/commit/9b61702310c5d3842258ff40075e86fd75f36ccc) ([#1291](https://github.com/capawesome-team/capacitor-plugins/pull/1291)): feat!: update the Intune App SDK for iOS to version 22, which requires iOS 18, and MSAL to version 2.19.2 on iOS and 8.7.1 on Android

### Patch Changes

- [`f2dc3e8fb84e6ba482e62e8be8d62d524ece833f`](https://github.com/capawesome-team/capacitor-plugins/commit/f2dc3e8fb84e6ba482e62e8be8d62d524ece833f) ([#1264](https://github.com/capawesome-team/capacitor-plugins/pull/1264)): fix(android): acquire the MAM service token with the account's authority so that single-tenant app registrations can enroll

- [`9d2bab859b9476423d3cb5eef1e15b022459917e`](https://github.com/capawesome-team/capacitor-plugins/commit/9d2bab859b9476423d3cb5eef1e15b022459917e) ([#1332](https://github.com/capawesome-team/capacitor-plugins/pull/1332)): fix(ios): add a privacy manifest

- [`ffc2340b11f56fa61d57c46edcbd501bb21b07ce`](https://github.com/capawesome-team/capacitor-plugins/commit/ffc2340b11f56fa61d57c46edcbd501bb21b07ce) ([#1310](https://github.com/capawesome-team/capacitor-plugins/pull/1310)): refactor: change the message of the `UNIMPLEMENTED` error to "This method is not implemented on this platform."

## 0.1.3

### Patch Changes

- [`354b7da56c8f15fa4372e7d4e82cfc447a6dd6e8`](https://github.com/capawesome-team/capacitor-plugins/commit/354b7da56c8f15fa4372e7d4e82cfc447a6dd6e8) ([#1130](https://github.com/capawesome-team/capacitor-plugins/pull/1130)): fix(ios): pin MSAL to `2.16.0` because the `2.16.1` tag has no release artifacts and SPM resolution fails

## 0.1.2

### Patch Changes

- [`f38e98f66007eb90b1eb5268ae3e11cf958ab2b9`](https://github.com/capawesome-team/capacitor-plugins/commit/f38e98f66007eb90b1eb5268ae3e11cf958ab2b9) ([#1098](https://github.com/capawesome-team/capacitor-plugins/pull/1098)): feat: add `remediateCompliance(...)` method and `PROTECTION_POLICY_REQUIRED` error code

## 0.1.1

### Patch Changes

- [`41e4d0bdd0952a5134f282c61c2f39aa3e546d12`](https://github.com/capawesome-team/capacitor-plugins/commit/41e4d0bdd0952a5134f282c61c2f39aa3e546d12) ([#1067](https://github.com/capawesome-team/capacitor-plugins/pull/1067)): feat: add `protectFile(...)`, `isFileEncrypted(...)` and `decryptFile(...)` methods

## 0.1.0

### Minor Changes

- [`f2c423dffcc1056fd26768e0aecdf213d04a0f09`](https://github.com/capawesome-team/capacitor-plugins/commit/f2c423dffcc1056fd26768e0aecdf213d04a0f09) ([#920](https://github.com/capawesome-team/capacitor-plugins/pull/920)): Initial release 🎉
