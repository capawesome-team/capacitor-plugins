# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 0.2.x](#version-02x)

## Version 0.2.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### Android variables

The `kotlinVersion` variable is no longer used, because the Android Gradle Plugin now compiles Kotlin itself. The plugin ignores the variable if your app still sets it in its `variables.gradle` file.

### `isAvailable()`

On Web, `isAvailable()` now resolves with `isAvailable: false` and the reason `not-supported`. Before, it rejected with `UNIMPLEMENTED`. If your app catches this error, you can remove that code.

### Error code

On Android, `installHealthConnect()` now rejects with `UNAVAILABLE` on Android 8, which Health Connect does not support. Before, it opened the Play Store and resolved. Check `isAvailable()` before you call this method.
