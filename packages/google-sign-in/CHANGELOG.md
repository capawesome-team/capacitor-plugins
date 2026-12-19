# Changelog

## 9.1.0

### Minor Changes

- [`bc178d77f73f3d9ea0d1733e49abfc2061fb7772`](https://github.com/capawesome-team/capacitor-plugins/commit/bc178d77f73f3d9ea0d1733e49abfc2061fb7772) ([#1372](https://github.com/capawesome-team/capacitor-plugins/pull/1372)): feat(ios): support `nonce` in `signIn(...)`

## 9.0.0

### Major Changes

- [`d40e664647a4ae6acbe48af8cb83c5fbd2001082`](https://github.com/capawesome-team/capacitor-plugins/commit/d40e664647a4ae6acbe48af8cb83c5fbd2001082) ([#1283](https://github.com/capawesome-team/capacitor-plugins/pull/1283)): refactor(android)!: no longer read the Gradle version variables of the native SDKs (see `BREAKING.md`)

- [`11a308bc790a031376a20648f9872108c6a86ae3`](https://github.com/capawesome-team/capacitor-plugins/commit/11a308bc790a031376a20648f9872108c6a86ae3) ([#1268](https://github.com/capawesome-team/capacitor-plugins/pull/1268)): feat!: update to Capacitor 9 (see `BREAKING.md`)

- [`22d3f8bea0474b288425735100712a238c0c4e4f`](https://github.com/capawesome-team/capacitor-plugins/commit/22d3f8bea0474b288425735100712a238c0c4e4f) ([#1287](https://github.com/capawesome-team/capacitor-plugins/pull/1287)): feat!: update `play-services-auth` to version `22.0.0` on Android and the Google Sign-In SDK to version `10.1.0` on iOS (see `BREAKING.md`)

### Minor Changes

- [`22cb079d6221568d1646d6490b84f71e5f439ef0`](https://github.com/capawesome-team/capacitor-plugins/commit/22cb079d6221568d1646d6490b84f71e5f439ef0) ([#1138](https://github.com/capawesome-team/capacitor-plugins/pull/1138)): feat: add `authorize(...)` method to get an access token without signing in again

- [`f3da1ee1feea614469cff51c0f1fc4f3a7b2c6df`](https://github.com/capawesome-team/capacitor-plugins/commit/f3da1ee1feea614469cff51c0f1fc4f3a7b2c6df) ([#1173](https://github.com/capawesome-team/capacitor-plugins/pull/1173)): fix(android)!: no longer reject Credential Manager failures such as `Account reauth failed` with `SIGN_IN_CANCELED`

### Patch Changes

- [`ffc2340b11f56fa61d57c46edcbd501bb21b07ce`](https://github.com/capawesome-team/capacitor-plugins/commit/ffc2340b11f56fa61d57c46edcbd501bb21b07ce) ([#1310](https://github.com/capawesome-team/capacitor-plugins/pull/1310)): refactor: change the message of the `UNIMPLEMENTED` error to "This method is not implemented on this platform."

## 0.1.4

### Patch Changes

- [`f114a9e6390697418b0ffd11b8db1db2d307b2dd`](https://github.com/capawesome-team/capacitor-plugins/commit/f114a9e6390697418b0ffd11b8db1db2d307b2dd) ([#1023](https://github.com/capawesome-team/capacitor-plugins/pull/1023)): fix(ios): remove the SPM test target that made the published package unresolvable by SwiftPM

## 0.1.3

### Patch Changes

- [`bd9c3bc9bde613fa85344086763cb644c644dab3`](https://github.com/capawesome-team/capacitor-plugins/commit/bd9c3bc9bde613fa85344086763cb644c644dab3) ([#994](https://github.com/capawesome-team/capacitor-plugins/pull/994)): fix(ios): expose the `SIGN_IN_CANCELED` error code and report a missing sign-in result with its own message

- [`bd9c3bc9bde613fa85344086763cb644c644dab3`](https://github.com/capawesome-team/capacitor-plugins/commit/bd9c3bc9bde613fa85344086763cb644c644dab3) ([#994](https://github.com/capawesome-team/capacitor-plugins/pull/994)): fix(android): preserve Credential Manager error details and add the `NO_CREDENTIAL_AVAILABLE` and `PROVIDER_CONFIGURATION_ERROR` error codes

## 0.1.2

### Patch Changes

- [`897b29e8e895eb22c39ba70914a1363faa9c68ad`](https://github.com/capawesome-team/capacitor-plugins/commit/897b29e8e895eb22c39ba70914a1363faa9c68ad) ([#808](https://github.com/capawesome-team/capacitor-plugins/pull/808)): fix(ios): dispatch sign-in UI presentation to main thread

## 0.1.1

### Patch Changes

- [`198ceeb1d81c734f198ab100dd9f3ea96fc4a511`](https://github.com/capawesome-team/capacitor-plugins/commit/198ceeb1d81c734f198ab100dd9f3ea96fc4a511) ([#776](https://github.com/capawesome-team/capacitor-plugins/pull/776)): fix(android): AGP 9.0 no longer supports `proguard-android.txt`

## 0.1.0

### Minor Changes

- [`38527b4497b9fe79aef92251702089d93c261c74`](https://github.com/capawesome-team/capacitor-plugins/commit/38527b4497b9fe79aef92251702089d93c261c74) ([#770](https://github.com/capawesome-team/capacitor-plugins/pull/770)): Initial release 🎉
