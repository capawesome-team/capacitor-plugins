# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 0.6.x](#version-06x)
- [Version 0.5.x](#version-05x)

## Version 0.6.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### Variables

- On Android, the `androidxBiometricVersion` variable has been updated to `1.4.0`.

### `isAvailable()`

On Web, `isAvailable()` now resolves with `isAvailable: false`. Before, it rejected with `UNIMPLEMENTED`. If your app catches this error, you can remove that code.

## Version 0.5.x

### Capacitor 8

This plugin now supports **Capacitor 8**. The minimum Android SDK version is **24** and the iOS deployment target is **15.0**. Ensure your project meets these requirements before upgrading.
