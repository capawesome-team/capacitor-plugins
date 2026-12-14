# Changelog

## 0.6.0

### Minor Changes

- [`c786898b143c8012379ca20b5ddb05ccd3588d3e`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/c786898b143c8012379ca20b5ddb05ccd3588d3e) ([#843](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/843)): fix(web)!: resolve `isAvailable()` with `false` instead of rejecting (see `BREAKING.md`)

- [`414b492d83653d3fd614f9f66735f610b866edf5`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/414b492d83653d3fd614f9f66735f610b866edf5) ([#738](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/738)): feat!: update to Capacitor 9 (see `BREAKING.md`)

- [`343f40809430287662be4dbfa6c0a5fce0214e0d`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/343f40809430287662be4dbfa6c0a5fce0214e0d) ([#761](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/761)): feat(android)!: update the default of the `androidxBiometricVersion` variable to `1.4.0` (see `BREAKING.md`)

### Patch Changes

- [`109a2d2948eddf567d01472bf8cb84e83c16eff7`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/109a2d2948eddf567d01472bf8cb84e83c16eff7) ([#730](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/730)): refactor(android): ship the ProGuard rules with the plugin

- [`75d18fbc4d22f63bdc4c61c15dc561c7e8766cbe`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/75d18fbc4d22f63bdc4c61c15dc561c7e8766cbe) ([#772](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/772)): refactor: change the message of the `UNAVAILABLE` error to "This method is not available on this device."

- [`ca18560f2eef00febb0d2fcadf5542e0df4d8988`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/ca18560f2eef00febb0d2fcadf5542e0df4d8988) ([#777](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/777)): refactor: change the message of the `UNIMPLEMENTED` error to "This method is not implemented on this platform."

- [`109a2d2948eddf567d01472bf8cb84e83c16eff7`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/109a2d2948eddf567d01472bf8cb84e83c16eff7) ([#730](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/730)): chore: update the `LICENSE` file

## 0.5.6

### Patch Changes

- [`3a5729f6fb3f5dcea94289211f689eaac39c6adb`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/3a5729f6fb3f5dcea94289211f689eaac39c6adb) ([#614](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/614)): fix(android): fall back to `BiometricStrength.WEAK` on Android 9 and 10 when `allowDeviceCredential` is `true` instead of rejecting `authenticate(...)`

- [`67ce3bb01feffd9bca30658da13f68021cbce734`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/67ce3bb01feffd9bca30658da13f68021cbce734) ([#615](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/615)): fix: reject `authenticate(...)` while another authentication is in progress instead of replacing the active prompt

- [`676ed9102c638937837ba29a09a8f1d01482b574`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/676ed9102c638937837ba29a09a8f1d01482b574) ([#623](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/623)): fix(android): include the `ENROLLMENT_EXISTS` and `NOT_ACTIVE` error codes in rejections

## 0.5.5

### Patch Changes

- [`d31e7c2b33eeabfaf0635b84b39d069c549bf50c`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/d31e7c2b33eeabfaf0635b84b39d069c549bf50c) ([#555](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/555)): fix(ios): remove the SPM test target that made the published package unresolvable by SwiftPM

## 0.5.4

### Patch Changes

- [`692812b983ce8840ab7fda3450c2d6bdca7543d0`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/692812b983ce8840ab7fda3450c2d6bdca7543d0) ([#466](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/466)): feat: add `isLockedOut()`, `isAllowed()`, and `getBiometricTypes()` methods

## 0.5.3

### Patch Changes

- [`ae6d88433783c1fdabce08a841078bd4420ea906`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/ae6d88433783c1fdabce08a841078bd4420ea906) ([#434](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/434)): chore: declare package license

- [`cc425a124a9ae2967f9e7a564f1fbfd450dd6464`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/cc425a124a9ae2967f9e7a564f1fbfd450dd6464) ([#455](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/455)): chore: replace LICENSE with the new End User License Agreement (EULA). See https://capawesome.io/legal/eula/ for the current version.

## 0.5.2

### Patch Changes

- [`ae03cf50eb66ad15f91d922443cfb4e9c071ed8f`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/ae03cf50eb66ad15f91d922443cfb4e9c071ed8f) ([#406](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/406)): fix(android): AGP 9.0 no longer supports `proguard-android.txt`

## 0.5.1

### Patch Changes

- [`08e5cbdfdbc4b6fa4fff4c5cde1deac7da7d0fcc`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/08e5cbdfdbc4b6fa4fff4c5cde1deac7da7d0fcc) ([#389](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/389)): feat: add `getBiometricType()` method

## 0.5.0

### Minor Changes

- [`9b4b5a5f34bc17e87543f3ee24ec38c1a6df344d`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/9b4b5a5f34bc17e87543f3ee24ec38c1a6df344d) ([#353](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/353)): feat!: update to Capacitor 8 (see `BREAKING.md`)

## 0.4.1

### Patch Changes

- [`e304408abd4dba89d111475794483bea2ab68c62`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/e304408abd4dba89d111475794483bea2ab68c62) ([#167](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/167)): fix(ios): reject plugin call if privacy descriptions are missing

## 0.4.0

### Minor Changes

- [`79c956c7faa04f998d5725a2d780fda0aad7822e`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/79c956c7faa04f998d5725a2d780fda0aad7822e) ([#177](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/177)): feat(android): add `enroll()` method

## 0.3.0

### Minor Changes

- [`6ed65c991bd76f025eeab4a396b0501c01f9c722`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/6ed65c991bd76f025eeab4a396b0501c01f9c722) ([#174](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/174)): feat: add `cancelAuthentication()` method

## 0.2.0

### Minor Changes

- [`40ceb68d347f5f48a09ead80c622bf80c141a5c6`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/40ceb68d347f5f48a09ead80c622bf80c141a5c6) ([#172](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/172)): feat(android): add `getAuthenticationType()` method

## 0.1.0

### Minor Changes

- [`da79ed8672a2365d7f3b401012eff1c529ffe4bb`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/da79ed8672a2365d7f3b401012eff1c529ffe4bb) ([#127](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/127)): Initial release 🎉
