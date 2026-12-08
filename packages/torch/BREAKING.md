# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 9.x.x](#version-9xx)
- [Version 8.x.x](#version-8xx)

## Version 9.x.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### Variables

- On Android, the `androidxCameraCoreVersion` variable has been updated to `1.7.0`.

### `isAvailable` and `isEnabled` on Web

On Web, the `isEnabled` method now resolves with `enabled: false` instead of rejecting with `UNAVAILABLE` if the browser does not support the torch. The `isAvailable` method now resolves with `available: false` instead of rejecting with an error if the browser does not provide `navigator.mediaDevices`. In such a browser, the `enable`, `disable` and `toggle` methods now reject with `UNAVAILABLE` instead of a `TypeError`. If your app catches the errors of `isAvailable` or `isEnabled`, read the result instead.

## Version 8.x.x

### Capacitor 8

This plugin now supports **Capacitor 8**. The minimum Android SDK version is **24** and the iOS deployment target is **15.0**. Ensure your project meets these requirements before upgrading.

### Variables

- On Android, the `androidxCameraCoreVersion` variable has been updated to `1.5.2`.
