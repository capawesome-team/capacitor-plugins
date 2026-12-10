# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 0.2.x](#version-02x)

## Version 0.2.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### Android Gradle variables

This plugin no longer reads the following variable from your app's `variables.gradle` file:

- `playIntegrityVersion` (`com.google.android.play:integrity`)

If you never set this variable, nothing changes for you. If you did, the plugin now ignores it and you can remove it, unless something else in your app still uses it.

If you need another version of the library, set it in your app's `android/app/build.gradle` file:

```groovy
dependencies {
    constraints {
        implementation('com.google.android.play:integrity') {
            version {
                strictly '<version>'
            }
        }
    }
}
```

### `isAvailable` on Web

On Web, the `isAvailable` method now resolves with `isAvailable: false` instead of rejecting with `UNIMPLEMENTED`. If your app catches this error, read `isAvailable` instead.

### Error codes

On Android, the `prepareIntegrityToken` and `requestIntegrityToken` methods now reject with `UNAVAILABLE` if the Play Store or Google Play Services is missing or too old. This also covers every case that rejected with `API_NOT_AVAILABLE` before. Google uses that code too if the Play Integrity API is not turned on for the app in the Google Play Console. If you get `UNAVAILABLE` on a device with an up to date Play Store, check this setting. The following values have been removed from the `ErrorCode` enum:

- `API_NOT_AVAILABLE`
- `PLAY_SERVICES_NOT_FOUND`
- `PLAY_SERVICES_VERSION_OUTDATED`
- `PLAY_STORE_NOT_FOUND`
- `PLAY_STORE_VERSION_OUTDATED`

If your app checks for one of these values, check for `UNAVAILABLE` instead.
