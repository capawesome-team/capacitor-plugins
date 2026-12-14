# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 9.x.x](#version-9xx)
- [Version 8.x.x](#version-8xx)

## Version 9.x.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### Variables

- On Android, the `androidMediaVersion` variable has been updated to `1.8.0`.

### Error code

On Web, the `setSeekOffset(...)` method now rejects with `UNIMPLEMENTED` instead of `UNAVAILABLE`. If your app checks for `UNAVAILABLE` on this method, check for `UNIMPLEMENTED` instead.

On Android, the `setCameraActive(...)` and `setMicrophoneActive(...)` methods now reject with `UNIMPLEMENTED`. Before, they rejected without a code.

On Web, the `setCameraActive(...)` and `setMicrophoneActive(...)` methods now reject with `UNAVAILABLE` when the browser does not support them. Before, they rejected with a browser error. If your app handles this case, check for `UNAVAILABLE` instead.

## Version 8.x.x

### Capacitor 8

This plugin now supports **Capacitor 8**. The minimum Android SDK version is **24** and the iOS deployment target is **15.0**. Ensure your project meets these requirements before upgrading.

### Error code

On iOS, the `setCameraActive` and `setMicrophoneActive` methods now return `UNIMPLEMENTED` instead of `UNAVAILABLE`.
