# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 0.2.x](#version-02x)

## Version 0.2.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### Error codes

On Android, the `open` method now rejects with `UNAVAILABLE` instead of `NOT_SUPPORTED` if the device does not support PDF annotations. The `NOT_SUPPORTED` value has been removed from the `ErrorCode` enum. If your app checks for `NOT_SUPPORTED`, check for `UNAVAILABLE` instead.
