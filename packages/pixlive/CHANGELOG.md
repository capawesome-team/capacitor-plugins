# Changelog

## 0.2.0

### Minor Changes

- [`11a308bc790a031376a20648f9872108c6a86ae3`](https://github.com/capawesome-team/capacitor-plugins/commit/11a308bc790a031376a20648f9872108c6a86ae3) ([#1268](https://github.com/capawesome-team/capacitor-plugins/pull/1268)): feat!: update to Capacitor 9 (see `BREAKING.md`)

- [`27b3f30c9f9cfec435882f4cee0c31d8d3c0cce0`](https://github.com/capawesome-team/capacitor-plugins/commit/27b3f30c9f9cfec435882f4cee0c31d8d3c0cce0) ([#1289](https://github.com/capawesome-team/capacitor-plugins/pull/1289)): feat(android)!: update the default of the `androidxMediaVersion` variable to `1.8.0` (see `BREAKING.md`)

### Patch Changes

- [`62c96c04410d7aca40aebf6a7d547524377db524`](https://github.com/capawesome-team/capacitor-plugins/commit/62c96c04410d7aca40aebf6a7d547524377db524) ([#1307](https://github.com/capawesome-team/capacitor-plugins/pull/1307)): docs: correct the platforms in the method descriptions

## 0.1.8

### Patch Changes

- [`b916d2a865d7c8985498af26ba9eb5ad08280bd5`](https://github.com/capawesome-team/capacitor-plugins/commit/b916d2a865d7c8985498af26ba9eb5ad08280bd5) ([#1205](https://github.com/capawesome-team/capacitor-plugins/pull/1205)): feat(ios): add Swift Package Manager (SPM) support

## 0.1.7

### Patch Changes

- [`cb0218f02abd7d55cfa47f5888b8944c602c7efa`](https://github.com/capawesome-team/capacitor-plugins/commit/cb0218f02abd7d55cfa47f5888b8944c602c7efa) ([#1192](https://github.com/capawesome-team/capacitor-plugins/pull/1192)): fix: wait for the context DB to be loaded before `synchronize(...)`, `synchronizeWithToursAndContexts(...)`, `updateTagMapping(...)` and `enableContextsWithTags(...)`, and run them on the main thread on iOS (and `enableContextsWithTags(...)` on the UI thread on Android), so `updateTagMapping(...)` resolves on iOS and language filtering works

## 0.1.6

### Patch Changes

- [`f114a9e6390697418b0ffd11b8db1db2d307b2dd`](https://github.com/capawesome-team/capacitor-plugins/commit/f114a9e6390697418b0ffd11b8db1db2d307b2dd) ([#1023](https://github.com/capawesome-team/capacitor-plugins/pull/1023)): fix(ios): remove the SPM test target that made the published package unresolvable by SwiftPM

## 0.1.5

### Patch Changes

- [`6b4f706e965d85274c97506336ab683fd449ff23`](https://github.com/capawesome-team/capacitor-plugins/commit/6b4f706e965d85274c97506336ab683fd449ff23) ([#924](https://github.com/capawesome-team/capacitor-plugins/pull/924)): fix: use `proguard-android-optimize.txt` for AGP 9.3.0 and R8 compatibility

## 0.1.4

### Patch Changes

- [`c61abd4ad1bbbc55c97aee1c4ee431e6fb4e9450`](https://github.com/capawesome-team/capacitor-plugins/commit/c61abd4ad1bbbc55c97aee1c4ee431e6fb4e9450) ([#900](https://github.com/capawesome-team/capacitor-plugins/pull/900)): fix(android): convert ArrayList to JSArray

## 0.1.3

### Patch Changes

- [`806bd9ba62079d3c6a0fa55f23cda4ffa98484a4`](https://github.com/capawesome-team/capacitor-plugins/commit/806bd9ba62079d3c6a0fa55f23cda4ffa98484a4) ([#895](https://github.com/capawesome-team/capacitor-plugins/pull/895)): feat: add `languages` property to `Context`

## 0.1.2

### Patch Changes

- [`7398209273d39ba008543aa497e66ea44ce1f5dd`](https://github.com/capawesome-team/capacitor-plugins/commit/7398209273d39ba008543aa497e66ea44ce1f5dd) ([#882](https://github.com/capawesome-team/capacitor-plugins/pull/882)): feat: expose tags and languages from VDARContext

## 0.1.1

### Patch Changes

- [`4d4467adde2d9bba8e0435b69b1d624e08ca42c1`](https://github.com/capawesome-team/capacitor-plugins/commit/4d4467adde2d9bba8e0435b69b1d624e08ca42c1) ([#876](https://github.com/capawesome-team/capacitor-plugins/pull/876)): feat: hide the status bar while annotations are being presented

## 0.1.0

### Minor Changes

- [`a16cdd249863313c7914971cfb8562395bb75e7f`](https://github.com/capawesome-team/capacitor-plugins/commit/a16cdd249863313c7914971cfb8562395bb75e7f) ([#768](https://github.com/capawesome-team/capacitor-plugins/pull/768)): Initial release 🎉
