# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 0.2.x](#version-02x)

## Version 0.2.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### Error codes

On Android and iOS, the `dial` method no longer rejects with `DIAL_FAILED`. It rejects with `UNAVAILABLE` if the phone dialer could not be opened, for example if the device has no phone dialer app. `UNAVAILABLE` is the `ExceptionCode.Unavailable` code of `@capacitor/core`. The `ErrorCode` enum has been removed, since no method uses it. If your app checks for `DIAL_FAILED`, check for `UNAVAILABLE` instead and remove all references to `ErrorCode`.
