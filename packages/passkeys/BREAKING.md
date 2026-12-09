# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 9.x.x](#version-9xx)

## Version 9.x.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### Variables

- On Android, the `androidxCredentialsVersion` variable has been updated to `1.6.0`.

### `error.data.code` removed

Errors that the plugin rejects on the Web no longer repeat the error code in `error.data.code`. Read the code from `error.code`, as on Android and iOS.

### Error codes

- On Android, the `createPasskey` and `getPasskey` methods now reject with `UNAVAILABLE` if the device runs Android 8.1 or lower.
- On Android, the `createPasskey` and `getPasskey` methods now reject with `UNAVAILABLE` instead of `NOT_SUPPORTED` if Credential Manager is not available on the device.
- On Web, the `createPasskey` and `getPasskey` methods now reject with `UNAVAILABLE` instead of `NOT_SUPPORTED` if the browser does not support WebAuthn.

If your app checks for `NOT_SUPPORTED` in these cases, check for `UNAVAILABLE` instead. `NOT_SUPPORTED` is now only used on Web if the browser does not support the requested options.
