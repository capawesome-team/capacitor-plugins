# Changelog

## 9.0.1

### Patch Changes

- [`9aeba3ce79b095dc675c14e325a85c4bcb26a92f`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/9aeba3ce79b095dc675c14e325a85c4bcb26a92f) ([#864](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/864)): fix(ios): reactivate the audio session in `resumeRecording()`

## 9.0.0

### Major Changes

- [`4c62d067b8a88647bf0e814764a7dcf65d989c4d`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/4c62d067b8a88647bf0e814764a7dcf65d989c4d) ([#744](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/744)): refactor(ios)!: set the default value of `autoResumeAfterInterruption` to `true` (see `BREAKING.md`)

- [`cc1a3167b8c1793aa730a227b42d23edd0311306`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/cc1a3167b8c1793aa730a227b42d23edd0311306) ([#737](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/737)): fix(ios)!: keep the recording paused without an event when the automatic resume fails

- [`cc1a3167b8c1793aa730a227b42d23edd0311306`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/cc1a3167b8c1793aa730a227b42d23edd0311306) ([#737](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/737)): fix!: rename `duration` to `durationMs` and return milliseconds on iOS

- [`cc1a3167b8c1793aa730a227b42d23edd0311306`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/cc1a3167b8c1793aa730a227b42d23edd0311306) ([#737](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/737)): fix!: rename the `recordingError` event to `recordingFailed` and cancel the recording on every platform when it fails

- [`cc1a3167b8c1793aa730a227b42d23edd0311306`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/cc1a3167b8c1793aa730a227b42d23edd0311306) ([#737](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/737)): fix(ios)!: do not emit `recordingStopped` when the recording is cancelled

- [`414b492d83653d3fd614f9f66735f610b866edf5`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/414b492d83653d3fd614f9f66735f610b866edf5) ([#738](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/738)): feat!: update to Capacitor 9 (see `BREAKING.md`)

- [`13be6e91a27145d495ac1ac3284570e279bdc246`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/13be6e91a27145d495ac1ac3284570e279bdc246) ([#780](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/780)): fix!: use the right error code for unavailable and unimplemented methods (see `BREAKING.md`)

### Minor Changes

- [`25a3d415e69fde8311dffbf97dd4c669d9bf392c`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/25a3d415e69fde8311dffbf97dd4c669d9bf392c) ([#736](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/736)): feat: add `durationLimitMs` option to `startRecording(...)`

- [`25a3d415e69fde8311dffbf97dd4c669d9bf392c`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/25a3d415e69fde8311dffbf97dd4c669d9bf392c) ([#736](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/736)): feat: emit `recordingResumed` on Android and Web

### Patch Changes

- [`109a2d2948eddf567d01472bf8cb84e83c16eff7`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/109a2d2948eddf567d01472bf8cb84e83c16eff7) ([#730](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/730)): refactor(android): ship the ProGuard rules with the plugin

- [`109a2d2948eddf567d01472bf8cb84e83c16eff7`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/109a2d2948eddf567d01472bf8cb84e83c16eff7) ([#730](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/730)): chore: update the `LICENSE` file

## 8.2.5

### Patch Changes

- [`621537d11b4b29fcfbec9ddb3be0bc05f9dbde01`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/621537d11b4b29fcfbec9ddb3be0bc05f9dbde01) ([#588](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/588)): fix(android): log instead of throw when stopping the recording fails on destroy

- [`621537d11b4b29fcfbec9ddb3be0bc05f9dbde01`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/621537d11b4b29fcfbec9ddb3be0bc05f9dbde01) ([#588](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/588)): fix(android): do not request the `recordAudio` permission in `getRecordingStatus()`

- [`621537d11b4b29fcfbec9ddb3be0bc05f9dbde01`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/621537d11b4b29fcfbec9ddb3be0bc05f9dbde01) ([#588](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/588)): fix(android): release the `MediaRecorder` and delete the output file when `startRecording(...)` or `stopRecording()` fails

- [`621537d11b4b29fcfbec9ddb3be0bc05f9dbde01`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/621537d11b4b29fcfbec9ddb3be0bc05f9dbde01) ([#588](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/588)): fix(ios): do not emit `recordingPaused` again when the recording is already paused

- [`621537d11b4b29fcfbec9ddb3be0bc05f9dbde01`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/621537d11b4b29fcfbec9ddb3be0bc05f9dbde01) ([#588](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/588)): fix(ios): reject `pauseRecording()` when no recording is active and always settle `stopRecording()`

- [`621537d11b4b29fcfbec9ddb3be0bc05f9dbde01`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/621537d11b4b29fcfbec9ddb3be0bc05f9dbde01) ([#588](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/588)): fix: percent-decode the `uri` option of `startRecording(...)`

## 8.2.4

### Patch Changes

- [`d31e7c2b33eeabfaf0635b84b39d069c549bf50c`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/d31e7c2b33eeabfaf0635b84b39d069c549bf50c) ([#555](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/555)): fix(ios): remove the SPM test target that made the published package unresolvable by SwiftPM

## 8.2.3

### Patch Changes

- [`a928b095cd5732d4dc4257b89ffe02139b9c1bcc`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/a928b095cd5732d4dc4257b89ffe02139b9c1bcc) ([#474](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/474)): fix(ios): reject `resumeRecording(...)` if iOS `record()` returns `false`

## 8.2.2

### Patch Changes

- [`0a961b98e3933ffaa9c216bf7a4722bf79fd24a7`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/0a961b98e3933ffaa9c216bf7a4722bf79fd24a7) ([#459](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/459)): fix(ios): reject `startRecording(...)` if iOS `record()` returns `false`

## 8.2.1

### Patch Changes

- [`ae6d88433783c1fdabce08a841078bd4420ea906`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/ae6d88433783c1fdabce08a841078bd4420ea906) ([#434](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/434)): chore: declare package license

- [`cc425a124a9ae2967f9e7a564f1fbfd450dd6464`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/cc425a124a9ae2967f9e7a564f1fbfd450dd6464) ([#455](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/455)): chore: replace LICENSE with the new End User License Agreement (EULA). See https://capawesome.io/legal/eula/ for the current version.

## 8.2.0

### Minor Changes

- [`9435c1a90e1616a1e9f36df469712f7ea61064a0`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/9435c1a90e1616a1e9f36df469712f7ea61064a0) ([#448](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/448)): feat(ios): add `autoResumeAfterInterruption` option to `startRecording(...)` and `recordingResumed` event

## 8.1.0

### Minor Changes

- [`a69866e4ca49dab710e93641d4ed7d7b85cc3e7c`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/a69866e4ca49dab710e93641d4ed7d7b85cc3e7c) ([#439](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/439)): feat: add `uri` option to `startRecording(...)`

## 8.0.1

### Patch Changes

- [`ae03cf50eb66ad15f91d922443cfb4e9c071ed8f`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/ae03cf50eb66ad15f91d922443cfb4e9c071ed8f) ([#406](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/406)): fix(android): AGP 9.0 no longer supports `proguard-android.txt`

## 8.0.0

### Major Changes

- [`4438ee93102f40e80b8466e047c424239f066a3a`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/4438ee93102f40e80b8466e047c424239f066a3a) ([#338](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/338)): refactor(ios)!: set default value of `audioSessionMode` in the `StartRecordingOptions` interface to `AudioSessionMode.Default`

- [`9b4b5a5f34bc17e87543f3ee24ec38c1a6df344d`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/9b4b5a5f34bc17e87543f3ee24ec38c1a6df344d) ([#353](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/353)): feat!: update to Capacitor 8 (see `BREAKING.md`)

- [`968064d3ca529d7094aecd28ed56ccfcd1e7ee85`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/968064d3ca529d7094aecd28ed56ccfcd1e7ee85): fix!: throw correct error code (see `BREAKING.md`)

### Patch Changes

- [`d402dd89338610c8c6decd72473ac09aa2a6010a`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/d402dd89338610c8c6decd72473ac09aa2a6010a) ([#339](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/339)): fix(android): stop recording on destroy

## 7.5.0

### Minor Changes

- [`0f7284f63e343cd5390216603d6fdd2968cd533d`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/0f7284f63e343cd5390216603d6fdd2968cd533d) ([#270](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/270)): feat(ios): add `audioSessionCategoryOptions` to `StartRecordingOptions`

## 7.4.0

### Minor Changes

- [`eeb5e5d13dbebb5b26d8964eb215b413b2eedb84`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/eeb5e5d13dbebb5b26d8964eb215b413b2eedb84) ([#243](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/243)): feat(ios): add `audioSessionMode` property

## 7.3.2

### Patch Changes

- [`cd337f11490c4463ed77a93a0abd7c92a0a776d7`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/cd337f11490c4463ed77a93a0abd7c92a0a776d7): fix: `options` parameter in `startRecording` method is now optional

## 7.3.1

### Patch Changes

- [`a91c9b18d1e4dbb54b79bc70de1ae652864442a0`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/a91c9b18d1e4dbb54b79bc70de1ae652864442a0): fix: `options` parameter in `startRecording` method is now optional

## 7.3.0

### Minor Changes

- [`4972c2f85d305836804eea23f2342e7bbd287aa5`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/4972c2f85d305836804eea23f2342e7bbd287aa5) ([#194](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/194)): feat(android): automatically apply certain permission elements in app manifest

### Patch Changes

- [`e304408abd4dba89d111475794483bea2ab68c62`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/e304408abd4dba89d111475794483bea2ab68c62) ([#167](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/167)): fix(ios): reject plugin call if privacy descriptions are missing

- [`a14dddad070e929c5700ccef3a3015c70d775d66`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/a14dddad070e929c5700ccef3a3015c70d775d66) ([#196](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/196)): fix(ios): gracefully handle audio session activation errors

## 7.2.0

### Minor Changes

- [`85e73689fa22d15e04c242dc512801b22a4465b0`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/85e73689fa22d15e04c242dc512801b22a4465b0) ([#175](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/175)): feat: add `bitRate` option to `StartRecordingOptions`

## 7.1.0

### Minor Changes

- [`b89118918c27c291e6ffee8165c79c2ed702ed73`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/b89118918c27c291e6ffee8165c79c2ed702ed73) ([#140](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/140)): feat: add `duration` property to `StopRecordingResult` and `RecordingStoppedEvent`

- [`da40ee0a556db922e42835fc9c9b8a60f2abf477`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/da40ee0a556db922e42835fc9c9b8a60f2abf477) ([#138](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/138)): feat: add sample rate option

- [`0ec9dc296108ff523ebbb1129fa4adbc8ef789bb`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/0ec9dc296108ff523ebbb1129fa4adbc8ef789bb) ([#142](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/142)): feat: add `recordingPaused` event listener

## 7.0.0

### Major Changes

- [`a668f8abb74257540cd4d20dd5680cab3c977df7`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/a668f8abb74257540cd4d20dd5680cab3c977df7) ([#104](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/104)): Initial release 🎉
