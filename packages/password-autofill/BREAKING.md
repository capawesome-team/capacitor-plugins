# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 9.x.x](#version-9xx)

## Version 9.x.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### Variables

- On Android, the `androidxCredentialsVersion` variable has been updated to `1.6.0`.

### Error codes

On Android, the `savePassword` method now rejects with `UNAVAILABLE` instead of `SAVE_FAILED` if Credential Manager is not available on the device. If your app checks for `SAVE_FAILED` in this case, check for `UNAVAILABLE` instead.
