# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 0.6.x](#version-06x)
- [Version 0.5.x](#version-05x)
- [Version 0.4.x](#version-04x)
- [Version 0.3.x](#version-03x)
- [Version 0.2.x](#version-02x)

## Version 0.6.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### Android Gradle variables

This plugin no longer reads the `netZeteticSqlcipherVersion` variable (`net.zetetic:sqlcipher-android`) from your app's `variables.gradle` file.

If you never set this variable, nothing changes for you. If you did, the plugin now ignores it and you can remove it, unless something else in your app still uses it.

If you need another version of the library, set it in your app's `android/app/build.gradle` file:

```groovy
dependencies {
    constraints {
        implementation('net.zetetic:sqlcipher-android') {
            version {
                strictly '<version>'
            }
        }
    }
}
```

### CocoaPods

This plugin no longer supports CocoaPods on iOS, because new versions of its native SDK are no longer published to CocoaPods. Your app must use Swift Package Manager. See the [Capacitor documentation](https://capacitorjs.com/docs/ios/spm) for how to migrate your app from CocoaPods.

The `CapawesomeTeamCapacitorSqlite/Plain` and `CapawesomeTeamCapacitorSqlite/SQLCipher` pods no longer exist. With Swift Package Manager, the plugin uses the system SQLite by default. If you used the `SQLCipher` pod, enable the `SQLCipher` package trait instead. See the [Swift Package Manager](https://capawesome.io/docs/sdks/capacitor/sqlite/#swift-package-manager) section for the setup.

### SQLite libraries

The SQLite libraries have been updated. `SQLite.swift` on iOS goes from `0.15.5` to `0.17.0`. SQLCipher goes to `4.21.0` on Android and iOS. Existing encrypted databases can still be opened.

### Bundled SQLite (Android)

The bundled SQLite on Android now comes from [AndroidX SQLite](https://developer.android.com/jetpack/androidx/releases/sqlite) (`androidx.sqlite:sqlite-bundled`) instead of [requery/sqlite-android](https://github.com/requery/sqlite-android), which is no longer updated. If you never set the `capawesomeCapacitorSqliteIncludeRequery` variable, nothing changes for you.

If you did, rename the variable in your app's `variables.gradle` file. The build fails as long as the old variable is set:

```diff
ext {
-  capawesomeCapacitorSqliteIncludeRequery = true
+  capawesomeCapacitorSqliteIncludeBundledSqlite = true
}
```

The `requeryVersion` variable is no longer read. You can remove it.

You can also remove the JitPack repository from your project's `android/build.gradle` file, unless something else in your app still needs it:

```diff
allprojects {
    repositories {
        google()
        mavenCentral()
-       maven { url 'https://jitpack.io' }
    }
}
```

The version of the library is set by the `androidxSqliteVersion` variable.

Existing database files can still be opened, and the `androidExtensions` option of `open(...)` still loads your extension libraries. The following has changed:

- The SQLite version goes from `3.49.0` to `3.50.1`.
- The `LOCALIZED` collation is no longer available, and new databases no longer get an `android_metadata` table.
- `beginTransaction(...)` rejects if a transaction is already active on the database, as on iOS, Web and Electron. Previously nested calls were counted.
- `execute(...)` and `query(...)` reject `values` of an unsupported type. Previously `execute(...)` bound them as `NULL`.
- If an extension library is missing, `open(...)` rejects with the message of the system linker.
- `open(...)` rejects if `androidExtensions` lists the same library more than once, for example with two entry points.
- Messages of SQLite errors have another format, e.g. `Error code: 1, message: no such table: users`. The `data.sqliteCode` property is unchanged.
- New database files use a page size of 4096 bytes instead of 1024 and the `DELETE` journal mode instead of `TRUNCATE`.

### Variables

- On Android, the `androidxSqliteVersion` variable has been updated to `2.7.1`.
- On Android, the `androidxSqliteFrameworkAndroidVersion` variable has been updated to `2.7.1`.

### Error code

On iOS, `changeEncryptionKey(...)` no longer rejects with `UNIMPLEMENTED` when an option is missing or the database is not found. It now rejects with the message of the error and without a code, as on Android. These errors are mistakes in the call. If your app checks for `UNIMPLEMENTED` on this method, remove that check.

### `changeEncryptionKey(...)` without SQLCipher (Android)

On Android, `changeEncryptionKey(...)` now rejects if SQLCipher is not included, as on iOS. Previously the call resolved without changing anything.

### SQLCipher without the variable (Android)

On Android, the plugin now uses SQLCipher only if the `capawesomeCapacitorSqliteIncludeSqlcipher` variable is set to `true`. Previously it also used SQLCipher if your app added the `net.zetetic:sqlcipher-android` library in another way. If you did that, set the variable in your app's `variables.gradle` file:

```diff
ext {
+  capawesomeCapacitorSqliteIncludeSqlcipher = true
}
```

Otherwise the plugin uses the system SQLite, and `open(...)` rejects if an `encryptionKey` is passed.

## Version 0.5.x

### BLOB values (Web)

`query(...)` now returns BLOB values as `number[]` instead of `Uint8Array`, matching the `Value` type and the other platforms. Convert the value with `new Uint8Array(value)` if you need a typed array.

```diff
const { rows } = await Sqlite.query({ databaseId, statement: 'SELECT data FROM files' });
- const bytes = rows[0][0] as Uint8Array;
+ const bytes = new Uint8Array(rows[0][0] as number[]);
```

### Large integers (Web)

`query(...)` now returns integers outside the safe range of JavaScript numbers (±2^53 - 1) as `number` instead of `bigint`, like on Android, iOS and Electron. Such integers lose precision.

If you need the exact value (e.g. for 64-bit IDs), pass it as a string and read it as text:

```ts
await Sqlite.execute({
  databaseId,
  statement: 'INSERT INTO items (id) VALUES (?)',
  values: ['9007199254740993'],
});
const { rows } = await Sqlite.query({
  databaseId,
  statement: 'SELECT CAST(id AS TEXT) FROM items',
});
// rows[0][0] === '9007199254740993'
```

### Parameter types in `query(...)` (Android)

`query(...)` now binds the `values` with their type instead of converting them to strings. This only changes results where the type of a parameter matters, for example in expressions like `SELECT ? + 1` or in comparisons with columns without a type affinity.

If you relied on the previous behavior, pass the value as a string:

```diff
await Sqlite.query({
  databaseId,
  statement: "SELECT * FROM items WHERE json_extract(data, '$.code') = ?",
-  values: [42],
+  values: [String(42)],
});
```

### Boolean values in `execute(...)` (Android)

`execute(...)` now binds boolean `values` as `1` and `0` instead of `NULL`, like `query(...)` and the other platforms.

### Parameter types in `query(...)` (iOS)

`query(...)` now binds integer `values` as `INTEGER` instead of `REAL`. This only changes results where the type of a parameter matters, for example in `SELECT ? / 2`.

If you relied on the previous behavior, cast the value in the statement:

```diff
await Sqlite.query({
  databaseId,
-  statement: 'SELECT ? / 2',
+  statement: 'SELECT CAST(? AS REAL) / 2',
  values: [1],
});
```

### Unsupported values in `query(...)` (iOS)

`query(...)` now rejects `values` of an unsupported type, like `execute(...)` already did. Previously these values were bound as `NULL`.

Convert such values to a supported type before passing them, e.g. objects to JSON:

```diff
await Sqlite.query({
  databaseId,
  statement: 'SELECT * FROM users WHERE settings = ?',
-  values: [settings],
+  values: [JSON.stringify(settings)],
});
```

### Minimum Electron version (Electron)

The plugin now requires Electron 39 or later (Node.js 22.20), because it uses `node:sqlite` features that are not available in older versions.

### Parameter types (Electron)

`execute(...)` and `query(...)` now bind whole numbers as `INTEGER` instead of `REAL`, like on the other platforms. This only changes results where the type of a parameter matters, for example in `SELECT ? / 2` or when storing a number in a `TEXT` column (`'1'` instead of `'1.0'`). If you relied on the previous behavior, cast the value in the statement:

```diff
await Sqlite.query({
  databaseId,
-  statement: 'SELECT ? / 2',
+  statement: 'SELECT CAST(? AS REAL) / 2',
  values: [1],
});
```

### `execute(...)` results (Electron)

`execute(...)` now only returns `changes` for `INSERT`, `UPDATE` and `DELETE` statements and `rowId` for `INSERT` statements, like on the other platforms. Previously, both were returned for every statement.

### Electron Platform

Electron support has switched from [`@capacitor-community/electron`](https://github.com/capacitor-community/electron) to the [Capacitor Electron platform](https://capawesome.io/docs/sdks/capacitor/electron/) (`@capawesome/capacitor-electron`), which is actively maintained and offers better security and tooling. Follow the [migration guide](https://github.com/capawesome-team/capacitor-electron#migration) to continue using this plugin on Electron. No changes to your plugin calls are required.

**Attention**: Databases opened with a relative `path` are stored in Electron's `userData` directory, which is named after `productName` (or `name`, if `productName` is missing) in `electron/package.json`. The new `electron/package.json` sets `productName` to your `appName`, which `@capacitor-community/electron` used as `name` by default. If your old `electron/package.json` used a different `productName` or `name` (e.g. because you renamed it to package your app), set `productName` in the new `electron/package.json` to that value to keep using your existing databases, or move the database files to the new `userData` directory:

```diff
{
  "name": "my-app-electron",
+  "productName": "My App",
  ...
}
```

## Version 0.4.x

### SQLite.swift

The minimum required version of `SQLite.swift` on iOS has been updated from `0.15.4` to `0.15.5`.

### `SQLiteDBConnection.getVersion()`

The method now returns `{ version }` with the schema version of the database (`PRAGMA user_version`) instead of the version string of the SQLite library.

### `SQLiteDBConnection.execute(...)`

Every statement of the script is executed. Previously only the first statement ran on Android and iOS. A script with more than one statement runs in a transaction unless `transaction: false` is passed, so a script that is executed inside an explicit transaction, or that contains its own `BEGIN` and `COMMIT`, must pass `transaction: false`. `run(...)` rejects on a read-only connection, and the transaction methods reject on a closed connection.

### Read-only connections with a `version` (Android)

`open({ readOnly: true, version })` and a read-only `SQLiteDBConnection` now reject when the stored `user_version` of the database is lower than `version`, because the upgrade cannot be written. Previously Android ignored `readOnly` in this case, ran the upgrade and returned a writable connection. Open the database writable once to apply the upgrade, then open it read-only. `SQLiteDBConnection.open()` always sends its `version` (default `1`), so a read-only connection to a database that has never been opened with a version must be opened writable once.

## Version 0.3.x

### Electron Native Support

The plugin now uses native SQLite for Electron via the `node:sqlite` module. This change improves performance and reliability when using the plugin in Electron applications. Please note that this change may require you to migrate your existing databases if you were previously using the web implementation which relied on SQLite WASM and OPFS (Origin Private File System).

### `@sqlite.org/sqlite-wasm`

The minimum required version of `@sqlite.org/sqlite-wasm` is now `3.51.2-build2`. This version includes a new distribution structure that requires the following changes:

- The asset input path has changed from `node_modules/@sqlite.org/sqlite-wasm/sqlite-wasm/jswasm/` to `node_modules/@sqlite.org/sqlite-wasm/dist/`.
- The worker file has been renamed from `sqlite3-worker1-bundler-friendly.mjs` to `sqlite3-worker1.mjs`.

## Version 0.2.x

### Capacitor 8

This plugin now supports **Capacitor 8**. The minimum Android SDK version is **24** and the iOS deployment target is **15.0**. Ensure your project meets these requirements before upgrading.

### SQLite WASM Dependency

The `@sqlite.org/sqlite-wasm` dependency version is now restricted to `3.50.3-build1` or lower. Versions higher than `3.50.3-build1` are not supported due to an open bug report (see [sqlite/sqlite-wasm#123](https://github.com/sqlite/sqlite-wasm/issues/123)).

### Variables

- On Android, the `androidxSqliteVersion` variable has been updated to `2.6.2`.
- On Android, the `androidxSqliteFrameworkAndroidVersion` variable has been updated to `2.6.2`.
- On Android, the `netZeteticSqlcipherVersion` variable has been updated to `4.12.0`.

### Database Version Management

The default behavior for setting the database version has changed. If neither `version` nor `upgradeStatements` are provided when opening a database, no version will be set. This allows for greater flexibility in managing database versions manually. Previously, if you did not specify a `version` when opening a database, the default version was set to `1`.
