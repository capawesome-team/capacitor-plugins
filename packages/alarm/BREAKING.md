# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 0.2.x](#version-02x)

## Version 0.2.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### `isAvailable` on Web

On Web, the `isAvailable` method now resolves with `isAvailable: false` instead of rejecting with `UNIMPLEMENTED`. If your app catches this error, read `isAvailable` instead.

### Error codes

On Android, the `createAlarm`, `createTimer` and `openAlarms` methods now reject with `UNAVAILABLE` instead of `NO_CLOCK_APP` if no clock app is installed. The `NO_CLOCK_APP` value has been removed from the `ErrorCode` enum. If your app checks for `NO_CLOCK_APP`, check for `UNAVAILABLE` instead.
