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

### `isAvailable` on Web

On Web, the `isAvailable` method now resolves with `isAvailable: false` instead of rejecting with an error if the browser does not provide `navigator.mediaDevices`. In such a browser, the `enable`, `disable`, `toggle` and `isEnabled` methods now reject with `UNAVAILABLE` instead of a `TypeError`. If your app catches the error of `isAvailable`, read the result instead.

### Devices without a torch

On Android and iOS, the `isEnabled` method now rejects with `UNAVAILABLE` on a device without a torch instead of resolving with `enabled: false`. On iOS, the `enable`, `disable` and `toggle` methods now reject with `UNAVAILABLE` on such a device instead of resolving. Call `isAvailable` first or handle `UNAVAILABLE`.

## Version 8.x.x

### Capacitor 8

This plugin now supports **Capacitor 8**. The minimum Android SDK version is **24** and the iOS deployment target is **15.0**. Ensure your project meets these requirements before upgrading.

### Variables

- On Android, the `androidxCameraCoreVersion` variable has been updated to `1.5.2`.
