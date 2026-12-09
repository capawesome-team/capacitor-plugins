# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 0.2.x](#version-02x)

## Version 0.2.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### Error codes

On Android and iOS, the `navigate` method now rejects with `UNAVAILABLE` instead of `APP_NOT_AVAILABLE` if the app set in `app` is not installed. On iOS, this also happens if the URL scheme of the app is missing from `LSApplicationQueriesSchemes`, so make sure to add the schemes as described in the README. `APP_NOT_AVAILABLE` now only means that the platform does not support the requested app, for example Apple Maps on Android.

On Android and iOS, the `navigate` method now also rejects with `UNAVAILABLE` instead of `LAUNCH_FAILED` if no app on the device can handle the request. On iOS, this also happens if Apple Maps could not be opened with coordinates. Before, the method resolved in this case. `LAUNCH_FAILED` is now only used on iOS if no valid URL could be built from the options.

`UNAVAILABLE` is the `ExceptionCode.Unavailable` code of `@capacitor/core`. If your app checks for `APP_NOT_AVAILABLE` to detect a missing app, or for `LAUNCH_FAILED`, check for `UNAVAILABLE` instead.

### Apple Maps detection

On iOS, the `getAvailableApps` method now lists Apple Maps only if it is installed. To detect it, add the `maps` URL scheme to the `LSApplicationQueriesSchemes` array in the `Info.plist` file of your app, as described in the README. Without this entry, Apple Maps is no longer listed. The `navigate` method can still open Apple Maps without it.
