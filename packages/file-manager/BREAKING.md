# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 0.2.x](#version-02x)

## Version 0.2.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### `error.data.code` removed

Errors no longer repeat the error code in `error.data.code`. This applies to the Web and to `readFileAsBlob(...)` on Android and iOS. Read the code from `error.code`.

### Error code

On Web, the following methods now reject with `UNIMPLEMENTED` instead of `UNAVAILABLE`: `getFileChecksum(...)`, `getPersistedDirectories()`, `persistDirectoryAccess(...)` and `releaseDirectoryAccess(...)`. If your app checks for `UNAVAILABLE` on these methods, check for `UNIMPLEMENTED` instead.

On Web, the following methods now reject with `UNAVAILABLE` when the browser does not support the origin private file system: `appendFile(...)`, `clearCache()`, `clearDirectory(...)`, `copyDirectory(...)`, `copyFile(...)`, `createDirectory(...)`, `deleteDirectory(...)`, `deleteFile(...)`, `exists(...)`, `getAppStorageInfo()`, `getDirectorySize(...)`, `getMetadata(...)`, `moveDirectory(...)`, `moveFile(...)`, `readDirectory(...)`, `readFile(...)`, `readFileAsBlob(...)`, `truncateFile(...)` and `writeFile(...)`. `getAppStorageInfo()` and `getDeviceStorageInfo()` also reject with `UNAVAILABLE` when the browser cannot estimate the storage. Before, these methods rejected with a browser error. If your app handles this case, check for `UNAVAILABLE` instead.
