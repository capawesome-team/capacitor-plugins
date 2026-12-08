# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 0.2.x](#version-02x)

## Version 0.2.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### Error code

On Web, the `getBatteryLevel` and `getBatteryState` methods now return `UNAVAILABLE` instead of `UNIMPLEMENTED` if the browser does not support the Battery Status API. If your app checks for `UNIMPLEMENTED`, check for `UNAVAILABLE` instead.
