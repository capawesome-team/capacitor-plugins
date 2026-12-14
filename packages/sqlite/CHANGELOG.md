# Changelog

## 0.6.0

### Minor Changes

- [`b4eed20062cea5c719f907cc3da60f69b30c3fc8`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/b4eed20062cea5c719f907cc3da60f69b30c3fc8) ([#758](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/758)): refactor(android)!: no longer read the Gradle version variables of the native SDKs (see `BREAKING.md`)

- [`414b492d83653d3fd614f9f66735f610b866edf5`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/414b492d83653d3fd614f9f66735f610b866edf5) ([#738](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/738)): feat!: update to Capacitor 9 (see `BREAKING.md`)

- [`ab1921319a59d7767597022fb205d14a747cae1b`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/ab1921319a59d7767597022fb205d14a747cae1b) ([#825](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/825)): refactor(android)!: use AndroidX SQLite instead of requery for the bundled SQLite (see `BREAKING.md`)

- [`ab1921319a59d7767597022fb205d14a747cae1b`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/ab1921319a59d7767597022fb205d14a747cae1b) ([#825](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/825)): refactor(android)!: choose the SQLite backend by the Gradle variables only (see `BREAKING.md`)

- [`ab1921319a59d7767597022fb205d14a747cae1b`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/ab1921319a59d7767597022fb205d14a747cae1b) ([#825](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/825)): fix(android)!: reject `changeEncryptionKey(...)` if SQLCipher is not included (see `BREAKING.md`)

- [`97fab32f09b0beb793baa912f4a0b1769679586e`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/97fab32f09b0beb793baa912f4a0b1769679586e) ([#760](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/760)): feat!: remove CocoaPods support and update the SQLite libraries (see `BREAKING.md`)

- [`13be6e91a27145d495ac1ac3284570e279bdc246`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/13be6e91a27145d495ac1ac3284570e279bdc246) ([#780](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/780)): fix!: use the right error code for unavailable and unimplemented methods (see `BREAKING.md`)

### Patch Changes

- [`109a2d2948eddf567d01472bf8cb84e83c16eff7`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/109a2d2948eddf567d01472bf8cb84e83c16eff7) ([#730](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/730)): refactor(android): ship the ProGuard rules with the plugin

- [`2e65fb51178ad9bd467ad3f03a6e0a5c3db76e3b`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/2e65fb51178ad9bd467ad3f03a6e0a5c3db76e3b) ([#830](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/830)): fix(ios): return the current columns and values from `query(...)` after another connection changed the schema

- [`7007e19bdd65009e7fbb35d14eb9f83614c7b5b1`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/7007e19bdd65009e7fbb35d14eb9f83614c7b5b1) ([#733](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/733)): fix(web): accept every `@sqlite.org/sqlite-wasm` version as peer dependency

- [`fb780f7ff507a62f1f1dbb411998e0c56cf54724`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/fb780f7ff507a62f1f1dbb411998e0c56cf54724) ([#775](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/775)): feat(web): support `vacuum(...)`

- [`ca18560f2eef00febb0d2fcadf5542e0df4d8988`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/ca18560f2eef00febb0d2fcadf5542e0df4d8988) ([#777](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/777)): refactor: change the message of the `UNIMPLEMENTED` error to "This method is not implemented on this platform."

- [`109a2d2948eddf567d01472bf8cb84e83c16eff7`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/109a2d2948eddf567d01472bf8cb84e83c16eff7) ([#730](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/730)): chore: update the `LICENSE` file

## 0.5.1

### Patch Changes

- [`28bc15f9418b7f9cf6b6667b6548961fab68c63d`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/28bc15f9418b7f9cf6b6667b6548961fab68c63d) ([#694](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/694)): fix(ios): pin `SQLite.swift` to 0.15.x in `Package.swift` so SPM builds resolve the same version as CocoaPods

## 0.5.0

### Minor Changes

- [`6980ad028ebf0b3fb42b65622fb17c99a3466f43`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/6980ad028ebf0b3fb42b65622fb17c99a3466f43) ([#671](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/671)): refactor(electron)!: require Electron 39 or later

- [`6980ad028ebf0b3fb42b65622fb17c99a3466f43`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/6980ad028ebf0b3fb42b65622fb17c99a3466f43) ([#671](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/671)): fix(electron)!: bind whole numbers as `INTEGER` and booleans as `1` and `0`, and return `changes` and `rowId` only for modifying statements

- [`c2191dc1bb8e0cd0058c74ec7a3b18c6e400c767`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/c2191dc1bb8e0cd0058c74ec7a3b18c6e400c767) ([#490](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/490)): refactor(electron)!: migrate to the `@capawesome/capacitor-electron` platform contract

- [`1e4a5a5ffbeda844a6f2e9ef3d47711b124a5021`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/1e4a5a5ffbeda844a6f2e9ef3d47711b124a5021) ([#667](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/667)): fix(ios)!: bind integer `values` of `query(...)` as `INTEGER` and reject unsupported values

- [`beb8030d63ded9d422a3d9a25f21bb86219d03af`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/beb8030d63ded9d422a3d9a25f21bb86219d03af) ([#669](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/669)): fix(web)!: return integers outside the safe range as `number` instead of `bigint`

- [`1e4a5a5ffbeda844a6f2e9ef3d47711b124a5021`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/1e4a5a5ffbeda844a6f2e9ef3d47711b124a5021) ([#667](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/667)): fix(web)!: return BLOB values as `number[]` and accept `number[]` BLOB values

- [`1e4a5a5ffbeda844a6f2e9ef3d47711b124a5021`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/1e4a5a5ffbeda844a6f2e9ef3d47711b124a5021) ([#667](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/667)): fix(android)!: bind the `values` of `query(...)` with their type instead of as strings and bind booleans in `execute(...)` as `1` and `0`

### Patch Changes

- [`6980ad028ebf0b3fb42b65622fb17c99a3466f43`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/6980ad028ebf0b3fb42b65622fb17c99a3466f43) ([#671](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/671)): fix(electron): keep duplicate and numeric column names in `query(...)` results

- [`c7b4e4c0e0c891aa6c03c928460846432cb8ccd0`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/c7b4e4c0e0c891aa6c03c928460846432cb8ccd0) ([#672](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/672)): docs: clarify how to keep the Electron `userData` directory when migrating to `@capawesome/capacitor-electron`

- [`c2191dc1bb8e0cd0058c74ec7a3b18c6e400c767`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/c2191dc1bb8e0cd0058c74ec7a3b18c6e400c767) ([#490](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/490)): fix(electron): return integers outside the safe range as `number` instead of throwing

- [`beb8030d63ded9d422a3d9a25f21bb86219d03af`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/beb8030d63ded9d422a3d9a25f21bb86219d03af) ([#669](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/669)): fix(web): reject whole numbers outside the 64-bit integer range instead of storing `0`

- [`beb8030d63ded9d422a3d9a25f21bb86219d03af`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/beb8030d63ded9d422a3d9a25f21bb86219d03af) ([#669](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/669)): docs: document the iOS limitations for multiple statements and the number of `values`

- [`1e4a5a5ffbeda844a6f2e9ef3d47711b124a5021`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/1e4a5a5ffbeda844a6f2e9ef3d47711b124a5021) ([#667](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/667)): fix(android): return BLOB bytes greater than `127` as positive numbers

## 0.4.1

### Patch Changes

- [`3ac8336e1f065372cb567d7d1d5448ebc6497f6e`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/3ac8336e1f065372cb567d7d1d5448ebc6497f6e) ([#655](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/655)): feat(web): add the `vfs` option to `initialize(...)` to store databases in the OPFS SyncAccessHandle pool

## 0.4.0

### Minor Changes

- [`07d2920e208aa6b989a40db6fbaf3943d1064b5a`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/07d2920e208aa6b989a40db6fbaf3943d1064b5a) ([#585](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/585)): fix!: return `{ version }` with the schema version from `SQLiteDBConnection.getVersion()` instead of the SQLite library version string

### Patch Changes

- [`aaab30ac1b4093576ac3fb2a712cedf487936405`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/aaab30ac1b4093576ac3fb2a712cedf487936405) ([#646](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/646)): docs: document the behavior changes of `SQLiteDBConnection` and of read-only connections with a `version` on Android

- [`07d2920e208aa6b989a40db6fbaf3943d1064b5a`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/07d2920e208aa6b989a40db6fbaf3943d1064b5a) ([#585](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/585)): fix: clear the database id on `SQLiteDBConnection.close()` and reject transaction methods on a closed connection

  `beginTransaction()`, `commitTransaction()` and `rollbackTransaction()` now reject with "Database is not open." on a closed connection.

- [`07d2920e208aa6b989a40db6fbaf3943d1064b5a`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/07d2920e208aa6b989a40db6fbaf3943d1064b5a) ([#585](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/585)): fix: run every statement passed to `SQLiteDBConnection.execute(...)` and wrap a multi-statement script in a transaction unless `transaction` is `false`

- [`07d2920e208aa6b989a40db6fbaf3943d1064b5a`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/07d2920e208aa6b989a40db6fbaf3943d1064b5a) ([#585](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/585)): fix: retrieve and close `SQLiteConnection` connections that were created with a `.db` suffix

- [`07d2920e208aa6b989a40db6fbaf3943d1064b5a`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/07d2920e208aa6b989a40db6fbaf3943d1064b5a) ([#585](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/585)): fix: reject `SQLiteDBConnection.run(...)` on a read-only connection

- [`0c77e370d16f1c747453c552d74415335bf95760`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/0c77e370d16f1c747453c552d74415335bf95760) ([#626](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/626)): fix: replace the upgrade statements of a version when `addUpgradeStatement(...)` registers it again

- [`07d2920e208aa6b989a40db6fbaf3943d1064b5a`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/07d2920e208aa6b989a40db6fbaf3943d1064b5a) ([#585](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/585)): fix: apply the upgrade statements registered via `SQLiteConnection.addUpgradeStatement(...)`

- [`a66ac4180f09b267fcd7512513eda1d7560c0d81`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/a66ac4180f09b267fcd7512513eda1d7560c0d81) ([#582](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/582)): fix: never lower `user_version` in `open(...)`

- [`a66ac4180f09b267fcd7512513eda1d7560c0d81`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/a66ac4180f09b267fcd7512513eda1d7560c0d81) ([#582](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/582)): fix: run the upgrade statements of `open(...)` in a single transaction

- [`a66ac4180f09b267fcd7512513eda1d7560c0d81`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/a66ac4180f09b267fcd7512513eda1d7560c0d81) ([#582](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/582)): fix(android,ios): reject `open(...)` if `version` is not an integer between 1 and 2147483647

- [`74c945b3ffb4dce34c772b0660390a23d5d4cc7a`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/74c945b3ffb4dce34c772b0660390a23d5d4cc7a) ([#621](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/621)): fix(web): reject a call with the SQLite error instead of never settling when a statement fails

## 0.3.16

### Patch Changes

- [`3361fd91a5a70a83cb11e7a584b8b758a2a1061d`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/3361fd91a5a70a83cb11e7a584b8b758a2a1061d) ([#576](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/576)): fix(electron): remove a database from the registry even when closing it fails and close every database in `closeAll()` before rethrowing the first error

- [`06213a64eddc49b39f89f78d6fc0a853816d9a26`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/06213a64eddc49b39f89f78d6fc0a853816d9a26) ([#575](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/575)): feat(ios): add the `BundledSQLite` SPM package trait to bundle a current SQLite version instead of the system-provided one

- [`3803f402577ad74ad993ce0abc1ddee125e58328`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/3803f402577ad74ad993ce0abc1ddee125e58328): fix: close the database handle when `open(...)` fails on Electron and Web

- [`ced2c8a61897b61dddd1ecd11cabb4cd4ce1f017`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/ced2c8a61897b61dddd1ecd11cabb4cd4ce1f017) ([#568](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/568)): fix: reject a `version` that is not an integer between 1 and 2147483647 on Electron and Web

## 0.3.15

### Patch Changes

- [`d31e7c2b33eeabfaf0635b84b39d069c549bf50c`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/d31e7c2b33eeabfaf0635b84b39d069c549bf50c) ([#555](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/555)): fix(ios): remove the SPM test target that made the published package unresolvable by SwiftPM

## 0.3.14

### Patch Changes

- [`44d90911cb8e67af8f4b0404a5a36766794424f5`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/44d90911cb8e67af8f4b0404a5a36766794424f5) ([#530](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/530)): fix(android): close databases on the plugin thread on destroy so an open transaction no longer leaves the database file locked (`database is locked (code 5)`) when the bridge is recreated

## 0.3.13

### Patch Changes

- [`abbcdc11efc79461f6a3997dff8821d170282f95`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/abbcdc11efc79461f6a3997dff8821d170282f95) ([#515](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/515)): fix(ios): `query(...)` now rejects with the SQLite error instead of crashing the app when a statement fails while its rows are read

## 0.3.12

### Patch Changes

- [`6d990fee8f51559f5453ed205c9c6e979a71a2a2`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/6d990fee8f51559f5453ed205c9c6e979a71a2a2) ([#513](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/513)): fix(android): databases are now closed when `open(...)` fails after opening the connection and when the plugin is destroyed

## 0.3.11

### Patch Changes

- [`42ca11e0ba383af117b0f1db3e25708442555be3`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/42ca11e0ba383af117b0f1db3e25708442555be3) ([#501](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/501)): fix: roll back open transactions in `close()` and `closeAll()` so a dangling transaction no longer keeps the database locked

## 0.3.10

### Patch Changes

- [`c8ff47dc84589f90ef2591da15279324303b7ea1`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/c8ff47dc84589f90ef2591da15279324303b7ea1) ([#497](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/497)): feat: add `closeAll()` method to close all open databases

## 0.3.9

### Patch Changes

- [`e0a90dbc893359430a106d2f4cee9af97b3dfcf5`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/e0a90dbc893359430a106d2f4cee9af97b3dfcf5): feat: support loading custom SQLite extensions on Android via the `androidExtensions` option on the `open(...)` method

## 0.4.0

### Minor Changes

- [`7372cdcf4d30e3c045e02ce59f5ece0a0b97ba57`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/7372cdcf4d30e3c045e02ce59f5ece0a0b97ba57): feat: support loading custom SQLite extensions on Android via the `androidExtensions` option on the `open(...)` method

## 0.3.8

### Patch Changes

- [`1a96a56955888a22a42b1f2194989cb431d2304d`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/1a96a56955888a22a42b1f2194989cb431d2304d) ([#472](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/472)): fix: include the SQLite result code in `error.data.sqliteCode`

## 0.3.7

### Patch Changes

- [`ae6d88433783c1fdabce08a841078bd4420ea906`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/ae6d88433783c1fdabce08a841078bd4420ea906) ([#434](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/434)): chore: declare package license

- [`cc425a124a9ae2967f9e7a564f1fbfd450dd6464`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/cc425a124a9ae2967f9e7a564f1fbfd450dd6464) ([#455](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/455)): chore: replace LICENSE with the new End User License Agreement (EULA). See https://capawesome.io/legal/eula/ for the current version.

## 0.3.6

### Patch Changes

- [`83d7c02dc14e77fd0aa8d5f4243d5451f4b2cee1`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/83d7c02dc14e77fd0aa8d5f4243d5451f4b2cee1): feat(ios): add SPM package traits for SQLCipher support

## 0.3.5

### Patch Changes

- [`ee4cb9b5809db5c7c2eeda2781ec392eefc60eac`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/ee4cb9b5809db5c7c2eeda2781ec392eefc60eac) ([#418](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/418)): fix(android): handle null values in query options

## 0.3.4

### Patch Changes

- [`f07d25e9cb0dc2560f7694d3a810a534ad0b2594`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/f07d25e9cb0dc2560f7694d3a810a534ad0b2594): fix(android): load SQLCipher native library before querying version

## 0.3.3

### Patch Changes

- [`235bf91c9d7160626bc72a7a6470d29d6c5442ac`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/235bf91c9d7160626bc72a7a6470d29d6c5442ac) ([#411](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/411)): feat(android): add opt-in requery/sqlite-android bundling

- [`15169cad8e4a83092830caf24d7db44079e75455`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/15169cad8e4a83092830caf24d7db44079e75455) ([#413](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/413)): fix(android): report correct SQLite version for bundled engines

## 0.3.2

### Patch Changes

- [`ae03cf50eb66ad15f91d922443cfb4e9c071ed8f`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/ae03cf50eb66ad15f91d922443cfb4e9c071ed8f) ([#406](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/406)): fix(android): AGP 9.0 no longer supports `proguard-android.txt`

## 0.3.1

### Patch Changes

- [`d645ccb4b81a83953516068175a712a0b28ce7ae`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/d645ccb4b81a83953516068175a712a0b28ce7ae) ([#399](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/399)): feat: add key-value store

## 0.3.0

### Minor Changes

- [`cf5f5f61248658fbf8bfe368453410fce6e35af7`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/cf5f5f61248658fbf8bfe368453410fce6e35af7) ([#395](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/395)): feat(web)!: update `@sqlite.org/sqlite-wasm` version to `>=3.51.2-build2`

- [`9344d09da941003be0894c8df52160b5382c1da7`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/9344d09da941003be0894c8df52160b5382c1da7) ([#376](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/376)): feat!: add electron support

## 0.2.0

### Minor Changes

- [`9b4b5a5f34bc17e87543f3ee24ec38c1a6df344d`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/9b4b5a5f34bc17e87543f3ee24ec38c1a6df344d) ([#353](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/353)): feat!: update to Capacitor 8 (see `BREAKING.md`)

- [`cf030072c768ecc3d13343514d2b6e8b2a152521`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/cf030072c768ecc3d13343514d2b6e8b2a152521) ([#351](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/351)): chore(deps)!: do not allow any version higher than `3.50.3-build1` for `@sqlite.org/sqlite-wasm`

- [`c0659be66863400d370b54d99c64e1ae4de484e6`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/c0659be66863400d370b54d99c64e1ae4de484e6) ([#355](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/355)): feat!: update dependencies to the latest versions (see `README.md`)

- [`19fb06d2a63c41850557e3eeeaa6102b7321bf65`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/19fb06d2a63c41850557e3eeeaa6102b7321bf65) ([#350](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/350)): refactor!: do not set a database version by default if no version is specified

## 0.1.7

### Patch Changes

- [`64dafba190eb23ac08f031e5ed692a3c4a925486`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/64dafba190eb23ac08f031e5ed692a3c4a925486) ([#299](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/299)): fix(web): `upgradeStatements` getting reapplied every time

## 0.1.6

### Patch Changes

- [`8048efac385f5b69cf0510fcbfe72d3eb6829b07`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/8048efac385f5b69cf0510fcbfe72d3eb6829b07): fix(ios): numeric values were ignored in the query

## 0.1.5

### Patch Changes

- [`b75d2147be22ae7b45477017334dc588d38eec33`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/b75d2147be22ae7b45477017334dc588d38eec33) ([#248](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/248)): fix(android): encrypted database without full path thrown error

## 0.1.4

### Patch Changes

- [`598014ad485495ce74dc6fd1da97b9780a809a24`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/598014ad485495ce74dc6fd1da97b9780a809a24) ([#245](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/245)): fix(web): multiple open databases had the same ID

## 0.1.3

### Patch Changes

- [`be279c2608ac04d0aad880a13dad50449bcfb49c`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/be279c2608ac04d0aad880a13dad50449bcfb49c) ([#230](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/230)): feat: add `SQLiteConnection` and `SQLiteDBConnection` APIs

## 0.1.2

### Patch Changes

- [`3a114b12ee616ef56c76b7dd0ade8035a8548c99`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/3a114b12ee616ef56c76b7dd0ade8035a8548c99): fix(web): column names were returned several times

- [`9ed07e69b65790549891a7b95d86657fc6b34f56`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/9ed07e69b65790549891a7b95d86657fc6b34f56): feat(web): add `initialize` method

## 0.1.1

### Patch Changes

- [`69499630df293daaac0152448424db360378ab0e`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/69499630df293daaac0152448424db360378ab0e) ([#233](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/233)): feat: return last row ID and number of rows modified

## 0.1.0

### Minor Changes

- [`90830b71d95e1da00e8a1fa1385bb3ee83f7a179`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/90830b71d95e1da00e8a1fa1385bb3ee83f7a179) ([#190](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/190)): Initial release 🎉
