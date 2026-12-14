# Changelog

## 0.2.0

### Minor Changes

- [`b4eed20062cea5c719f907cc3da60f69b30c3fc8`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/b4eed20062cea5c719f907cc3da60f69b30c3fc8) ([#758](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/758)): refactor(android)!: no longer read the Gradle version variables of the native SDKs (see `BREAKING.md`)

- [`414b492d83653d3fd614f9f66735f610b866edf5`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/414b492d83653d3fd614f9f66735f610b866edf5) ([#738](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/738)): feat!: update to Capacitor 9 (see `BREAKING.md`)

- [`43839a0e950ce1a1c46ef4da2e28bd5594a26d63`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/43839a0e950ce1a1c46ef4da2e28bd5594a26d63) ([#741](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/741)): refactor!: no longer repeat the error code in `error.data` (see `BREAKING.md`)

- [`cebac2f6f65ecd140e86a80bc79c896066593ded`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/cebac2f6f65ecd140e86a80bc79c896066593ded) ([#759](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/759)): feat(ios)!: remove CocoaPods support and change how the in-app browser handles redirect URLs (see `BREAKING.md`)

- [`d48fa769cbd8dda48b7b42efe2e063ee46a5dbaa`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/d48fa769cbd8dda48b7b42efe2e063ee46a5dbaa) ([#767](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/767)): feat!: require the `postLogoutRedirectUrl` option in `logout(...)` (see `BREAKING.md`)

### Patch Changes

- [`109a2d2948eddf567d01472bf8cb84e83c16eff7`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/109a2d2948eddf567d01472bf8cb84e83c16eff7) ([#730](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/730)): refactor(android): ship the ProGuard rules with the plugin

- [`13be6e91a27145d495ac1ac3284570e279bdc246`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/13be6e91a27145d495ac1ac3284570e279bdc246) ([#780](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/780)): refactor: use one message for each of the `UNAVAILABLE` and `UNIMPLEMENTED` errors

- [`109a2d2948eddf567d01472bf8cb84e83c16eff7`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/109a2d2948eddf567d01472bf8cb84e83c16eff7) ([#730](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/730)): chore: update the `LICENSE` file

## 0.1.15

### Patch Changes

- [`89673029013c5a713f38a9c4a4659eb137bdc82d`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/89673029013c5a713f38a9c4a4659eb137bdc82d) ([#725](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/725)): fix(ios): `login(...)` and `logout(...)` no longer reject with `Unable to open Safari.` in the `EXTERNAL` browser mode when the browser opens

## 0.1.14

### Patch Changes

- [`94763e9aaf1121abc16770780fc8693da0b77327`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/94763e9aaf1121abc16770780fc8693da0b77327) ([#717](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/717)): fix(web): report `INVALID_ID_TOKEN` instead of `UNIMPLEMENTED` for an ID token without a payload part

- [`94763e9aaf1121abc16770780fc8693da0b77327`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/94763e9aaf1121abc16770780fc8693da0b77327) ([#717](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/717)): fix: set the error code on `error.code`, not only on `error.data.code`

## 0.1.13

### Patch Changes

- [`df93c0829a0f4ca7bb6f34fe79cf14a8ff04f1bc`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/df93c0829a0f4ca7bb6f34fe79cf14a8ff04f1bc) ([#687](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/687)): feat(ios): add `additionalRedirectUrls` option to `login(...)` and `logout(...)` to accept the callback on a fallback URL

- [`df93c0829a0f4ca7bb6f34fe79cf14a8ff04f1bc`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/df93c0829a0f4ca7bb6f34fe79cf14a8ff04f1bc) ([#687](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/687)): feat(ios): add `browserMode` option to `login(...)` and `logout(...)` to open the page in the external browser

- [`df93c0829a0f4ca7bb6f34fe79cf14a8ff04f1bc`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/df93c0829a0f4ca7bb6f34fe79cf14a8ff04f1bc) ([#687](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/687)): fix(ios): reject a pending `login(...)` or `logout(...)` call with `USER_CANCELED` when a new one starts

- [`df93c0829a0f4ca7bb6f34fe79cf14a8ff04f1bc`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/df93c0829a0f4ca7bb6f34fe79cf14a8ff04f1bc) ([#687](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/687)): fix(ios): send the token request once the app is active and retry once after a lost connection

- [`df93c0829a0f4ca7bb6f34fe79cf14a8ff04f1bc`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/df93c0829a0f4ca7bb6f34fe79cf14a8ff04f1bc) ([#687](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/687)): feat(ios): accept the callback on a universal link

## 0.1.12

### Patch Changes

- [`aaf4d15ca43e6dd2fb549dea192e963a4c33098c`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/aaf4d15ca43e6dd2fb549dea192e963a4c33098c) ([#586](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/586)): fix(ios): `login()` and `logout()` now present the browser session on the main thread

## 0.1.11

### Patch Changes

- [`d31e7c2b33eeabfaf0635b84b39d069c549bf50c`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/d31e7c2b33eeabfaf0635b84b39d069c549bf50c) ([#555](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/555)): fix(ios): remove the SPM test target that made the published package unresolvable by SwiftPM

## 0.1.10

### Patch Changes

- [`2893c97753ebc7e829d11038c876234e73c8355b`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/2893c97753ebc7e829d11038c876234e73c8355b) ([#511](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/511)): fix(android): `login()` and `logout()` no longer block the main thread and the `AuthorizationService` is now disposed

- [`891802c1669e7b373e5284c423a2c4695cae7b69`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/891802c1669e7b373e5284c423a2c4695cae7b69) ([#510](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/510)): fix(android): crash when an option like `idToken` was passed as an empty string

- [`54acba6b13ec1a9149bdc1fae3d30400ab8583fd`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/54acba6b13ec1a9149bdc1fae3d30400ab8583fd) ([#507](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/507)): fix(android): endless loop in `login()` and `logout()` where the in-app browser was re-presented over and over

## 0.1.9

### Patch Changes

- [`ecc85ac59f28f3141febc23abf703e15f58f6166`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/ecc85ac59f28f3141febc23abf703e15f58f6166) ([#505](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/505)): fix(android): re-present the in-app browser in `login()` and `logout()` when the system destroys it, e.g. when the app is reopened via the launcher icon with `launchMode="singleTask"`, instead of rejecting with `USER_CANCELED`

## 0.1.8

### Patch Changes

- [`baa70310a031a90bf31e399fe0c14dc23eb8826c`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/baa70310a031a90bf31e399fe0c14dc23eb8826c) ([#489](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/489)): feat: add `additionalParameters` property to `LoginResult` to expose non-standard token endpoint response parameters

## 0.1.7

### Patch Changes

- [`fb0745053670f387be4119a988cb72725563f9bc`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/fb0745053670f387be4119a988cb72725563f9bc) ([#462](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/462)): fix(android): incorrect access token expiration date

## 0.1.6

### Patch Changes

- [`ae6d88433783c1fdabce08a841078bd4420ea906`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/ae6d88433783c1fdabce08a841078bd4420ea906) ([#434](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/434)): chore: declare package license

- [`cc425a124a9ae2967f9e7a564f1fbfd450dd6464`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/cc425a124a9ae2967f9e7a564f1fbfd450dd6464) ([#455](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/455)): chore: replace LICENSE with the new End User License Agreement (EULA). See https://capawesome.io/legal/eula/ for the current version.

## 0.1.5

### Patch Changes

- [`293be4b0c9fb4f28479849f5c93c69bbcaea0b75`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/293be4b0c9fb4f28479849f5c93c69bbcaea0b75) ([#447](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/447)): feat(ios): add `prefersEphemeralWebBrowserSession` option

## 0.1.4

### Patch Changes

- [`9384ad6f9af27dac62963e3fa3cd49bfd9ffeda2`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/9384ad6f9af27dac62963e3fa3cd49bfd9ffeda2) ([#442](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/442)): fix(ios): forward `prompt` and `loginHint` to the authorization request

- [`80a3f077ca1c9b34e54cf6d4d5cbdfbbca76c986`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/80a3f077ca1c9b34e54cf6d4d5cbdfbbca76c986) ([#444](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/444)): feat: add `uiLocales` option to `login()`

## 0.1.3

### Patch Changes

- [`e021420d2c356bbc020b4223a3eba9f6135ce1ef`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/e021420d2c356bbc020b4223a3eba9f6135ce1ef) ([#437](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/437)): fix(ios): resume AppAuth session on app URL open

## 0.1.2

### Patch Changes

- [`8d45870aef2ff7e06f613906ce8685ae6d14d20c`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/8d45870aef2ff7e06f613906ce8685ae6d14d20c) ([#416](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/416)): fix(android): enable PKCE

## 0.1.1

### Patch Changes

- [`ae03cf50eb66ad15f91d922443cfb4e9c071ed8f`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/ae03cf50eb66ad15f91d922443cfb4e9c071ed8f) ([#406](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/406)): fix(android): AGP 9.0 no longer supports `proguard-android.txt`

## 0.1.0

### Minor Changes

- [`dab25f07a569ed335c59e9bdb5729ca1fb63d153`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/dab25f07a569ed335c59e9bdb5729ca1fb63d153) ([#394](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/394)): Initial release 🎉
