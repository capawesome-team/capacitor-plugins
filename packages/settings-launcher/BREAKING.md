# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 9.x.x](#version-9xx)

## Version 9.x.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### Error codes

On Android, the `openAndroidSettings` method now rejects with `UNAVAILABLE` instead of `PAGE_NOT_SUPPORTED` if the device does not have the requested settings screen. The `PAGE_NOT_SUPPORTED` value has been removed from the `ErrorCode` enum. If your app checks for `PAGE_NOT_SUPPORTED`, check for `UNAVAILABLE` instead.

On Android, the `openAppSettings` and `openNotificationSettings` methods now reject with `UNAVAILABLE` instead of `OPEN_FAILED` if the device does not have the settings screen. On iOS, they now reject with `UNAVAILABLE` instead of `OPEN_FAILED` if the settings screen could not be opened. `OPEN_FAILED` stays for every other failure. If your app checks for `OPEN_FAILED` to detect one of these cases, check for `UNAVAILABLE` instead.
