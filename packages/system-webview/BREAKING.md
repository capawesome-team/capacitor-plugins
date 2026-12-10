# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 0.2.x](#version-02x)

## Version 0.2.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### Variables

- On Android, the `androidxWebkitVersion` variable has been updated to `1.17.1`.

### Error codes

The `openAppStore` method now rejects with `UNAVAILABLE` instead of `OPEN_FAILED` if neither a store app nor a browser can open the store page. The `OPEN_FAILED` value has been removed from the `ErrorCode` enum. If your app checks for `OPEN_FAILED`, check for `UNAVAILABLE` instead.
