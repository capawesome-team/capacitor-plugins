# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 9.x.x](#version-9xx)
- [Version 8.x.x](#version-8xx)

## Version 9.x.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### Accelerometer not available

`getMeasurement()`, `startMeasurementUpdates()`, `stopMeasurementUpdates()`, `checkPermissions()` and `requestPermissions()` now reject with the error code `UNAVAILABLE` if the device has no accelerometer, or on the Web if the browser does not support it. Before, on Android and iOS, `getMeasurement()` and `startMeasurementUpdates()` rejected with an error message and no error code, `stopMeasurementUpdates()` did the same on iOS and resolved on Android, and `checkPermissions()` and `requestPermissions()` returned `granted`. On the Web, the first three already rejected with `UNAVAILABLE`, and `checkPermissions()` and `requestPermissions()` asked the browser for the permission state, which fails with a browser error in most of these browsers. Use `isAvailable()` to check for the accelerometer before you call them.

## Version 8.x.x

### Capacitor 8

This plugin now supports **Capacitor 8**. The minimum Android SDK version is **24** and the iOS deployment target is **15.0**. Ensure your project meets these requirements before upgrading.

### Automatic Permission Requests

The plugin now automatically requests permissions when calling plugin methods instead of throwing an error. If you need to check permission status beforehand, use the `checkPermissions()` method before invoking the methods.
