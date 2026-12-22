# Changelog

## 9.0.1

### Patch Changes

- [`a082836efe3ca15c95e67e22796d3fa3ebfdb93c`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/a082836efe3ca15c95e67e22796d3fa3ebfdb93c) ([#859](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/859)): fix(android): return the languages from `getLanguages()` as `languages`, or reject instead of never returning. If you use a timeout with a fallback, also catch the error.

## 9.0.0

### Major Changes

- [`414b492d83653d3fd614f9f66735f610b866edf5`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/414b492d83653d3fd614f9f66735f610b866edf5) ([#738](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/738)): feat!: update to Capacitor 9 (see `BREAKING.md`)

- [`13be6e91a27145d495ac1ac3284570e279bdc246`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/13be6e91a27145d495ac1ac3284570e279bdc246) ([#780](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/780)): fix!: use the right error code for unavailable and unimplemented methods (see `BREAKING.md`)

### Patch Changes

- [`109a2d2948eddf567d01472bf8cb84e83c16eff7`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/109a2d2948eddf567d01472bf8cb84e83c16eff7) ([#730](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/730)): refactor(android): ship the ProGuard rules with the plugin

- [`109a2d2948eddf567d01472bf8cb84e83c16eff7`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/109a2d2948eddf567d01472bf8cb84e83c16eff7) ([#730](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/730)): chore: update the `LICENSE` file

## 8.1.4

### Patch Changes

- [`cb0c2454ba4b6e67992c44d35532bf94616204a2`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/cb0c2454ba4b6e67992c44d35532bf94616204a2) ([#682](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/682)): fix(ios): no longer duplicate text in `partialResult` and `result` when the recognizer revises earlier words

- [`cb0c2454ba4b6e67992c44d35532bf94616204a2`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/cb0c2454ba4b6e67992c44d35532bf94616204a2) ([#682](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/682)): fix(ios): a late result or error of a stopped session no longer leaks into the next session

- [`cb0c2454ba4b6e67992c44d35532bf94616204a2`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/cb0c2454ba4b6e67992c44d35532bf94616204a2) ([#682](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/682)): fix(ios): no longer end the session after the first finalized segment when `useSpeechTranscriber` is enabled

## 8.1.3

### Patch Changes

- [`c8757e23b52365b837c6fa4f15e01b14ab7c19e2`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/c8757e23b52365b837c6fa4f15e01b14ab7c19e2) ([#601](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/601)): fix(android): settle `requestPermissions(...)` when the `speechRecognition` permission or an empty array is requested

## 8.1.2

### Patch Changes

- [`d31e7c2b33eeabfaf0635b84b39d069c549bf50c`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/d31e7c2b33eeabfaf0635b84b39d069c549bf50c) ([#555](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/555)): fix(ios): remove the SPM test target that made the published package unresolvable by SwiftPM

## 8.1.1

### Patch Changes

- [`ae6d88433783c1fdabce08a841078bd4420ea906`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/ae6d88433783c1fdabce08a841078bd4420ea906) ([#434](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/434)): chore: declare package license

- [`cc425a124a9ae2967f9e7a564f1fbfd450dd6464`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/cc425a124a9ae2967f9e7a564f1fbfd450dd6464) ([#455](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/455)): chore: replace LICENSE with the new End User License Agreement (EULA). See https://capawesome.io/legal/eula/ for the current version.

## 8.1.0

### Minor Changes

- [`fdec9b60b4eca9bcf80729244107c5add52f125a`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/fdec9b60b4eca9bcf80729244107c5add52f125a): feat: add on-device recognition support

## 8.0.1

### Patch Changes

- [`ae03cf50eb66ad15f91d922443cfb4e9c071ed8f`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/ae03cf50eb66ad15f91d922443cfb4e9c071ed8f) ([#406](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/406)): fix(android): AGP 9.0 no longer supports `proguard-android.txt`

## 8.0.0

### Major Changes

- [`5f642068b30028f2deac88e964e0d922a0ea9af4`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/5f642068b30028f2deac88e964e0d922a0ea9af4) ([#346](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/346)): fix(ios)!: use `Locale.preferredLanguages` instead of `Locale.current` as default value for the `language` option

- [`9b4b5a5f34bc17e87543f3ee24ec38c1a6df344d`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/9b4b5a5f34bc17e87543f3ee24ec38c1a6df344d) ([#353](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/353)): feat!: update to Capacitor 8 (see `BREAKING.md`)

- [`c7dcda038111222a6b88deea142d3b3f8099bcbc`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/c7dcda038111222a6b88deea142d3b3f8099bcbc) ([#329](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/329)): feat!: automatically request necessary permissions on plugin call (see `BREAKING.md`)

## 7.6.0

### Minor Changes

- [`1b3edf78f061a93aedec8996b212abe573797baf`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/1b3edf78f061a93aedec8996b212abe573797baf) ([#269](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/269)): feat(ios): add task hint to `StartListeningOptions`

## 7.5.0

### Minor Changes

- [`969dac1b4efd80ab86f3eed38aa0f76f9edd87ba`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/969dac1b4efd80ab86f3eed38aa0f76f9edd87ba) ([#241](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/241)): feat: add `soundLevel` listener

## 7.4.1

### Patch Changes

- [`af3bd1ab752b964930455c6cbece9d6db81613ae`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/af3bd1ab752b964930455c6cbece9d6db81613ae): fix(web): `end` listener was not always called

## 7.4.0

### Minor Changes

- [`052dc408e3e72059620eccf1acd07a53dc6c32f5`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/052dc408e3e72059620eccf1acd07a53dc6c32f5) ([#223](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/223)): feat: add support for punctuation

## 7.3.3

### Patch Changes

- [`e304408abd4dba89d111475794483bea2ab68c62`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/e304408abd4dba89d111475794483bea2ab68c62) ([#167](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/167)): fix(ios): reject plugin call if privacy descriptions are missing

- [`a14dddad070e929c5700ccef3a3015c70d775d66`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/a14dddad070e929c5700ccef3a3015c70d775d66) ([#196](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/196)): fix(ios): gracefully handle audio session activation errors

## 7.3.2

### Patch Changes

- [`7e02e9e1ac7fcbe4621f242f64440e99e736dac8`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/7e02e9e1ac7fcbe4621f242f64440e99e736dac8) ([#164](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/164)): fix(android): `end` listener was not called on SDK 32 and below if no match was found

## 7.3.1

### Patch Changes

- [`53094fea7979fd6b56a06ed2cb5b9c90a9163547`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/53094fea7979fd6b56a06ed2cb5b9c90a9163547) ([#161](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/161)): fix(web): `partialResult` and `result` listeners did not fire

## 7.3.0

### Minor Changes

- [`247d50e9896cd3494755dd3d17231b10d964c709`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/247d50e9896cd3494755dd3d17231b10d964c709) ([#82](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/82)): feat: support contextual strings

## 7.2.0

### Minor Changes

- [`4c941a5211c23bd8af7dc6b52683a68b26d851bc`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/4c941a5211c23bd8af7dc6b52683a68b26d851bc) ([#77](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/77)): feat(ios): add option for audio session category

- [`c7b073809adbcd0ebd2c8802848a2f6bd64458e4`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/c7b073809adbcd0ebd2c8802848a2f6bd64458e4) ([#77](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/77)): feat(ios): keep audio session active on stop

### Patch Changes

- [`3515b9fff218256ba104ecb46afb13fce538d7b9`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/3515b9fff218256ba104ecb46afb13fce538d7b9) ([#77](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/77)): fix(ios): restore previous audio session on stop

## 7.1.0

### Minor Changes

- [`6722e170d19d2ef5a5c40820aecbe8a0a8d77cac`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/6722e170d19d2ef5a5c40820aecbe8a0a8d77cac) ([#69](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/69)): feat: add `audioRecording` and `speechRecognition` permission types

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

- [`b025fa2`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/b025fa2c774826c2ae9377cef182f9061e2cbe4c) ([#36](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/36)): Initial release 🚀
