# Changelog

## 9.1.0

### Minor Changes

- [`1ddbef2bcf406ebf666d25f40e818ab459a5cfbd`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/1ddbef2bcf406ebf666d25f40e818ab459a5cfbd) ([#852](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/852)): feat: add `preloadVoice(...)` method

## 9.0.0

### Major Changes

- [`414b492d83653d3fd614f9f66735f610b866edf5`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/414b492d83653d3fd614f9f66735f610b866edf5) ([#738](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/738)): feat!: update to Capacitor 9 (see `BREAKING.md`)

- [`13be6e91a27145d495ac1ac3284570e279bdc246`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/13be6e91a27145d495ac1ac3284570e279bdc246) ([#780](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/780)): fix!: use the right error code for unavailable and unimplemented methods (see `BREAKING.md`)

### Patch Changes

- [`109a2d2948eddf567d01472bf8cb84e83c16eff7`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/109a2d2948eddf567d01472bf8cb84e83c16eff7) ([#730](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/730)): refactor(android): ship the ProGuard rules with the plugin

- [`ea281259bd43a670060cf871510dec394526f834`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/ea281259bd43a670060cf871510dec394526f834) ([#774](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/774)): docs: correct the platforms in the method descriptions

- [`1fb8afb8295ffc6a889a188dba435fa9b3a21c84`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/1fb8afb8295ffc6a889a188dba435fa9b3a21c84) ([#833](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/833)): fix(android): deliver the events after the activity is created again and stop the engine when the activity is destroyed

- [`343fb4c3cf7b33d9e6d8174cfb9a044468c3e365`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/343fb4c3cf7b33d9e6d8174cfb9a044468c3e365) ([#836](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/836)): fix(android): no longer log an exception for every word during `synthesizeToFile(...)`

- [`e669bfb31217c4c125477c20af2ffa5445c45694`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/e669bfb31217c4c125477c20af2ffa5445c45694) ([#831](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/831)): fix(android): initialize the engine in `isAvailable()` so the first call returns the right result

- [`e669bfb31217c4c125477c20af2ffa5445c45694`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/e669bfb31217c4c125477c20af2ffa5445c45694) ([#831](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/831)): fix(android): declare the text to speech service intent in the manifest so the engine is visible to the app

- [`e669bfb31217c4c125477c20af2ffa5445c45694`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/e669bfb31217c4c125477c20af2ffa5445c45694) ([#831](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/831)): fix(android): start the engine again on the next call after a failed initialization

- [`e669bfb31217c4c125477c20af2ffa5445c45694`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/e669bfb31217c4c125477c20af2ffa5445c45694) ([#831](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/831)): fix(android): let a call wait for a running initialization instead of rejecting it

- [`109a2d2948eddf567d01472bf8cb84e83c16eff7`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/109a2d2948eddf567d01472bf8cb84e83c16eff7) ([#730](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/730)): chore: update the `LICENSE` file

## 8.0.6

### Patch Changes

- [`4c3751c6eefccca4795f1b5f5e9da096c2675052`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/4c3751c6eefccca4795f1b5f5e9da096c2675052) ([#688](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/688)): fix(ios): keep the audio session active when `speak(...)` flushes a running utterance and restore the app's own session state afterwards

- [`4c3751c6eefccca4795f1b5f5e9da096c2675052`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/4c3751c6eefccca4795f1b5f5e9da096c2675052) ([#688](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/688)): fix(ios): release the audio session when `synthesizeToFile(...)` flushes pending utterances

## 8.0.5

### Patch Changes

- [`d31e7c2b33eeabfaf0635b84b39d069c549bf50c`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/d31e7c2b33eeabfaf0635b84b39d069c549bf50c) ([#555](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/555)): fix(ios): remove the SPM test target that made the published package unresolvable by SwiftPM

## 8.0.4

### Patch Changes

- [`6546cdb3bf791eb0be02e075b540537ad54e2977`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/6546cdb3bf791eb0be02e075b540537ad54e2977): fix(android): `isAvailable()` and `isSpeaking()` now resolve with their result instead of `undefined`

- [`3ed0fd23c4f3e73854103ed439a1143ec1f7ed4a`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/3ed0fd23c4f3e73854103ed439a1143ec1f7ed4a) ([#545](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/545)): fix(ios): only apply the `duckOthers` audio session category option for categories that support it (`PLAYBACK`, `PLAY_AND_RECORD`, `MULTI_ROUTE`)

- [`3ed0fd23c4f3e73854103ed439a1143ec1f7ed4a`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/3ed0fd23c4f3e73854103ed439a1143ec1f7ed4a) ([#545](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/545)): fix(ios): audio from other apps now resumes after speech ends instead of remaining stopped

## 8.0.3

### Patch Changes

- [`8af0d3ac6802dd6bf29b2d5a42a147174e9ca102`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/8af0d3ac6802dd6bf29b2d5a42a147174e9ca102) ([#517](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/517)): fix(ios): restoring the audio session no longer blocks the main thread when an utterance finishes or is cancelled

## 8.0.2

### Patch Changes

- [`ae6d88433783c1fdabce08a841078bd4420ea906`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/ae6d88433783c1fdabce08a841078bd4420ea906) ([#434](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/434)): chore: declare package license

- [`cc425a124a9ae2967f9e7a564f1fbfd450dd6464`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/cc425a124a9ae2967f9e7a564f1fbfd450dd6464) ([#455](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/455)): chore: replace LICENSE with the new End User License Agreement (EULA). See https://capawesome.io/legal/eula/ for the current version.

## 8.0.1

### Patch Changes

- [`ae03cf50eb66ad15f91d922443cfb4e9c071ed8f`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/ae03cf50eb66ad15f91d922443cfb4e9c071ed8f) ([#406](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/406)): fix(android): AGP 9.0 no longer supports `proguard-android.txt`

## 8.0.0

### Major Changes

- [`9b4b5a5f34bc17e87543f3ee24ec38c1a6df344d`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/9b4b5a5f34bc17e87543f3ee24ec38c1a6df344d) ([#353](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/353)): feat!: update to Capacitor 8 (see `BREAKING.md`)

### Minor Changes

- [`e042a6f5a8b705cce5b32ab6432bd252054abed5`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/e042a6f5a8b705cce5b32ab6432bd252054abed5) ([#356](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/356)): feat(ios): add `audioSessionCategory` option to `SpeakOptions` interface

## 7.3.0

### Minor Changes

- [`84870a79b0e6e03626b5e98dd0be4903a6546864`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/84870a79b0e6e03626b5e98dd0be4903a6546864) ([#272](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/272)): feat: automatically initialize the plugin on first call

## 7.2.0

### Minor Changes

- [`609ed6afd6d6f850b793499def6398f8dffa1c08`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/609ed6afd6d6f850b793499def6398f8dffa1c08) ([#253](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/253)): feat: implement `pause` and `resume` methods

## 7.1.2

### Patch Changes

- [`a14dddad070e929c5700ccef3a3015c70d775d66`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/a14dddad070e929c5700ccef3a3015c70d775d66) ([#196](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/196)): fix(ios): gracefully handle audio session activation errors

## 7.1.1

### Patch Changes

- [`06ea44f774ba466c4ac07c0458ebd056a4a8cc13`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/06ea44f774ba466c4ac07c0458ebd056a4a8cc13): fix(ios): activate audio session before speaking

## 7.1.0

### Minor Changes

- [`a9dcc8c37e720eb2cbee34e6e4cca7d39aba0073`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/a9dcc8c37e720eb2cbee34e6e4cca7d39aba0073) ([#55](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/55)): feat: add `synthesizeToFile(...)` method

### Patch Changes

- [`a9dcc8c37e720eb2cbee34e6e4cca7d39aba0073`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/a9dcc8c37e720eb2cbee34e6e4cca7d39aba0073) ([#55](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/55)): fix(android): the `speak(...)` method now throws an error if the call has failed

- [`a9dcc8c37e720eb2cbee34e6e4cca7d39aba0073`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/a9dcc8c37e720eb2cbee34e6e4cca7d39aba0073) ([#55](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/55)): fix(ios): `queueStrategy` property was ignored

## 7.0.1

### Patch Changes

- [`9c89d10bccaf946a1a19e859e642c6c1d2eb09bf`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/9c89d10bccaf946a1a19e859e642c6c1d2eb09bf) ([#56](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/56)): fix: set correct target paths for SPM support

## 7.0.0

### Major Changes

- [`41f632a3dd08dd520724b0266971b63928f034f0`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/41f632a3dd08dd520724b0266971b63928f034f0) ([#53](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/53)): feat: update to Capacitor 7

### Minor Changes

- [`071c0357b8e944aa6487b963eea7ab325db88b95`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/071c0357b8e944aa6487b963eea7ab325db88b95) ([#49](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/49)): feat: add SPM support

## 6.0.0

### Major Changes

- [`6c2e33b`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/6c2e33bae9f1e78b4a0570542adc8659fa3ad152) ([#38](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/38)): Initial release 🚀
