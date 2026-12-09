# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 0.2.x](#version-02x)

## Version 0.2.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### Error codes

On iOS, the `openSettings` method now rejects with `UNAVAILABLE` if the settings page could not be opened. Before, it resolved. `UNAVAILABLE` is the `ExceptionCode.Unavailable` code of `@capacitor/core`.
