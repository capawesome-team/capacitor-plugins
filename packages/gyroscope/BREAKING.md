# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 0.2.x](#version-02x)

## Version 0.2.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### Devices without a gyroscope

On Android and iOS, all methods except `isAvailable` now reject with `UNAVAILABLE` on a device without a gyroscope. Before, `checkPermissions` and `requestPermissions` resolved with `granted`, `stopMeasurementUpdates` resolved on Android, and the other methods rejected without a code. On Web, `checkPermissions` and `requestPermissions` now reject with `UNAVAILABLE` instead of a `TypeError` in a browser without the Gyroscope API. On Web, `getMeasurement` now rejects with `UNAVAILABLE` if the sensor cannot be started and with an `Error` for other sensor errors, instead of the raw error event. Call `isAvailable` first or handle `UNAVAILABLE`.
