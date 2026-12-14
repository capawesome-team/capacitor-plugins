# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 9.x.x](#version-9xx)
- [Version 8.x.x](#version-8xx)

## Version 9.x.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### Pedometer not available

All methods except `isAvailable()` now reject with the error code `UNAVAILABLE` if the device cannot count steps. This includes `stopMeasurementUpdates()`, `checkPermissions()` and `requestPermissions()`. Before, they rejected with an error message and no error code, or resolved. On Android, the permission prompt no longer shows in this case. Use `isAvailable()` to check for step counting before you call them.

On iOS, `isAvailable()` no longer rejects if the `NSMotionUsageDescription` key is missing in the `Info.plist` file.

On the Web, `checkPermissions()` and `requestPermissions()` now reject with the error code `UNIMPLEMENTED`. Before, they returned `denied`.

## Version 8.x.x

### Capacitor 8

This plugin now supports **Capacitor 8**. The minimum Android SDK version is **24** and the iOS deployment target is **15.0**. Ensure your project meets these requirements before upgrading.

### Automatic Permission Requests

The plugin now automatically requests permissions when calling plugin methods instead of throwing an error. If you need to check permission status beforehand, use the `checkPermissions()` method before invoking the methods.
