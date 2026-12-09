# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 9.x.x](#version-9xx)

## Version 9.x.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### `isAvailable` on Web

On Web, the `isAvailable` method now resolves with `isAvailable: false` instead of rejecting with `UNIMPLEMENTED`. If your app catches this error, read `isAvailable` instead.

### `setIcon` and `resetIcon` on iOS

On iOS, the `setIcon` and `resetIcon` methods now reject with `UNAVAILABLE` instead of `ICON_NOT_FOUND` or `CHANGE_FAILED` if the system does not allow changing the app icon. Call `isAvailable` first or handle `UNAVAILABLE`.
