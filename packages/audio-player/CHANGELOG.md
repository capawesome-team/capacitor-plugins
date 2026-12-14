# Changelog

## 9.0.0

### Major Changes

- [`414b492d83653d3fd614f9f66735f610b866edf5`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/414b492d83653d3fd614f9f66735f610b866edf5) ([#738](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/738)): feat!: update to Capacitor 9 (see `BREAKING.md`)

- [`343f40809430287662be4dbfa6c0a5fce0214e0d`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/343f40809430287662be4dbfa6c0a5fce0214e0d) ([#761](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/761)): feat(android)!: update the defaults of the `androidxMedia3ExoPlayerVersion` and `androidxMedia3SessionVersion` variables to `1.11.1` (see `BREAKING.md`)

### Patch Changes

- [`13be6e91a27145d495ac1ac3284570e279bdc246`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/13be6e91a27145d495ac1ac3284570e279bdc246) ([#780](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/780)): refactor: use one message for each of the `UNAVAILABLE` and `UNIMPLEMENTED` errors

- [`109a2d2948eddf567d01472bf8cb84e83c16eff7`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/109a2d2948eddf567d01472bf8cb84e83c16eff7) ([#730](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/730)): chore: update the `LICENSE` file

## 8.5.1

### Patch Changes

- [`26fa1fe708e2461b40c447eccad2b308865f44b3`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/26fa1fe708e2461b40c447eccad2b308865f44b3) ([#659](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/659)): fix(ios, web): restart the current track via the previous track button of the media controls after 3 seconds or on the first track, and disable the next track button on the last track

## 8.5.0

### Minor Changes

- [`7255de2cb0aa6ffc3c291b1f0cfc0496295e2d10`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/7255de2cb0aa6ffc3c291b1f0cfc0496295e2d10) ([#651](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/651)): feat(android): add the `smallIcon`, `seekBackwardIcon` and `seekForwardIcon` configuration options to customize the media notification icons

- [`7255de2cb0aa6ffc3c291b1f0cfc0496295e2d10`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/7255de2cb0aa6ffc3c291b1f0cfc0496295e2d10) ([#651](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/651)): feat: add the `seekBackwardOffset` and `seekForwardOffset` options to `play(...)` to display seek buttons in the system's media controls

## 8.4.2

### Patch Changes

- [`cb76e8d11b0cd8dd33263581bdd1308f72483d9d`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/cb76e8d11b0cd8dd33263581bdd1308f72483d9d) ([#595](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/595)): fix: reject a `rate` option that is not greater than `0`

## 8.4.1

### Patch Changes

- [`d31e7c2b33eeabfaf0635b84b39d069c549bf50c`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/d31e7c2b33eeabfaf0635b84b39d069c549bf50c) ([#555](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/555)): fix(ios): remove the SPM test target that made the published package unresolvable by SwiftPM

## 8.4.0

### Minor Changes

- [`7b95f6535c3af617e6f3628d3c3e871fb32458b8`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/7b95f6535c3af617e6f3628d3c3e871fb32458b8) ([#529](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/529)): feat: add built-in media session integration via the new `metadata` option so that the playback can be controlled from the system's media controls (e.g. notification and lock screen), even while the app is in the background, and add the new `playbackStateChanged` event

- [`061024556b2fcbecc7ef65deeccac159fb335da4`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/061024556b2fcbecc7ef65deeccac159fb335da4) ([#528](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/528)): feat: add playlist queue management with `addTracks(...)` and `removeTrack(...)`, track navigation with `skipToNextTrack()` and `skipToPreviousTrack()`, repeat modes with `setRepeatMode(...)`, and a `startIndex` option for `play(...)`

- [`5f99457898152f16403dab79176a6ed5e5268155`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/5f99457898152f16403dab79176a6ed5e5268155) ([#425](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/425)): feat: add playlist mode for sequential multi-track playback

## 8.3.1

### Patch Changes

- [`ae6d88433783c1fdabce08a841078bd4420ea906`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/ae6d88433783c1fdabce08a841078bd4420ea906) ([#434](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/434)): chore: declare package license

- [`cc425a124a9ae2967f9e7a564f1fbfd450dd6464`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/cc425a124a9ae2967f9e7a564f1fbfd450dd6464) ([#455](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/455)): chore: replace LICENSE with the new End User License Agreement (EULA). See https://capawesome.io/legal/eula/ for the current version.

## 8.3.0

### Minor Changes

- [`b38fc63d49d20a910208e692e3d90bd5aa149d93`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/b38fc63d49d20a910208e692e3d90bd5aa149d93) ([#410](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/410)): feat: add `deactivateAudioSession` option to `stop()`

## 8.2.2

### Patch Changes

- [`ae03cf50eb66ad15f91d922443cfb4e9c071ed8f`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/ae03cf50eb66ad15f91d922443cfb4e9c071ed8f) ([#406](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/406)): fix(android): AGP 9.0 no longer supports `proguard-android.txt`

## 8.2.1

### Patch Changes

- [`b0e38c8b440a7bdd47e224e2fb84d76d215c0de0`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/b0e38c8b440a7bdd47e224e2fb84d76d215c0de0): fix(ios): build error

## 8.2.0

### Minor Changes

- [`8386aa050629dc813e80111ee4ad98c05f1b0c4a`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/8386aa050629dc813e80111ee4ad98c05f1b0c4a) ([#385](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/385)): feat: add playback rate control

### Patch Changes

- [`7fc12607e3e217c74c8ad24809adac16d0f70406`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/7fc12607e3e217c74c8ad24809adac16d0f70406): fix(ios): resolve `seekTo(...)` call even if player is not active

## 8.1.1

### Patch Changes

- [`56113a53dbc635f03b4bf606b654216bd3f0ba93`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/56113a53dbc635f03b4bf606b654216bd3f0ba93) ([#373](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/373)): fix(ios): `seekTo(...)` method did not work

## 8.1.0

### Minor Changes

- [`73f61d43ac42b79baf17ca2d3ac3f812f4ce8082`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/73f61d43ac42b79baf17ca2d3ac3f812f4ce8082) ([#367](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/367)): feat(android): support remote URLs

### Patch Changes

- [`f38c640dad8f1a7310cf37f9d1dfd5e56d5cba41`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/f38c640dad8f1a7310cf37f9d1dfd5e56d5cba41) ([#371](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/371)): fix(ios): support remote URLs

## 8.0.0

### Major Changes

- [`9b4b5a5f34bc17e87543f3ee24ec38c1a6df344d`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/9b4b5a5f34bc17e87543f3ee24ec38c1a6df344d) ([#353](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/353)): feat!: update to Capacitor 8 (see `BREAKING.md`)

## 0.2.3

### Patch Changes

- [`e2af9736fa235c323d819fc9a11d8b18c6a95bf0`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/e2af9736fa235c323d819fc9a11d8b18c6a95bf0) ([#334](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/334)): fix(android): stop playing audio on destroy

## 0.2.2

### Patch Changes

- [`2458d73d31e91dbdddefd420df59a3e6caacbc2b`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/2458d73d31e91dbdddefd420df59a3e6caacbc2b) ([#332](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/332)): feat: implement `stop` event emitter

## 0.2.1

### Patch Changes

- [`8a029ed8e5ef02b4360d927e344814b72e2aa7b8`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/8a029ed8e5ef02b4360d927e344814b72e2aa7b8) ([#324](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/324)): fix(android): request audio focus on play

## 0.2.0

### Minor Changes

- [`a51c4bd37bf982cae62d86b5aace9cb2dbef0dff`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/a51c4bd37bf982cae62d86b5aace9cb2dbef0dff) ([#309](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/309)): feat: add support for web paths

## 0.1.1

### Patch Changes

- [`fd8324198600bb1c98378c6614275ce79847946b`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/fd8324198600bb1c98378c6614275ce79847946b) ([#293](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/293)): fix: rename package from `@capawesome-team/audio-player` to `@capawesome-team/capacitor-audio-player`

## 0.1.0

### Minor Changes

- [`4445b8493d99789ac18f08c616af1fb14c98b348`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/4445b8493d99789ac18f08c616af1fb14c98b348) ([#278](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/278)): Initial release 🎉
