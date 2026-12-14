# Changelog

## 9.0.0

### Major Changes

- [`11a308bc790a031376a20648f9872108c6a86ae3`](https://github.com/capawesome-team/capacitor-plugins/commit/11a308bc790a031376a20648f9872108c6a86ae3) ([#1268](https://github.com/capawesome-team/capacitor-plugins/pull/1268)): feat!: update to Capacitor 9 (see `BREAKING.md`)

- [`0ae4c0192bcbd9bc5da7c022651bccb11a8de319`](https://github.com/capawesome-team/capacitor-plugins/commit/0ae4c0192bcbd9bc5da7c022651bccb11a8de319) ([#1330](https://github.com/capawesome-team/capacitor-plugins/pull/1330)): fix(web)!: reject `openFile(...)` with `OPEN_FAILED` if the browser does not open the new window (see `BREAKING.md`)

## 8.1.1

### Patch Changes

- [`07294218cdd637de9a2bdd2620ace508e1b72d45`](https://github.com/capawesome-team/capacitor-plugins/commit/07294218cdd637de9a2bdd2620ace508e1b72d45) ([#1179](https://github.com/capawesome-team/capacitor-plugins/pull/1179)): fix(android): reject `openFile(...)` with `FILE_NOT_FOUND` for a missing `file://` URI or path

## 8.1.0

### Minor Changes

- [`a0829b13bcdc5154fb082727edf8c4151edfb450`](https://github.com/capawesome-team/capacitor-plugins/commit/a0829b13bcdc5154fb082727edf8c4151edfb450) ([#1163](https://github.com/capawesome-team/capacitor-plugins/pull/1163)): feat: reject `openFile(...)` with the error codes `FILE_NOT_FOUND`, `OPEN_FAILED` and `FILE_ALREADY_OPEN`

## 8.0.6

### Patch Changes

- [`998e77c1cba7beb10f3c37a201ec3d1e6e1d00ea`](https://github.com/capawesome-team/capacitor-plugins/commit/998e77c1cba7beb10f3c37a201ec3d1e6e1d00ea) ([#1145](https://github.com/capawesome-team/capacitor-plugins/pull/1145)): fix(ios): reject `openFile(...)` while a file preview is already open or still being presented instead of stacking a second preview

## 8.0.5

### Patch Changes

- [`3b773d7a0e0029665dc9b2ae5f9bf69a43379439`](https://github.com/capawesome-team/capacitor-plugins/commit/3b773d7a0e0029665dc9b2ae5f9bf69a43379439) ([#1068](https://github.com/capawesome-team/capacitor-plugins/pull/1068)): fix(ios): present the file preview on the top-most presented view controller

## 8.0.4

### Patch Changes

- [`3df3e8ccc10dcc360925530c73bedc25ff81d4b4`](https://github.com/capawesome-team/capacitor-plugins/commit/3df3e8ccc10dcc360925530c73bedc25ff81d4b4) ([#1037](https://github.com/capawesome-team/capacitor-plugins/pull/1037)): fix: republish the package because the previous version was missing the `dist/` folder on the Capawesome npm registry

## 8.0.3

### Patch Changes

- [`f114a9e6390697418b0ffd11b8db1db2d307b2dd`](https://github.com/capawesome-team/capacitor-plugins/commit/f114a9e6390697418b0ffd11b8db1db2d307b2dd) ([#1023](https://github.com/capawesome-team/capacitor-plugins/pull/1023)): fix(ios): remove the SPM test target that made the published package unresolvable by SwiftPM

## 8.0.2

### Patch Changes

- [`b7d27718e783b8f90361495e9425281d48eb26a5`](https://github.com/capawesome-team/capacitor-plugins/commit/b7d27718e783b8f90361495e9425281d48eb26a5) ([#982](https://github.com/capawesome-team/capacitor-plugins/pull/982)): fix(ios): resolve the key window via `UIWindowScene` to support scene-based apps

## 8.0.1

### Patch Changes

- [`198ceeb1d81c734f198ab100dd9f3ea96fc4a511`](https://github.com/capawesome-team/capacitor-plugins/commit/198ceeb1d81c734f198ab100dd9f3ea96fc4a511) ([#776](https://github.com/capawesome-team/capacitor-plugins/pull/776)): fix(android): AGP 9.0 no longer supports `proguard-android.txt`

## 8.0.0

### Major Changes

- [`a368efb4160bd515668d96bc6426b3a3b8b5a14e`](https://github.com/capawesome-team/capacitor-plugins/commit/a368efb4160bd515668d96bc6426b3a3b8b5a14e) ([#709](https://github.com/capawesome-team/capacitor-plugins/pull/709)): feat!: update dependencies to the latest versions (see `BREAKING.md`)

- [`12a22f63df48338afc9ed1ef91f7db0ace660540`](https://github.com/capawesome-team/capacitor-plugins/commit/12a22f63df48338afc9ed1ef91f7db0ace660540) ([#705](https://github.com/capawesome-team/capacitor-plugins/pull/705)): feat!: update to Capacitor 8 (see `BREAKING.md`)

## 7.0.1

### Patch Changes

- [`1dc1fe3626a199a0f5dec2685443d74589cf43e5`](https://github.com/capawesome-team/capacitor-plugins/commit/1dc1fe3626a199a0f5dec2685443d74589cf43e5) ([#407](https://github.com/capawesome-team/capacitor-plugins/pull/407)): fix: set correct target paths for SPM support

## 7.0.0

### Major Changes

- [`a8a9e276492df2176b327c6eedae5325ea0442ea`](https://github.com/capawesome-team/capacitor-plugins/commit/a8a9e276492df2176b327c6eedae5325ea0442ea) ([#402](https://github.com/capawesome-team/capacitor-plugins/pull/402)): feat: update to Capacitor 7

### Minor Changes

- [`fdbcd817f6ab89525149685045f6ea7b78606b45`](https://github.com/capawesome-team/capacitor-plugins/commit/fdbcd817f6ab89525149685045f6ea7b78606b45) ([#382](https://github.com/capawesome-team/capacitor-plugins/pull/382)): feat: add SPM support

## 6.1.0

### Minor Changes

- [`abf085b`](https://github.com/capawesome-team/capacitor-plugins/commit/abf085b9536c39530b530377f54d8165a06b962f) ([#197](https://github.com/capawesome-team/capacitor-plugins/pull/197)): feat: add web support

## 6.0.0

### Major Changes

- [`7033a8a`](https://github.com/capawesome-team/capacitor-plugins/commit/7033a8a42984523902f125239c3623e1e872b489) ([#159](https://github.com/capawesome-team/capacitor-plugins/pull/159)): feat: update to Capacitor 6

## 5.0.4

### Patch Changes

- [`36ebeca`](https://github.com/capawesome-team/capacitor-plugins/commit/36ebecab922ecd045c6c8163b330ee3142cd7bfd) ([#96](https://github.com/capawesome-team/capacitor-plugins/pull/96)): fix(ios): throw an error if the file could not be opened

## 5.0.3

### Patch Changes

- [`6060d2c`](https://github.com/capawesome-team/capacitor-plugins/commit/6060d2c2c12e2235a2b424a13c62ca0320d76c49) ([#71](https://github.com/capawesome-team/capacitor-plugins/pull/71)): fix(android): remove `resolveActivity` check

## 5.0.2

### Patch Changes

- [`454e473`](https://github.com/capawesome-team/capacitor-plugins/commit/454e47340fdc205adf3d11a7ab4d2f0170108f19) ([#59](https://github.com/capawesome-team/capacitor-plugins/pull/59)): fix(android): check if file can be opened

## 5.0.1

### Patch Changes

- [`1e1f23c`](https://github.com/capawesome-team/capacitor-plugins/commit/1e1f23c20c4072566c108f7d88aa333e4de1aa0b) ([#44](https://github.com/capawesome-team/capacitor-plugins/pull/44)): fix(android): returns `File does not exist` although file exists

## 5.0.0

### Major Changes

- [`3442479`](https://github.com/capawesome-team/capacitor-plugins/commit/3442479e9927c8a9641b0f27c04268d2bdb189a4) ([#20](https://github.com/capawesome-team/capacitor-plugins/pull/20)): feat!: update to Capacitor 5

## [0.0.2](https://github.com/capawesome-team/capacitor-file-opener/compare/v0.0.1...v0.0.2) (2022-12-09)

## 0.0.1 (2022-08-20)

Initial release 🎉
