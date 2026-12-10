# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 0.2.x](#version-02x)

## Version 0.2.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### Error codes

If no `app` is set, the `navigate` method now rejects with `UNAVAILABLE` instead of `LAUNCH_FAILED` if nothing on the device can handle the request. If `app` is set, nothing changes. `UNAVAILABLE` is the `ExceptionCode.Unavailable` code of `@capacitor/core`. If your app calls `navigate` without `app` and checks for `LAUNCH_FAILED`, check for `UNAVAILABLE` instead.
