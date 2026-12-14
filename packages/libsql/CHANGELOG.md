# Changelog

## 0.3.0

### Minor Changes

- [`d40e664647a4ae6acbe48af8cb83c5fbd2001082`](https://github.com/capawesome-team/capacitor-plugins/commit/d40e664647a4ae6acbe48af8cb83c5fbd2001082) ([#1283](https://github.com/capawesome-team/capacitor-plugins/pull/1283)): refactor(android)!: no longer read the Gradle version variables of the native SDKs (see `BREAKING.md`)

- [`11a308bc790a031376a20648f9872108c6a86ae3`](https://github.com/capawesome-team/capacitor-plugins/commit/11a308bc790a031376a20648f9872108c6a86ae3) ([#1268](https://github.com/capawesome-team/capacitor-plugins/pull/1268)): feat!: update to Capacitor 9 (see `BREAKING.md`)

- [`12cb586a3d5ebdcc2e5b1d482c529900041b3900`](https://github.com/capawesome-team/capacitor-plugins/commit/12cb586a3d5ebdcc2e5b1d482c529900041b3900) ([#1347](https://github.com/capawesome-team/capacitor-plugins/pull/1347)): refactor!: remove the `transactionId` option of `execute(...)` and `query(...)`, which had no effect (see `BREAKING.md`)

### Patch Changes

- [`86c837fd17a2afdd71a23340a457934091228712`](https://github.com/capawesome-team/capacitor-plugins/commit/86c837fd17a2afdd71a23340a457934091228712) ([#1350](https://github.com/capawesome-team/capacitor-plugins/pull/1350)): fix(android): bind `null` values in `query(...)`, `execute(...)` and `executeBatch(...)`

- [`1bf2c2496beead3fb0c3e90304c96a9daffc8927`](https://github.com/capawesome-team/capacitor-plugins/commit/1bf2c2496beead3fb0c3e90304c96a9daffc8927) ([#1349](https://github.com/capawesome-team/capacitor-plugins/pull/1349)): fix(ios): reject with the error message of libsql

- [`1bf2c2496beead3fb0c3e90304c96a9daffc8927`](https://github.com/capawesome-team/capacitor-plugins/commit/1bf2c2496beead3fb0c3e90304c96a9daffc8927) ([#1349](https://github.com/capawesome-team/capacitor-plugins/pull/1349)): fix(ios): reject `query(...)` when a statement fails

- [`1bf2c2496beead3fb0c3e90304c96a9daffc8927`](https://github.com/capawesome-team/capacitor-plugins/commit/1bf2c2496beead3fb0c3e90304c96a9daffc8927) ([#1349](https://github.com/capawesome-team/capacitor-plugins/pull/1349)): fix(ios): return the rows of every statement in `query(...)`

- [`1bf2c2496beead3fb0c3e90304c96a9daffc8927`](https://github.com/capawesome-team/capacitor-plugins/commit/1bf2c2496beead3fb0c3e90304c96a9daffc8927) ([#1349](https://github.com/capawesome-team/capacitor-plugins/pull/1349)): fix(ios): bind number and `null` values in `query(...)`, `execute(...)` and `executeBatch(...)`

- [`62c96c04410d7aca40aebf6a7d547524377db524`](https://github.com/capawesome-team/capacitor-plugins/commit/62c96c04410d7aca40aebf6a7d547524377db524) ([#1307](https://github.com/capawesome-team/capacitor-plugins/pull/1307)): docs: correct the platforms in the method descriptions

- [`27b3f30c9f9cfec435882f4cee0c31d8d3c0cce0`](https://github.com/capawesome-team/capacitor-plugins/commit/27b3f30c9f9cfec435882f4cee0c31d8d3c0cce0) ([#1289](https://github.com/capawesome-team/capacitor-plugins/pull/1289)): feat(ios): update `libsql-swift` to `0.3.2`

## 0.2.3

### Patch Changes

- [`f114a9e6390697418b0ffd11b8db1db2d307b2dd`](https://github.com/capawesome-team/capacitor-plugins/commit/f114a9e6390697418b0ffd11b8db1db2d307b2dd) ([#1023](https://github.com/capawesome-team/capacitor-plugins/pull/1023)): fix(ios): remove the SPM test target that made the published package unresolvable by SwiftPM

## 0.2.2

### Patch Changes

- [`198ceeb1d81c734f198ab100dd9f3ea96fc4a511`](https://github.com/capawesome-team/capacitor-plugins/commit/198ceeb1d81c734f198ab100dd9f3ea96fc4a511) ([#776](https://github.com/capawesome-team/capacitor-plugins/pull/776)): fix(android): AGP 9.0 no longer supports `proguard-android.txt`

## 0.2.1

### Patch Changes

- [`0150c933d6c0765cf1192e415341c9a9a6be7739`](https://github.com/capawesome-team/capacitor-plugins/commit/0150c933d6c0765cf1192e415341c9a9a6be7739) ([#763](https://github.com/capawesome-team/capacitor-plugins/pull/763)): feat(android): support `sync()` method

## 0.2.0

### Minor Changes

- [`a368efb4160bd515668d96bc6426b3a3b8b5a14e`](https://github.com/capawesome-team/capacitor-plugins/commit/a368efb4160bd515668d96bc6426b3a3b8b5a14e) ([#709](https://github.com/capawesome-team/capacitor-plugins/pull/709)): feat!: update dependencies to the latest versions (see `BREAKING.md`)

- [`5bac9caea0b482e598addaf9ab4e235a45934f73`](https://github.com/capawesome-team/capacitor-plugins/commit/5bac9caea0b482e598addaf9ab4e235a45934f73): fix!: throw correct error code (see `BREAKING.md`)

- [`12a22f63df48338afc9ed1ef91f7db0ace660540`](https://github.com/capawesome-team/capacitor-plugins/commit/12a22f63df48338afc9ed1ef91f7db0ace660540) ([#705](https://github.com/capawesome-team/capacitor-plugins/pull/705)): feat!: update to Capacitor 8 (see `BREAKING.md`)

## 0.1.1

### Patch Changes

- [`69ab14d2b9ebe327446846b2dd86841062befaa9`](https://github.com/capawesome-team/capacitor-plugins/commit/69ab14d2b9ebe327446846b2dd86841062befaa9): fix(ios): validate values as ValueRepresentable before executing statements

## 0.1.0

### Minor Changes

- [`db7112ceea9471e7436194053291ef027a1353dc`](https://github.com/capawesome-team/capacitor-plugins/commit/db7112ceea9471e7436194053291ef027a1353dc) ([#539](https://github.com/capawesome-team/capacitor-plugins/pull/539)): Initial release 🎉
