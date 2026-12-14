# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 9.x.x](#version-9xx)
- [Version 8.x.x](#version-8xx)

## Version 9.x.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### Barometer not available

`getMeasurement()`, `startMeasurementUpdates()`, `stopMeasurementUpdates()`, `checkPermissions()` and `requestPermissions()` now reject with the error code `UNAVAILABLE` if the device has no barometer. Before, `stopMeasurementUpdates()` resolved, `checkPermissions()` resolved on iOS, and the other methods rejected with an error message and no error code. Use `isAvailable()` to check for the barometer before you call them.

### `isAvailable()` without usage description

On iOS, `isAvailable()` no longer rejects if the `NSMotionUsageDescription` key is missing in the `Info.plist` file. It now resolves with the availability of the barometer. The other methods still need the key.

## Version 8.x.x

### Capacitor 8

This plugin now supports **Capacitor 8**. The minimum Android SDK version is **24** and the iOS deployment target is **15.0**. Ensure your project meets these requirements before upgrading.
