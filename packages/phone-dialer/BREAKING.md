# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 0.2.x](#version-02x)

## Version 0.2.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### Error codes

On Android, the `dial` method no longer rejects with `DIAL_FAILED`. It rejects with `UNAVAILABLE` if the device has no phone dialer app. On iOS, nothing changes and the method still rejects with `DIAL_FAILED` if the phone dialer fails to open. `UNAVAILABLE` is the `ExceptionCode.Unavailable` code of `@capacitor/core`. If your app checks for `DIAL_FAILED` on Android, check for `UNAVAILABLE` instead.
