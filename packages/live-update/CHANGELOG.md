# Changelog

## 9.2.0

### Minor Changes

- [`d17bb06ed223d9fbad0ff45c1496663c5c069f5b`](https://github.com/capawesome-team/capacitor-plugins/commit/d17bb06ed223d9fbad0ff45c1496663c5c069f5b) ([#1383](https://github.com/capawesome-team/capacitor-plugins/pull/1383)): feat: download a file again after a lost connection or a server error

## 9.1.0

### Minor Changes

- [`88d697d65879610ccc2fb3ca8dda4fb1758fac64`](https://github.com/capawesome-team/capacitor-plugins/commit/88d697d65879610ccc2fb3ca8dda4fb1758fac64) ([#1376](https://github.com/capawesome-team/capacitor-plugins/pull/1376)): feat(android,ios): log the number of copied and downloaded files of a delta update

## 9.0.2

### Patch Changes

- [`16959524091d118bd46d8829bee1c90375c19b48`](https://github.com/capawesome-team/capacitor-plugins/commit/16959524091d118bd46d8829bee1c90375c19b48) ([#1366](https://github.com/capawesome-team/capacitor-plugins/pull/1366)): fix(ios): switch the server path on the main thread

## 9.0.1

### Patch Changes

- [`1d6e27b9ae3c39389efc33d692d71bf8f4d7a6dd`](https://github.com/capawesome-team/capacitor-plugins/commit/1d6e27b9ae3c39389efc33d692d71bf8f4d7a6dd) ([#1361](https://github.com/capawesome-team/capacitor-plugins/pull/1361)): fix(ios): reject with `Invalid public key.` if the public key cannot be read

- [`1d6e27b9ae3c39389efc33d692d71bf8f4d7a6dd`](https://github.com/capawesome-team/capacitor-plugins/commit/1d6e27b9ae3c39389efc33d692d71bf8f4d7a6dd) ([#1361](https://github.com/capawesome-team/capacitor-plugins/pull/1361)): fix: no longer download a bundle again that failed the signature verification with the same public key

## 9.0.0

### Major Changes

- [`d40e664647a4ae6acbe48af8cb83c5fbd2001082`](https://github.com/capawesome-team/capacitor-plugins/commit/d40e664647a4ae6acbe48af8cb83c5fbd2001082) ([#1283](https://github.com/capawesome-team/capacitor-plugins/pull/1283)): refactor(android)!: no longer read the Gradle version variables of the native SDKs (see `BREAKING.md`)

- [`11a308bc790a031376a20648f9872108c6a86ae3`](https://github.com/capawesome-team/capacitor-plugins/commit/11a308bc790a031376a20648f9872108c6a86ae3) ([#1268](https://github.com/capawesome-team/capacitor-plugins/pull/1268)): feat!: update to Capacitor 9 (see `BREAKING.md`)

- [`f4549f8cb8d05fb652ebcdecef9ea2c281db0745`](https://github.com/capawesome-team/capacitor-plugins/commit/f4549f8cb8d05fb652ebcdecef9ea2c281db0745) ([#1342](https://github.com/capawesome-team/capacitor-plugins/pull/1342)): feat(android,ios)!: add the native `LiveUpdateApp` class to update other web apps in the same native app, and give Ionic provider managers their own bundle storage (see `BREAKING.md`)

- [`8c6cccb96132a6bf915597dd13ae4521830621ac`](https://github.com/capawesome-team/capacitor-plugins/commit/8c6cccb96132a6bf915597dd13ae4521830621ac) ([#1321](https://github.com/capawesome-team/capacitor-plugins/pull/1321)): feat!: add `downloadLatestBundle(...)` and return `artifactType`, `checksum`, `downloadUrl` and `signature` from `fetchLatestBundle(...)` only for self-hosted bundles (see `BREAKING.md`)

### Patch Changes

- [`5c05096e98d936c3c115fa750922e26485df59a9`](https://github.com/capawesome-team/capacitor-plugins/commit/5c05096e98d936c3c115fa750922e26485df59a9) ([#1325](https://github.com/capawesome-team/capacitor-plugins/pull/1325)): fix(ios): use a random device ID per installation as on Android

- [`9d2bab859b9476423d3cb5eef1e15b022459917e`](https://github.com/capawesome-team/capacitor-plugins/commit/9d2bab859b9476423d3cb5eef1e15b022459917e) ([#1332](https://github.com/capawesome-team/capacitor-plugins/pull/1332)): fix(ios): add a privacy manifest

- [`27b3f30c9f9cfec435882f4cee0c31d8d3c0cce0`](https://github.com/capawesome-team/capacitor-plugins/commit/27b3f30c9f9cfec435882f4cee0c31d8d3c0cce0) ([#1289](https://github.com/capawesome-team/capacitor-plugins/pull/1289)): feat: update OkHttp to `5.5.1`, zip4j to `2.11.6` and ZIPFoundation to `0.9.21`

## 8.10.0

### Minor Changes

- [`a9c4c7d2c7a4a03808e0b74506286034e4555d84`](https://github.com/capawesome-team/capacitor-plugins/commit/a9c4c7d2c7a4a03808e0b74506286034e4555d84) ([#1250](https://github.com/capawesome-team/capacitor-plugins/pull/1250)): feat(electron): reject `sync(...)` and `fetchLatestBundle(...)` with `REQUEST_FAILED` when the server answers the update check with an error instead of resolving with no update

- [`a9c4c7d2c7a4a03808e0b74506286034e4555d84`](https://github.com/capawesome-team/capacitor-plugins/commit/a9c4c7d2c7a4a03808e0b74506286034e4555d84) ([#1250](https://github.com/capawesome-team/capacitor-plugins/pull/1250)): feat(electron): support the new update check of Capawesome Cloud and report failed updates

### Patch Changes

- [`6fbb74e308f40d33701c9ace151e08dab075ac43`](https://github.com/capawesome-team/capacitor-plugins/commit/6fbb74e308f40d33701c9ace151e08dab075ac43) ([#1251](https://github.com/capawesome-team/capacitor-plugins/pull/1251)): fix(android,ios): resolve `sync(...)` and `fetchLatestBundle(...)` without an update when the server answers the update check with the status 503

- [`a9c4c7d2c7a4a03808e0b74506286034e4555d84`](https://github.com/capawesome-team/capacitor-plugins/commit/a9c4c7d2c7a4a03808e0b74506286034e4555d84) ([#1250](https://github.com/capawesome-team/capacitor-plugins/pull/1250)): fix(electron): read a `publicKey` that is written in one line

- [`8fb0d63b54ad6f961de8713c8ba69e20f0d06fe6`](https://github.com/capawesome-team/capacitor-plugins/commit/8fb0d63b54ad6f961de8713c8ba69e20f0d06fe6) ([#1248](https://github.com/capawesome-team/capacitor-plugins/pull/1248)): fix(android,ios): resolve `ready(...)` with `rollback: false` and the stored `previousBundleId` when the ready timeout ran out while the built-in bundle was in use

- [`8fb0d63b54ad6f961de8713c8ba69e20f0d06fe6`](https://github.com/capawesome-team/capacitor-plugins/commit/8fb0d63b54ad6f961de8713c8ba69e20f0d06fe6) ([#1248](https://github.com/capawesome-team/capacitor-plugins/pull/1248)): fix(android,ios): block a rolled back bundle at the rollback, so that a `sync(...)` before the next `ready(...)` call does not apply it again

## 8.9.0

### Minor Changes

- [`b9b52e58db5fef92f83190f4d1d985f315df4224`](https://github.com/capawesome-team/capacitor-plugins/commit/b9b52e58db5fef92f83190f4d1d985f315df4224) ([#1233](https://github.com/capawesome-team/capacitor-plugins/pull/1233)): feat(android,ios): reject `downloadBundle(...)` with `BUNDLE_ALREADY_EXISTS` if the bundle already exists

- [`308bd83cafbd88b148933cc705c57c0d723f0e93`](https://github.com/capawesome-team/capacitor-plugins/commit/308bd83cafbd88b148933cc705c57c0d723f0e93) ([#1228](https://github.com/capawesome-team/capacitor-plugins/pull/1228)): feat(android,ios): reject `sync(...)` and `fetchLatestBundle(...)` with `REQUEST_FAILED` when the server answers the update check with an error instead of resolving with no update

- [`308bd83cafbd88b148933cc705c57c0d723f0e93`](https://github.com/capawesome-team/capacitor-plugins/commit/308bd83cafbd88b148933cc705c57c0d723f0e93) ([#1228](https://github.com/capawesome-team/capacitor-plugins/pull/1228)): feat(android,ios): support the new update check of Capawesome Cloud

- [`f2f551b5a3e526bc58bc2a2ac0b6a5d76bee3db0`](https://github.com/capawesome-team/capacitor-plugins/commit/f2f551b5a3e526bc58bc2a2ac0b6a5d76bee3db0) ([#1239](https://github.com/capawesome-team/capacitor-plugins/pull/1239)): feat(electron): return `customProperties` from `sync(...)` and use the same error codes as on Android and iOS. A failed request now has the code `REQUEST_FAILED`.

- [`1b91cf003c161e8ffd29c8bd82cd9edaa615cf2c`](https://github.com/capawesome-team/capacitor-plugins/commit/1b91cf003c161e8ffd29c8bd82cd9edaa615cf2c) ([#1237](https://github.com/capawesome-team/capacitor-plugins/pull/1237)): feat(android,ios): add the error codes `BUNDLE_NOT_FOUND`, `REQUEST_FAILED` and `SYNC_IN_PROGRESS`

- [`1ce6faae833fe2fd26f378b42205000666fee3c9`](https://github.com/capawesome-team/capacitor-plugins/commit/1ce6faae833fe2fd26f378b42205000666fee3c9) ([#1234](https://github.com/capawesome-team/capacitor-plugins/pull/1234)): feat(android,ios): return the custom properties of the next bundle from `sync(...)`

- [`308bd83cafbd88b148933cc705c57c0d723f0e93`](https://github.com/capawesome-team/capacitor-plugins/commit/308bd83cafbd88b148933cc705c57c0d723f0e93) ([#1228](https://github.com/capawesome-team/capacitor-plugins/pull/1228)): feat(android,ios): send a `User-Agent` header with the name and the version of the plugin

### Patch Changes

- [`56b78d684eed764b748dec338e02c10e4bf454fa`](https://github.com/capawesome-team/capacitor-plugins/commit/56b78d684eed764b748dec338e02c10e4bf454fa) ([#1230](https://github.com/capawesome-team/capacitor-plugins/pull/1230)): fix(android): return the result of the first method call after a page reload

- [`308bd83cafbd88b148933cc705c57c0d723f0e93`](https://github.com/capawesome-team/capacitor-plugins/commit/308bd83cafbd88b148933cc705c57c0d723f0e93) ([#1228](https://github.com/capawesome-team/capacitor-plugins/pull/1228)): fix(android): return an empty `versionName` from `getVersionName()` if the app has no version name

- [`47fcca9092690f37938391ddf0de1d0ae96ab318`](https://github.com/capawesome-team/capacitor-plugins/commit/47fcca9092690f37938391ddf0de1d0ae96ab318) ([#1243](https://github.com/capawesome-team/capacitor-plugins/pull/1243)): fix(android,ios): reject a manifest with a file path outside of the bundle

- [`a1e12e96595706deb1413822db0006e9a71b1ca0`](https://github.com/capawesome-team/capacitor-plugins/commit/a1e12e96595706deb1413822db0006e9a71b1ca0) ([#1232](https://github.com/capawesome-team/capacitor-plugins/pull/1232)): fix(android,ios): do not send `downloadBundleProgress` events for a download without a known size

## 8.8.2

### Patch Changes

- [`6b9be87a217e4712a39b2e0fdbb777d75cff8269`](https://github.com/capawesome-team/capacitor-plugins/commit/6b9be87a217e4712a39b2e0fdbb777d75cff8269) ([#1221](https://github.com/capawesome-team/capacitor-plugins/pull/1221)): fix(ios): report the active bundle in the automatic update check on app start

## 8.8.1

### Patch Changes

- [`0dde414785dca3a985a8a426a7150030df674810`](https://github.com/capawesome-team/capacitor-plugins/commit/0dde414785dca3a985a8a426a7150030df674810) ([#1210](https://github.com/capawesome-team/capacitor-plugins/pull/1210)): fix(android): point the Maven POM project URL and organization to capawesome.io

## 8.8.0

### Minor Changes

- [`f28459ccb3a5b59476da2211a90866d495ed4795`](https://github.com/capawesome-team/capacitor-plugins/commit/f28459ccb3a5b59476da2211a90866d495ed4795) ([#1208](https://github.com/capawesome-team/capacitor-plugins/pull/1208)): feat: publish the Android library to Maven Central as `io.capawesome:capacitor-live-update`

## 8.7.1

### Patch Changes

- [`cceb241eb4046b6d715c164ca4aaebbc71de883f`](https://github.com/capawesome-team/capacitor-plugins/commit/cceb241eb4046b6d715c164ca4aaebbc71de883f) ([#1153](https://github.com/capawesome-team/capacitor-plugins/pull/1153)): fix: pause the `readyTimeout` rollback timer while the app is in the background

## 8.7.0

### Minor Changes

- [`b653c5015d9170878942f9264f1cb14291075584`](https://github.com/capawesome-team/capacitor-plugins/commit/b653c5015d9170878942f9264f1cb14291075584) ([#818](https://github.com/capawesome-team/capacitor-plugins/pull/818)): feat: integrate Ionic Live Update Provider SDK

### Patch Changes

- [`b653c5015d9170878942f9264f1cb14291075584`](https://github.com/capawesome-team/capacitor-plugins/commit/b653c5015d9170878942f9264f1cb14291075584) ([#818](https://github.com/capawesome-team/capacitor-plugins/pull/818)): fix(ios): reject with an error on network failures and invalid responses when fetching the latest bundle instead of resolving with no update

## 8.6.0

### Minor Changes

- [`6bb75918914d53dc2ad75d8e5ff008ca835e8cbb`](https://github.com/capawesome-team/capacitor-plugins/commit/6bb75918914d53dc2ad75d8e5ff008ca835e8cbb) ([#1114](https://github.com/capawesome-team/capacitor-plugins/pull/1114)): feat(android): use one device ID per installation across all app IDs

## 8.5.0

### Minor Changes

- [`f3b4aaf947e739c2073b4510ff6651a3efeb71f9`](https://github.com/capawesome-team/capacitor-plugins/commit/f3b4aaf947e739c2073b4510ff6651a3efeb71f9) ([#1109](https://github.com/capawesome-team/capacitor-plugins/pull/1109)): feat: add support for the Electron platform via [`@capawesome/capacitor-electron`](https://github.com/capawesome-team/capacitor-electron)

## 8.4.4

### Patch Changes

- [`7ebd0878716a963ea06d03fa3eecd6af13ed2195`](https://github.com/capawesome-team/capacitor-plugins/commit/7ebd0878716a963ea06d03fa3eecd6af13ed2195) ([#1096](https://github.com/capawesome-team/capacitor-plugins/pull/1096)): fix(android): reject with `Request timed out.` on HTTP timeouts and with `Bundle could not be downloaded.` on network errors during a download

- [`cf2223fc618585f57a76fef819cb1c592da8a77b`](https://github.com/capawesome-team/capacitor-plugins/commit/cf2223fc618585f57a76fef819cb1c592da8a77b) ([#1092](https://github.com/capawesome-team/capacitor-plugins/pull/1092)): fix: respect the `appId` set via `setConfig(...)` in `sync(...)`, `fetchLatestBundle(...)` and `fetchChannels(...)`

## 8.4.3

### Patch Changes

- [`2bdfcbe274557c28b9d4ff379edec80eec6765d8`](https://github.com/capawesome-team/capacitor-plugins/commit/2bdfcbe274557c28b9d4ff379edec80eec6765d8) ([#1072](https://github.com/capawesome-team/capacitor-plugins/pull/1072)): fix: delete temporary download files after the bundle was added or the download failed

## 8.4.2

### Patch Changes

- [`f114a9e6390697418b0ffd11b8db1db2d307b2dd`](https://github.com/capawesome-team/capacitor-plugins/commit/f114a9e6390697418b0ffd11b8db1db2d307b2dd) ([#1023](https://github.com/capawesome-team/capacitor-plugins/pull/1023)): fix(ios): remove the SPM test target that made the published package unresolvable by SwiftPM

## 8.4.1

### Patch Changes

- [`1b6109e6f4e1ed54551edcebaa9439923db6a78b`](https://github.com/capawesome-team/capacitor-plugins/commit/1b6109e6f4e1ed54551edcebaa9439923db6a78b) ([#989](https://github.com/capawesome-team/capacitor-plugins/pull/989)): fix: report the actual plugin version instead of a stale one on Android and iOS

## 8.4.0

### Minor Changes

- [`a24563f3c888d8f36498384faca71084a047abe4`](https://github.com/capawesome-team/capacitor-plugins/commit/a24563f3c888d8f36498384faca71084a047abe4) ([#826](https://github.com/capawesome-team/capacitor-plugins/pull/826)): feat(android): add brotli compression support to OkHttp client

### Patch Changes

- [`268e1cb5d6ee569c9edc0f35a9ffe8f2a3f4d07e`](https://github.com/capawesome-team/capacitor-plugins/commit/268e1cb5d6ee569c9edc0f35a9ffe8f2a3f4d07e) ([#971](https://github.com/capawesome-team/capacitor-plugins/pull/971)): fix: validate HTTP status of file downloads, ignore the URL cache and overwrite leftover files from failed download attempts on iOS

- [`cc44c67331599f6930f5b3a74f1844d30af2d6d9`](https://github.com/capawesome-team/capacitor-plugins/commit/cc44c67331599f6930f5b3a74f1844d30af2d6d9) ([#825](https://github.com/capawesome-team/capacitor-plugins/pull/825)): fix(android): replace deprecated Android APIs with AndroidX compat alternatives

## 8.3.0

### Minor Changes

- [`1f21d809f20d4dce0603048aaa80fbeaa84f7d3c`](https://github.com/capawesome-team/capacitor-plugins/commit/1f21d809f20d4dce0603048aaa80fbeaa84f7d3c): feat: add `channel` to `FetchLatestBundleResult`

### Patch Changes

- [`ffdde834abc2127421808206254c50727274ad70`](https://github.com/capawesome-team/capacitor-plugins/commit/ffdde834abc2127421808206254c50727274ad70) ([#873](https://github.com/capawesome-team/capacitor-plugins/pull/873)): fix: widen the Alamofire dependency range to `>= 5.10.2, < 6.0.0` so it can be used alongside other plugins that require a newer 5.x release

## 8.2.3

### Patch Changes

- [`d7a3d10e4ba1f22f7014bf814d0e3ba4d2842aa8`](https://github.com/capawesome-team/capacitor-plugins/commit/d7a3d10e4ba1f22f7014bf814d0e3ba4d2842aa8): fix: set correct plugin version

## 8.2.2

### Patch Changes

- [`f745456d73d53e850edca6434c7c54e191be2bf1`](https://github.com/capawesome-team/capacitor-plugins/commit/f745456d73d53e850edca6434c7c54e191be2bf1) ([#855](https://github.com/capawesome-team/capacitor-plugins/pull/855)): fix(android): prevent crash during bundle cleanup when a directory is unreadable

## 8.2.1

### Patch Changes

- [`04e530df241e3c2dd82dd12b406b6b885f973a4a`](https://github.com/capawesome-team/capacitor-plugins/commit/04e530df241e3c2dd82dd12b406b6b885f973a4a) ([#792](https://github.com/capawesome-team/capacitor-plugins/pull/792)): fix(android): clear zip file attributes before extraction to prevent EACCES errors

## 8.2.0

### Minor Changes

- [`780fdcebabdac14a8bc93ad4b4d7863a1fbd03de`](https://github.com/capawesome-team/capacitor-plugins/commit/780fdcebabdac14a8bc93ad4b4d7863a1fbd03de) ([#783](https://github.com/capawesome-team/capacitor-plugins/pull/783)): feat: add native channel configuration support

- [`fd6711d63359f77cc00f752b9b6396f9bc6b8541`](https://github.com/capawesome-team/capacitor-plugins/commit/fd6711d63359f77cc00f752b9b6396f9bc6b8541) ([#787](https://github.com/capawesome-team/capacitor-plugins/pull/787)): feat: add `fetchChannels(...)` method

- [`b4181e9af6fe7dd0c8c9c0cbc6d0359a887d50a2`](https://github.com/capawesome-team/capacitor-plugins/commit/b4181e9af6fe7dd0c8c9c0cbc6d0359a887d50a2) ([#785](https://github.com/capawesome-team/capacitor-plugins/pull/785)): feat: track device ID on bundle download

## 8.1.1

### Patch Changes

- [`198ceeb1d81c734f198ab100dd9f3ea96fc4a511`](https://github.com/capawesome-team/capacitor-plugins/commit/198ceeb1d81c734f198ab100dd9f3ea96fc4a511) ([#776](https://github.com/capawesome-team/capacitor-plugins/pull/776)): fix(android): AGP 9.0 no longer supports `proguard-android.txt`

## 8.1.0

### Minor Changes

- [`27ee06a17c765f4566da9142dcb51b7d198a857e`](https://github.com/capawesome-team/capacitor-plugins/commit/27ee06a17c765f4566da9142dcb51b7d198a857e) ([#721](https://github.com/capawesome-team/capacitor-plugins/pull/721)): feat(ios): add support for iOS 15

## 8.0.1

### Patch Changes

- [`3e2b674942044dfac576331b9f54a49c6eabf6de`](https://github.com/capawesome-team/capacitor-plugins/commit/3e2b674942044dfac576331b9f54a49c6eabf6de): fix: bump plugin version

## 8.0.0

### Major Changes

- [`a368efb4160bd515668d96bc6426b3a3b8b5a14e`](https://github.com/capawesome-team/capacitor-plugins/commit/a368efb4160bd515668d96bc6426b3a3b8b5a14e) ([#709](https://github.com/capawesome-team/capacitor-plugins/pull/709)): feat!: update dependencies to the latest versions (see `BREAKING.md`)

- [`12a22f63df48338afc9ed1ef91f7db0ace660540`](https://github.com/capawesome-team/capacitor-plugins/commit/12a22f63df48338afc9ed1ef91f7db0ace660540) ([#705](https://github.com/capawesome-team/capacitor-plugins/pull/705)): feat!: update to Capacitor 8 (see `BREAKING.md`)

- [`6160e3418df21467469a3d1a2c9fe8cb9d72dbd0`](https://github.com/capawesome-team/capacitor-plugins/commit/6160e3418df21467469a3d1a2c9fe8cb9d72dbd0): fix(ios)!: update minimum iOS deployment target to 16.0

## 7.4.0

### Minor Changes

- [`4704e4179b4d8693d8269348f4ad24b4e3ba06a8`](https://github.com/capawesome-team/capacitor-plugins/commit/4704e4179b4d8693d8269348f4ad24b4e3ba06a8) ([#688](https://github.com/capawesome-team/capacitor-plugins/pull/688)): feat: add `isSyncing()` method

- [`8351814e93a9cb7b2a45713cc070700e43742338`](https://github.com/capawesome-team/capacitor-plugins/commit/8351814e93a9cb7b2a45713cc070700e43742338) ([#689](https://github.com/capawesome-team/capacitor-plugins/pull/689)): feat: add `getDownloadedBundles()` method

- [`f1e83978f3a5e2fe9ebf2f172f2159465af44b45`](https://github.com/capawesome-team/capacitor-plugins/commit/f1e83978f3a5e2fe9ebf2f172f2159465af44b45) ([#686](https://github.com/capawesome-team/capacitor-plugins/pull/686)): feat: add `reloaded` event

- [`2425640fccfa62084ec74f0f26e68692174bd165`](https://github.com/capawesome-team/capacitor-plugins/commit/2425640fccfa62084ec74f0f26e68692174bd165) ([#691](https://github.com/capawesome-team/capacitor-plugins/pull/691)): feat: add `setConfig(...)`, `getConfig()`, and `resetConfig()` methods

- [`9d366dac6039e2567ae5adee684075506f5961f3`](https://github.com/capawesome-team/capacitor-plugins/commit/9d366dac6039e2567ae5adee684075506f5961f3) ([#690](https://github.com/capawesome-team/capacitor-plugins/pull/690)): feat: add `clearBlockedBundles()` and `getBlockedBundles()` methods

### Patch Changes

- [`525b112cbd244e97f07c939392029a40489753f5`](https://github.com/capawesome-team/capacitor-plugins/commit/525b112cbd244e97f07c939392029a40489753f5) ([#695](https://github.com/capawesome-team/capacitor-plugins/pull/695)): fix(android): make http requests asynchronous

- [`f7771fb158adf60659f9282da49eac43508e4d0d`](https://github.com/capawesome-team/capacitor-plugins/commit/f7771fb158adf60659f9282da49eac43508e4d0d) ([#697](https://github.com/capawesome-team/capacitor-plugins/pull/697)): fix(android): handle null values for checksum and signature correctly

## 7.3.0

### Minor Changes

- [`a90dc9e4c3232cb307a860eb8310aacfe5447e44`](https://github.com/capawesome-team/capacitor-plugins/commit/a90dc9e4c3232cb307a860eb8310aacfe5447e44) ([#680](https://github.com/capawesome-team/capacitor-plugins/pull/680)): feat: add `autoUpdateStrategy` configuration option

- [`7dfd6d7305ceae7a9617dd76a77a4546e3659780`](https://github.com/capawesome-team/capacitor-plugins/commit/7dfd6d7305ceae7a9617dd76a77a4546e3659780) ([#685](https://github.com/capawesome-team/capacitor-plugins/pull/685)): feat: add `autoBlockRolledBackBundles` configuration option

### Patch Changes

- [`0c234a38800fd9875d65bc2cd64765296bcf2eee`](https://github.com/capawesome-team/capacitor-plugins/commit/0c234a38800fd9875d65bc2cd64765296bcf2eee) ([#656](https://github.com/capawesome-team/capacitor-plugins/pull/656)): fix: `fetchLatestBundle` and `sync` throw error if `appId` is unset

- [`2d7a2d2c6a796b6b8a169eeb338ceb2c5ee6fcdf`](https://github.com/capawesome-team/capacitor-plugins/commit/2d7a2d2c6a796b6b8a169eeb338ceb2c5ee6fcdf) ([#683](https://github.com/capawesome-team/capacitor-plugins/pull/683)): fix(ios): improve header parsing for checksum and signature responses

- [`d594b9e8b3d740691051e0555e185811215e54ca`](https://github.com/capawesome-team/capacitor-plugins/commit/d594b9e8b3d740691051e0555e185811215e54ca) ([#682](https://github.com/capawesome-team/capacitor-plugins/pull/682)): fix(android): prevent empty next server path

## 7.2.2

### Patch Changes

- [`c5813eeb9b05829dca1407baba4d1d73a514169d`](https://github.com/capawesome-team/capacitor-plugins/commit/c5813eeb9b05829dca1407baba4d1d73a514169d) ([#607](https://github.com/capawesome-team/capacitor-plugins/pull/607)): fix(ios): bundle file download fails for empty files

- [`f6929c2b4b0e84116f3f6207c9d5e1f56a295c8c`](https://github.com/capawesome-team/capacitor-plugins/commit/f6929c2b4b0e84116f3f6207c9d5e1f56a295c8c): fix: send correct plugin version to Capawesome Cloud

## 7.2.1

### Patch Changes

- [`66f4cb8a2f76582c8d8bda8df356800232d7c018`](https://github.com/capawesome-team/capacitor-plugins/commit/66f4cb8a2f76582c8d8bda8df356800232d7c018) ([#557](https://github.com/capawesome-team/capacitor-plugins/pull/557)): fix: missing bundle files in the asset folder are now downloaded

## 7.2.0

### Minor Changes

- [`2c5d6ab30e8f95b4cc0a69814539aff8ee530805`](https://github.com/capawesome-team/capacitor-plugins/commit/2c5d6ab30e8f95b4cc0a69814539aff8ee530805): feat: add `removeAllListeners()` method

## 7.1.1

### Patch Changes

- [`1bce8e114fdeffc0160c49e0e4da591fdc61d7d1`](https://github.com/capawesome-team/capacitor-plugins/commit/1bce8e114fdeffc0160c49e0e4da591fdc61d7d1) ([#454](https://github.com/capawesome-team/capacitor-plugins/pull/454)): chore(ios): allow all versions of Alamofire up to the next major release

## 7.1.0

### Minor Changes

- [`083233300c173475340874f00ba19afd0f72eb8a`](https://github.com/capawesome-team/capacitor-plugins/commit/083233300c173475340874f00ba19afd0f72eb8a) ([#435](https://github.com/capawesome-team/capacitor-plugins/pull/435)): feat: support code signing for self-hosted bundles

## 7.0.0

### Major Changes

- [`a8a9e276492df2176b327c6eedae5325ea0442ea`](https://github.com/capawesome-team/capacitor-plugins/commit/a8a9e276492df2176b327c6eedae5325ea0442ea) ([#402](https://github.com/capawesome-team/capacitor-plugins/pull/402)): feat: update to Capacitor 7

- [`48f35a31bdcddd8a861fe1c28c991d67ce4cf986`](https://github.com/capawesome-team/capacitor-plugins/commit/48f35a31bdcddd8a861fe1c28c991d67ce4cf986): refactor: disable automatic rollbacks by default (see `BREAKING.md`)

- [`56367d5e0deec242e0502bdeb9ea0fdae5947cc7`](https://github.com/capawesome-team/capacitor-plugins/commit/56367d5e0deec242e0502bdeb9ea0fdae5947cc7) ([#242](https://github.com/capawesome-team/capacitor-plugins/pull/242)): feat: implement return type `ReadyResult`

- [`80487793c0f452339289ac11f310e26d63e3abc6`](https://github.com/capawesome-team/capacitor-plugins/commit/80487793c0f452339289ac11f310e26d63e3abc6) ([#390](https://github.com/capawesome-team/capacitor-plugins/pull/390)): refactor: remove deprecated code (see `BREAKING.md`)

- [`f90c1b92e6d371801b36fb36e0c0a9123343afd7`](https://github.com/capawesome-team/capacitor-plugins/commit/f90c1b92e6d371801b36fb36e0c0a9123343afd7) ([#404](https://github.com/capawesome-team/capacitor-plugins/pull/404)): refactor: remove the `enabled` and `resetOnUpdate` configuration options

### Minor Changes

- [`0dc14929935941bf71e1871d8ad7af027cff3fee`](https://github.com/capawesome-team/capacitor-plugins/commit/0dc14929935941bf71e1871d8ad7af027cff3fee): feat: add `serverDomain` configuration option

- [`fdbcd817f6ab89525149685045f6ea7b78606b45`](https://github.com/capawesome-team/capacitor-plugins/commit/fdbcd817f6ab89525149685045f6ea7b78606b45) ([#382](https://github.com/capawesome-team/capacitor-plugins/pull/382)): feat: add SPM support

- [`e5258d03572e5c732de5eadc788a17b9a1b6ec3e`](https://github.com/capawesome-team/capacitor-plugins/commit/e5258d03572e5c732de5eadc788a17b9a1b6ec3e) ([#383](https://github.com/capawesome-team/capacitor-plugins/pull/383)): feat: add `customProperties` property to `FetchLatestBundleResult`

- [`c9156f7a3331a4c4db4152d7c9abe4311d4a8d05`](https://github.com/capawesome-team/capacitor-plugins/commit/c9156f7a3331a4c4db4152d7c9abe4311d4a8d05) ([#399](https://github.com/capawesome-team/capacitor-plugins/pull/399)): feat: add `downloadBundleProgress` listener

## 6.7.1

### Patch Changes

- [`fac67aa`](https://github.com/capawesome-team/capacitor-plugins/commit/fac67aa8c0d16c36716428b28853cded892453d2): fix: set correct plugin version

## 6.7.0

### Minor Changes

- [`a23b782`](https://github.com/capawesome-team/capacitor-plugins/commit/a23b782d5163fb205bb53f8ebad91c792dfa15ce) ([#368](https://github.com/capawesome-team/capacitor-plugins/pull/368)): feat: add `artifactType` property to `FetchLatestBundleResult`

* [`233889d`](https://github.com/capawesome-team/capacitor-plugins/commit/233889da605192870a0110ce60a402445e5dbc54) ([#364](https://github.com/capawesome-team/capacitor-plugins/pull/364)): feat: add `getCurrentBundle()` and `getNextBundle()` methods

- [`cdc1fdb`](https://github.com/capawesome-team/capacitor-plugins/commit/cdc1fdb00b10c2d3ff263d9de7922e0d387dc9df) ([#361](https://github.com/capawesome-team/capacitor-plugins/pull/361)): feat: add `channel` option to `sync()` and `fetchLatestBundle()` methods

* [`f7b45ac`](https://github.com/capawesome-team/capacitor-plugins/commit/f7b45ac8a8449acd9d3fac9c8853137317708144) ([#363](https://github.com/capawesome-team/capacitor-plugins/pull/363)): feat: add `downloadUrl` property to `FetchLatestBundleResult`

- [`685e0c6`](https://github.com/capawesome-team/capacitor-plugins/commit/685e0c61ae064ab5953c30e6f7281d28865e1884) ([#367](https://github.com/capawesome-team/capacitor-plugins/pull/367)): feat: add `setNextBundle()` method

### Patch Changes

- [`e58efa3`](https://github.com/capawesome-team/capacitor-plugins/commit/e58efa3be0e3fa6fec787208c4c18cdf2cd989ad): fix(ios): some plugin calls were resolved too early

## 6.6.0

### Minor Changes

- [`0f4f2fa`](https://github.com/capawesome-team/capacitor-plugins/commit/0f4f2fa40318ad82e14b5bf14f7dd70eec7bbe93) ([#311](https://github.com/capawesome-team/capacitor-plugins/pull/311)): feat: add `fetchLatestBundle()` method

* [`626a01d`](https://github.com/capawesome-team/capacitor-plugins/commit/626a01db4d6c6698c3069a9c2f65465545ae8400) ([#315](https://github.com/capawesome-team/capacitor-plugins/pull/315)): feat: add `artifactType` option to `downloadBundle(...)` method

## 6.5.0

### Minor Changes

- [`afc536c`](https://github.com/capawesome-team/capacitor-plugins/commit/afc536cd4f3b829aa4dc8f68b0b3b5a30abcbbbe) ([#305](https://github.com/capawesome-team/capacitor-plugins/pull/305)): feat: support delta updates

## 6.4.2

### Patch Changes

- [`de9144e`](https://github.com/capawesome-team/capacitor-plugins/commit/de9144eee298e9e80535ebd30086391aad47fc68): fix(android): return `null` if no channel is set

## 6.4.1

### Patch Changes

- [`f2c5a79`](https://github.com/capawesome-team/capacitor-plugins/commit/f2c5a79c41baded4bb5be3939bebde9a72e37ce7) ([#283](https://github.com/capawesome-team/capacitor-plugins/pull/283)): fix: perform a reset when the current bundle is deleted

## 6.4.0

### Minor Changes

- [`4e4fcc0`](https://github.com/capawesome-team/capacitor-plugins/commit/4e4fcc0515f5b55280755766056c86eb2a7442a1) ([#277](https://github.com/capawesome-team/capacitor-plugins/pull/277)): feat: add configuration option `httpTimeout`

### Patch Changes

- [`f4df3ff`](https://github.com/capawesome-team/capacitor-plugins/commit/f4df3ffec7b9a18271be8e0596b8f864de127eff) ([#275](https://github.com/capawesome-team/capacitor-plugins/pull/275)): fix: throw an error if the sync is already in progress

* [`375c857`](https://github.com/capawesome-team/capacitor-plugins/commit/375c8574cf09a7053e35408177eb8b340a648e42) ([#279](https://github.com/capawesome-team/capacitor-plugins/pull/279)): fix: throw error if a http timeout occurs

## 6.3.0

### Minor Changes

- [`826955b`](https://github.com/capawesome-team/capacitor-plugins/commit/826955b5bd40bb17154b4182689ef1216402e2a2) ([#248](https://github.com/capawesome-team/capacitor-plugins/pull/248)): feat: add `defaultChannel` configuration option

### Patch Changes

- [`83f3f7f`](https://github.com/capawesome-team/capacitor-plugins/commit/83f3f7f3ff314a1c69f5280848262bfdb5afbd2d) ([#253](https://github.com/capawesome-team/capacitor-plugins/pull/253)): fix(ios): update possibly failed if more than one `index.html` file exists

## 6.2.0

### Minor Changes

- [`370095c`](https://github.com/capawesome-team/capacitor-plugins/commit/370095c63a28a2901efad611a74bb880d9c6bdc0) ([#232](https://github.com/capawesome-team/capacitor-plugins/pull/232)): feat: add `location` configuration option

## 6.1.0

### Minor Changes

- [`a4fe04d`](https://github.com/capawesome-team/capacitor-plugins/commit/a4fe04d8f225f892fc8da88816acf9cd41ff4acc) ([#229](https://github.com/capawesome-team/capacitor-plugins/pull/229)): feat: add support for checksum verification

* [`a4b1a06`](https://github.com/capawesome-team/capacitor-plugins/commit/a4b1a060eebe446427ed9ea5a600a271fdc6acfa) ([#231](https://github.com/capawesome-team/capacitor-plugins/pull/231)): feat: add support for signature verification

## 6.0.8

### Patch Changes

- [`bb4ba6d`](https://github.com/capawesome-team/capacitor-plugins/commit/bb4ba6df4631c2f903a6d9c65ec78c4477cc14ab): chore(ios): print sync response error message

* [`175ff86`](https://github.com/capawesome-team/capacitor-plugins/commit/175ff8620ff20f4cf04b291e11c826ad486c4b10) ([#216](https://github.com/capawesome-team/capacitor-plugins/pull/216)): fix: `reset()` followed by `reload()` did not load the built-in bundle

- [`6a92e93`](https://github.com/capawesome-team/capacitor-plugins/commit/6a92e93d98a23168ffd0a394b776c30aa42e7dbc) ([#218](https://github.com/capawesome-team/capacitor-plugins/pull/218)): chore: print debug url on sync

## 6.0.7

### Patch Changes

- [`6d44185`](https://github.com/capawesome-team/capacitor-plugins/commit/6d441858266e1dfc5e3e2606a0e71b30540a9742): fix(ios): bundle was reset after restarting the app

## 6.0.6

### Patch Changes

- [`b0a6473`](https://github.com/capawesome-team/capacitor-plugins/commit/b0a647325380973351512a9dae00db96f2fe4c16) ([#188](https://github.com/capawesome-team/capacitor-plugins/pull/188)): fix(ios): improve unzip performance

* [`843900b`](https://github.com/capawesome-team/capacitor-plugins/commit/843900bfbab3ec89f2289d0399e7bef1cba4a632) ([#189](https://github.com/capawesome-team/capacitor-plugins/pull/189)): fix: `setBundle` is not resolved

## 6.0.5

### Patch Changes

- [`a215553`](https://github.com/capawesome-team/capacitor-plugins/commit/a215553180d3c96b6d58cc3cecd537be4d0c6349) ([#183](https://github.com/capawesome-team/capacitor-plugins/pull/183)): fix(android): create bundles directory if it does not exist

## 6.0.4

### Patch Changes

- [`b4eaec8`](https://github.com/capawesome-team/capacitor-plugins/commit/b4eaec8b244b2df54f0b8a48eb6c7179f64c19dc): fix: convert the device id to lower case

* [`c0e84c2`](https://github.com/capawesome-team/capacitor-plugins/commit/c0e84c2461f6857907797b071c579dccfdd332ce) ([#172](https://github.com/capawesome-team/capacitor-plugins/pull/172)): fix(ios): use `identifierForVendor` to get a device id
