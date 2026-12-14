# Changelog

## 9.0.0

### Major Changes

- [`11a308bc790a031376a20648f9872108c6a86ae3`](https://github.com/capawesome-team/capacitor-plugins/commit/11a308bc790a031376a20648f9872108c6a86ae3) ([#1268](https://github.com/capawesome-team/capacitor-plugins/pull/1268)): feat!: update to Capacitor 9 (see `BREAKING.md`)

- [`9bc79782e69309d6aaa861d6ff542a180008172d`](https://github.com/capawesome-team/capacitor-plugins/commit/9bc79782e69309d6aaa861d6ff542a180008172d) ([#1314](https://github.com/capawesome-team/capacitor-plugins/pull/1314)): fix!: use the right error code for unavailable and unimplemented methods (see `BREAKING.md`)

### Patch Changes

- [`532b5e06ed12e3c077d3fb28bbde5efbdbd90c55`](https://github.com/capawesome-team/capacitor-plugins/commit/532b5e06ed12e3c077d3fb28bbde5efbdbd90c55) ([#1323](https://github.com/capawesome-team/capacitor-plugins/pull/1323)): fix(android): read the picked files off the main thread

- [`532b5e06ed12e3c077d3fb28bbde5efbdbd90c55`](https://github.com/capawesome-team/capacitor-plugins/commit/532b5e06ed12e3c077d3fb28bbde5efbdbd90c55) ([#1323](https://github.com/capawesome-team/capacitor-plugins/pull/1323)): fix(android): reject the call when a file is too large for the `readData` option

- [`9d2bab859b9476423d3cb5eef1e15b022459917e`](https://github.com/capawesome-team/capacitor-plugins/commit/9d2bab859b9476423d3cb5eef1e15b022459917e) ([#1332](https://github.com/capawesome-team/capacitor-plugins/pull/1332)): fix(ios): add a privacy manifest

## 8.1.1

### Patch Changes

- [`cc8d7fc6bb57f6bd65ec59d5622555d638263271`](https://github.com/capawesome-team/capacitor-plugins/commit/cc8d7fc6bb57f6bd65ec59d5622555d638263271) ([#1150](https://github.com/capawesome-team/capacitor-plugins/pull/1150)): fix(android): reject `copyFile(...)` with `File already exists` only when the destination exists and `overwrite` is `false`

## 8.1.0

### Minor Changes

- [`27a093c9178b21b5afe07639839d49bea333ea99`](https://github.com/capawesome-team/capacitor-plugins/commit/27a093c9178b21b5afe07639839d49bea333ea99) ([#1041](https://github.com/capawesome-team/capacitor-plugins/pull/1041)): feat(ios): add `convertRawToJpeg(...)` method

- [`0529e06aa3f9f2d06578c7bce3a494386db3dd0b`](https://github.com/capawesome-team/capacitor-plugins/commit/0529e06aa3f9f2d06578c7bce3a494386db3dd0b) ([#1040](https://github.com/capawesome-team/capacitor-plugins/pull/1040)): feat(android, ios): add `webPath` property to picked files

### Patch Changes

- [`c8006a2493a50d0b1bdac9539e3a215fdb27e028`](https://github.com/capawesome-team/capacitor-plugins/commit/c8006a2493a50d0b1bdac9539e3a215fdb27e028) ([#1039](https://github.com/capawesome-team/capacitor-plugins/pull/1039)): fix(android): apply the `types` option in `pickFiles(...)` regardless of `limit`

## 8.0.6

### Patch Changes

- [`02e548c0c0ffe8e9d5562d53eeb9b8be328b2b13`](https://github.com/capawesome-team/capacitor-plugins/commit/02e548c0c0ffe8e9d5562d53eeb9b8be328b2b13) ([#1028](https://github.com/capawesome-team/capacitor-plugins/pull/1028)): fix(ios): `pickFiles` did not allow selecting any file when `types` contained wildcard (e.g. `image/*`) or unknown MIME types

## 8.0.5

### Patch Changes

- [`f114a9e6390697418b0ffd11b8db1db2d307b2dd`](https://github.com/capawesome-team/capacitor-plugins/commit/f114a9e6390697418b0ffd11b8db1db2d307b2dd) ([#1023](https://github.com/capawesome-team/capacitor-plugins/pull/1023)): fix(ios): remove the SPM test target that made the published package unresolvable by SwiftPM

## 8.0.4

### Patch Changes

- [`38e9913d1d3f8cb1a68ea1714997696c5908c0af`](https://github.com/capawesome-team/capacitor-plugins/commit/38e9913d1d3f8cb1a68ea1714997696c5908c0af) ([#952](https://github.com/capawesome-team/capacitor-plugins/pull/952)): fix(android): handle missing `COLUMN_LAST_MODIFIED` column

## 8.0.3

### Patch Changes

- [`327b8bfd715701ea2fcd019dac95b52bd16a322b`](https://github.com/capawesome-team/capacitor-plugins/commit/327b8bfd715701ea2fcd019dac95b52bd16a322b) ([#893](https://github.com/capawesome-team/capacitor-plugins/pull/893)): fix(android): use the Android Photo Picker for `pickMedia(...)`, `pickImages(...)` and `pickVideos(...)` to avoid unreadable `file://` URIs on OEM devices

## 8.0.2

### Patch Changes

- [`198ceeb1d81c734f198ab100dd9f3ea96fc4a511`](https://github.com/capawesome-team/capacitor-plugins/commit/198ceeb1d81c734f198ab100dd9f3ea96fc4a511) ([#776](https://github.com/capawesome-team/capacitor-plugins/pull/776)): fix(android): AGP 9.0 no longer supports `proguard-android.txt`

## 8.0.1

### Patch Changes

- [`d3493234a5dcbd270eea86d33d4b307dc685d4e8`](https://github.com/capawesome-team/capacitor-plugins/commit/d3493234a5dcbd270eea86d33d4b307dc685d4e8) ([#753](https://github.com/capawesome-team/capacitor-plugins/pull/753)): fix(web): use input `cancel` event if supported

## 8.0.0

### Major Changes

- [`12a22f63df48338afc9ed1ef91f7db0ace660540`](https://github.com/capawesome-team/capacitor-plugins/commit/12a22f63df48338afc9ed1ef91f7db0ace660540) ([#705](https://github.com/capawesome-team/capacitor-plugins/pull/705)): feat!: update to Capacitor 8 (see `BREAKING.md`)

## 7.2.0

### Minor Changes

- [`5bcf4245be157420c425b8539c7e55652625ae7b`](https://github.com/capawesome-team/capacitor-plugins/commit/5bcf4245be157420c425b8539c7e55652625ae7b) ([#542](https://github.com/capawesome-team/capacitor-plugins/pull/542)): feat(ios): add `copyFile(...)` method

## 7.1.0

### Minor Changes

- [`0b995f2215a273bd76c13b8930d39a9b7c7bacf3`](https://github.com/capawesome-team/capacitor-plugins/commit/0b995f2215a273bd76c13b8930d39a9b7c7bacf3) ([#514](https://github.com/capawesome-team/capacitor-plugins/pull/514)): feat(android): add `copyFile(...)` method

## 7.0.1

### Patch Changes

- [`1dc1fe3626a199a0f5dec2685443d74589cf43e5`](https://github.com/capawesome-team/capacitor-plugins/commit/1dc1fe3626a199a0f5dec2685443d74589cf43e5) ([#407](https://github.com/capawesome-team/capacitor-plugins/pull/407)): fix: set correct target paths for SPM support

## 7.0.0

### Major Changes

- [`a8a9e276492df2176b327c6eedae5325ea0442ea`](https://github.com/capawesome-team/capacitor-plugins/commit/a8a9e276492df2176b327c6eedae5325ea0442ea) ([#402](https://github.com/capawesome-team/capacitor-plugins/pull/402)): feat: update to Capacitor 7

### Minor Changes

- [`fdbcd817f6ab89525149685045f6ea7b78606b45`](https://github.com/capawesome-team/capacitor-plugins/commit/fdbcd817f6ab89525149685045f6ea7b78606b45) ([#382](https://github.com/capawesome-team/capacitor-plugins/pull/382)): feat: add SPM support

## 6.2.0

### Minor Changes

- [`e3f377a`](https://github.com/capawesome-team/capacitor-plugins/commit/e3f377a7656f2ace20c34be1b566cbce443f538b) ([#326](https://github.com/capawesome-team/capacitor-plugins/pull/326)): feat: add `pickDirectory()` method

## 6.1.0

### Minor Changes

- [`ede2704`](https://github.com/capawesome-team/capacitor-plugins/commit/ede2704bf34875c59570e3ef0c016c2730fe57ac) ([#302](https://github.com/capawesome-team/capacitor-plugins/pull/302)): feat(android): add `checkPermissions()` and `requestPermissions(...)` methods

### Patch Changes

- [`7f68534`](https://github.com/capawesome-team/capacitor-plugins/commit/7f68534c84d72952caafa270753a0125147bfbce) ([#295](https://github.com/capawesome-team/capacitor-plugins/pull/295)): fix(android): no files were returned on Android 10 and below with the Samsung Gallery app

## 6.0.1

### Patch Changes

- [`7a2e409`](https://github.com/capawesome-team/capacitor-plugins/commit/7a2e40981ed4e13aab889b0679a27b6a691a3fb0) ([#227](https://github.com/capawesome-team/capacitor-plugins/pull/227)): fix(ios): media selection order

## 6.0.0

### Major Changes

- [`7033a8a`](https://github.com/capawesome-team/capacitor-plugins/commit/7033a8a42984523902f125239c3623e1e872b489) ([#159](https://github.com/capawesome-team/capacitor-plugins/pull/159)): feat: update to Capacitor 6

* [`f102470`](https://github.com/capawesome-team/capacitor-plugins/commit/f102470e7339d281951776c4ea82b9f3e6fa4f87) ([#151](https://github.com/capawesome-team/capacitor-plugins/pull/151)): refactor: remove `File` interface

- [`965e912`](https://github.com/capawesome-team/capacitor-plugins/commit/965e912a5cfb12ba28a9319ef9f4619aa2e8e120) ([#148](https://github.com/capawesome-team/capacitor-plugins/pull/148)): feat: replace `multiple` option with `limit`

* [`3b50f3f`](https://github.com/capawesome-team/capacitor-plugins/commit/3b50f3f00560c009e4573f45ccbcb4e2a5499669) ([#152](https://github.com/capawesome-team/capacitor-plugins/pull/152)): refactor(ios): default value for `skipTranscoding` is now `true`

## 5.3.0

### Minor Changes

- [`5bf165c`](https://github.com/capawesome-team/capacitor-plugins/commit/5bf165c097349d73ddd47c098e94d10c25710f0f) ([#119](https://github.com/capawesome-team/capacitor-plugins/pull/119)): feat(ios): add `ordered` option

## 5.2.0

### Minor Changes

- [`777fff5`](https://github.com/capawesome-team/capacitor-plugins/commit/777fff5ff11fbeac6076089bcb5e90e77fd4dd7a) ([#108](https://github.com/capawesome-team/capacitor-plugins/pull/108)): feat(ios): add `limit` option

### Patch Changes

- [`154fb47`](https://github.com/capawesome-team/capacitor-plugins/commit/154fb4702c0524bad17036730f393e56ab5a0f7f) ([#111](https://github.com/capawesome-team/capacitor-plugins/pull/111)): fix(web): `pickFiles (...)` doesn't work first time on Safari

## 5.1.1

### Patch Changes

- [`0abee4e`](https://github.com/capawesome-team/capacitor-plugins/commit/0abee4e2807fbd9a7c5f56b7adbbe4890a58e399) ([#73](https://github.com/capawesome-team/capacitor-plugins/pull/73)): fix(ios): copy picked files to unique directories

## 5.1.0

### Minor Changes

- [`4b3195d`](https://github.com/capawesome-team/capacitor-plugins/commit/4b3195d27f76c0ad0cae3306c086f611ee07bc69) ([#42](https://github.com/capawesome-team/capacitor-plugins/pull/42)): feat(ios): add `skipTranscoding` option

## 5.0.0

### Major Changes

- [`3442479`](https://github.com/capawesome-team/capacitor-plugins/commit/3442479e9927c8a9641b0f27c04268d2bdb189a4) ([#20](https://github.com/capawesome-team/capacitor-plugins/pull/20)): feat!: update to Capacitor 5

### Minor Changes

- [`145a35b`](https://github.com/capawesome-team/capacitor-plugins/commit/145a35b941567a874313ca4f79117da4c8ae6fde) ([#32](https://github.com/capawesome-team/capacitor-plugins/pull/32)): feat(web): add support for `pickImages(...)`, `pickMedia(...)` and `pickVideos(...)`

## [0.6.3](https://github.com/capawesome-team/capacitor-file-picker/compare/v0.6.2...v0.6.3) (2023-03-31)

### Features

- **ios:** add `pickerDismissed` listener ([#93](https://github.com/capawesome-team/capacitor-file-picker/issues/93)) ([85c1d5f](https://github.com/capawesome-team/capacitor-file-picker/commit/85c1d5fba0b7a0f4c86b5db37825862f48563ee3))

## [0.6.2](https://github.com/capawesome-team/capacitor-file-picker/compare/v0.6.1...v0.6.2) (2023-03-01)

### Features

- **ios:** save temporary file to `Directory​.Cache` ([#95](https://github.com/capawesome-team/capacitor-file-picker/issues/95)) ([b8cd1a0](https://github.com/capawesome-team/capacitor-file-picker/commit/b8cd1a042d697339fb5f1a95f5c53613a7c7dbcd))

## [0.6.1](https://github.com/capawesome-team/capacitor-file-picker/compare/v0.6.0...v0.6.1) (2023-02-12)

### Bug Fixes

- **ios:** `convertHeicToJpeg` deleted the source file ([da86d97](https://github.com/capawesome-team/capacitor-file-picker/commit/da86d97c7dca9782387a4bbdc3fe7aa7f79e03e3))
- **ios:** picked files were renamed ([b55817b](https://github.com/capawesome-team/capacitor-file-picker/commit/b55817b7c025c3b086bea9d049052a351954c80e))

## [0.6.0](https://github.com/capawesome-team/capacitor-file-picker/compare/v0.5.10...v0.6.0) (2023-02-10)

### ⚠ BREAKING CHANGES

- **ios:** `duration` is now returned in seconds and no longer in milliseconds.

### Features

- **ios:** add method `convertHeicToJpeg` ([#89](https://github.com/capawesome-team/capacitor-file-picker/issues/89)) ([aa34d9a](https://github.com/capawesome-team/capacitor-file-picker/commit/aa34d9acad2f414c6eb5297b4f60202e69f97cad))

### Bug Fixes

- **ios:** invalid values for `duration` ([#88](https://github.com/capawesome-team/capacitor-file-picker/issues/88)) ([0467a1d](https://github.com/capawesome-team/capacitor-file-picker/commit/0467a1d9918d8e6a07df7deba651992dda064458))

## [0.5.10](https://github.com/capawesome-team/capacitor-file-picker/compare/v0.5.9...v0.5.10) (2023-02-07)

### Bug Fixes

- **android:** catch null pointer exception ([#87](https://github.com/capawesome-team/capacitor-file-picker/issues/87)) ([a4f1f56](https://github.com/capawesome-team/capacitor-file-picker/commit/a4f1f565fd70e8f5ea806fe90badd784f45683b0))

## [0.5.9](https://github.com/capawesome-team/capacitor-file-picker/compare/v0.5.8...v0.5.9) (2023-01-17)

### Features

- add `modifiedAt` property ([#79](https://github.com/capawesome-team/capacitor-file-picker/issues/79)) ([f9ac248](https://github.com/capawesome-team/capacitor-file-picker/commit/f9ac2482a63e2c29855d5c094ed9ff9a62c3cbe4))

## [0.5.8](https://github.com/capawesome-team/capacitor-file-picker/compare/v0.5.7...v0.5.8) (2023-01-15)

### Bug Fixes

- **ios:** return the correct height and width according to the orientation ([#75](https://github.com/capawesome-team/capacitor-file-picker/issues/75)) ([6c184c2](https://github.com/capawesome-team/capacitor-file-picker/commit/6c184c21532702c9efb5b657858eaf7ec79965c5))

## [0.5.7](https://github.com/capawesome-team/capacitor-file-picker/compare/v0.5.6...v0.5.7) (2023-01-10)

### Bug Fixes

- **android:** select files from external storage ([#67](https://github.com/capawesome-team/capacitor-file-picker/issues/67)) ([06a3030](https://github.com/capawesome-team/capacitor-file-picker/commit/06a303069a683bebe71bed2ead5d58cf87f3f148))
- **ios:** `pickMedia`, `pickImages` and `pickVideos` do not return multiple files ([#68](https://github.com/capawesome-team/capacitor-file-picker/issues/68)) ([36e8321](https://github.com/capawesome-team/capacitor-file-picker/commit/36e8321b3bd93fcbe57d3463e40af848da3e4547))

## [0.5.6](https://github.com/capawesome-team/capacitor-file-picker/compare/v0.5.5...v0.5.6) (2023-01-09)

### Bug Fixes

- **android:** `unreported exception IOException` ([#65](https://github.com/capawesome-team/capacitor-file-picker/issues/65)) ([91e2714](https://github.com/capawesome-team/capacitor-file-picker/commit/91e2714bca2092dbbf795acc08a383887c8c1f1b))

## [0.5.5](https://github.com/capawesome-team/capacitor-file-picker/compare/v0.5.4...v0.5.5) (2023-01-06)

### Bug Fixes

- **ios:** save files in a temporary directory ([ad3f8bb](https://github.com/capawesome-team/capacitor-file-picker/commit/ad3f8bbf3a314b331a62752de58dddd1978df06f))

## [0.5.4](https://github.com/capawesome-team/capacitor-file-picker/compare/v0.5.3...v0.5.4) (2023-01-06)

### Bug Fixes

- wrong data type was returned for `duration`, `height` and `width` ([7a42c13](https://github.com/capawesome-team/capacitor-file-picker/commit/7a42c135275dd5a86b719e596fe083470b913552))

## [0.5.3](https://github.com/capawesome-team/capacitor-file-picker/compare/v0.5.2...v0.5.3) (2023-01-06)

### Features

- add methods `pickImages`, `pickMedia` and `pickVideos` ([#62](https://github.com/capawesome-team/capacitor-file-picker/issues/62)) ([b7c1381](https://github.com/capawesome-team/capacitor-file-picker/commit/b7c13819053c60a02f3fbbb8a8f1dda14b23d2f7))
- return `duration`, `width` and `height` properties ([#63](https://github.com/capawesome-team/capacitor-file-picker/issues/63)) ([cb7e4ef](https://github.com/capawesome-team/capacitor-file-picker/commit/cb7e4ef8d060d3544ffdca4b342e981a6d21f69d))

## [0.5.2](https://github.com/capawesome-team/capacitor-file-picker/compare/v0.5.1...v0.5.2) (2022-10-11)

### Bug Fixes

- **android:** files of type `text/csv` are not selectable ([#51](https://github.com/capawesome-team/capacitor-file-picker/issues/51)) ([25ed4d9](https://github.com/capawesome-team/capacitor-file-picker/commit/25ed4d9ee0df6451392f7ede125ec0677e38d75b))

## [0.5.1](https://github.com/capawesome-team/capacitor-file-picker/compare/v0.5.0...v0.5.1) (2022-10-09)

### Bug Fixes

- **android:** base64 encoded data contains line breaks ([#49](https://github.com/capawesome-team/capacitor-file-picker/issues/49)) ([953d92a](https://github.com/capawesome-team/capacitor-file-picker/commit/953d92a956c2f13d05ba6f39f39277894544a54b))

## [0.5.0](https://github.com/capawesome-team/capacitor-file-picker/compare/v0.4.0...v0.5.0) (2022-09-04)

### ⚠ BREAKING CHANGES

- set default value of `readData` to `false` (#43)

- set default value of `readData` to `false` ([#43](https://github.com/capawesome-team/capacitor-file-picker/issues/43)) ([6100f00](https://github.com/capawesome-team/capacitor-file-picker/commit/6100f0046328c6e395cf120d2ce4fca3ce586355))

## [0.4.0](https://github.com/capawesome-team/capacitor-file-picker/compare/v0.3.1...v0.4.0) (2022-08-04)

### ⚠ BREAKING CHANGES

- This plugin was renamed to `@capawesome/capacitor-file-picker`. Please install the new npm package and run `npx cap sync`.
- This plugin now only supports Capacitor 4.

### Features

- update to Capacitor 4 ([#39](https://github.com/capawesome-team/capacitor-file-picker/issues/39)) ([ca8caf5](https://github.com/capawesome-team/capacitor-file-picker/commit/ca8caf53fcac91fe74b6e25e2044eb0aaf40c42c))

- rename to `@capawesome/capacitor-file-picker` ([#40](https://github.com/capawesome-team/capacitor-file-picker/issues/40)) ([d7d0bbe](https://github.com/capawesome-team/capacitor-file-picker/commit/d7d0bbe515a54169c3ef07c3832febd4773e2204))

## [0.3.1](https://github.com/robingenz/capacitor-file-picker/compare/v0.3.0...v0.3.1) (2022-07-13)

### Features

- **web:** provide `Blob` instance ([#37](https://github.com/robingenz/capacitor-file-picker/issues/37)) ([e84bcf9](https://github.com/robingenz/capacitor-file-picker/commit/e84bcf9a3c9f6cb309d18c36e1fcf918f8ec822a))

### Bug Fixes

- **android:** map `text/csv` to `text/comma-separated-values` ([#36](https://github.com/robingenz/capacitor-file-picker/issues/36)) ([87b82f6](https://github.com/robingenz/capacitor-file-picker/commit/87b82f67518189041c7ea237eb6717f94c67d320))

## [0.3.0](https://github.com/robingenz/capacitor-file-picker/compare/v0.2.3...v0.3.0) (2022-02-23)

### ⚠ BREAKING CHANGES

- Property `data` of `File` is now optional

### Features

- add `readData` option ([#23](https://github.com/robingenz/capacitor-file-picker/issues/23)) ([ed29f2e](https://github.com/robingenz/capacitor-file-picker/commit/ed29f2e61b70a95a09e2d9e237b7005b97a2d38b))

## [0.2.3](https://github.com/robingenz/capacitor-file-picker/compare/v0.2.2...v0.2.3) (2022-01-26)

### Bug Fixes

- inline source code in esm map files ([41952b2](https://github.com/robingenz/capacitor-file-picker/commit/41952b26a6c82cca3f7061fe630e0413a781fff1))

## [0.2.2](https://github.com/robingenz/capacitor-file-picker/compare/v0.2.1...v0.2.2) (2021-11-22)

### Bug Fixes

- **android:** add fallback for file name ([#20](https://github.com/robingenz/capacitor-file-picker/issues/20)) ([96fc1e6](https://github.com/robingenz/capacitor-file-picker/commit/96fc1e679588b251e7b5151e924f800f182ca500))

## [0.2.1](https://github.com/robingenz/capacitor-file-picker/compare/v0.2.0...v0.2.1) (2021-10-31)

### Bug Fixes

- **android:** local files are not shown with empty `types` array ([#18](https://github.com/robingenz/capacitor-file-picker/issues/18)) ([fc2c6aa](https://github.com/robingenz/capacitor-file-picker/commit/fc2c6aac005aa8170346fb008f47fa769f515eb1))
- **web:** increase timeout to detect `cancel` ([#19](https://github.com/robingenz/capacitor-file-picker/issues/19)) ([d03c001](https://github.com/robingenz/capacitor-file-picker/commit/d03c001af8825f7a5aa50ba1d08324340d476abe))

## [0.2.0](https://github.com/robingenz/capacitor-file-picker/compare/v0.1.3...v0.2.0) (2021-10-02)

### ⚠ BREAKING CHANGES

- Method `pickFile` is replaced by `pickFiles`

### Features

- support for multiple file selection ([#14](https://github.com/robingenz/capacitor-file-picker/issues/14)) ([ea7f055](https://github.com/robingenz/capacitor-file-picker/commit/ea7f055d6a359629fc2476f50334f9d27431ffed))

## [0.1.3](https://github.com/robingenz/capacitor-file-picker/compare/v0.1.2...v0.1.3) (2021-10-01)

### Bug Fixes

- local files are not shown ([0115e2b](https://github.com/robingenz/capacitor-file-picker/commit/0115e2bd9da125bf3ad5ea67450b2d5d5b05b7e7))

## [0.1.2](https://github.com/robingenz/capacitor-file-picker/compare/v0.1.1...v0.1.2) (2021-08-29)

### Features

- implement `types` option ([#10](https://github.com/robingenz/capacitor-file-picker/issues/10)) ([176dced](https://github.com/robingenz/capacitor-file-picker/commit/176dcedb00e6008da4d6ac357b1c216194bc9217))

### Bug Fixes

- **ios:** document picker swipe down not handled ([#11](https://github.com/robingenz/capacitor-file-picker/issues/11)) ([ed13fee](https://github.com/robingenz/capacitor-file-picker/commit/ed13feeae0590d75c76e0e0ec979ea297733cfcf))

## [0.1.1](https://github.com/robingenz/capacitor-file-picker/compare/v0.1.0...v0.1.1) (2021-08-29)

### Features

- add `web` support ([#9](https://github.com/robingenz/capacitor-file-picker/issues/9)) ([23e5bf6](https://github.com/robingenz/capacitor-file-picker/commit/23e5bf6a065cb33dd1547a4f9b04666c32029c06))

## 0.1.0 (2021-08-15)

Initial release 🎉
