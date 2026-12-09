# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 0.2.x](#version-02x)

## Version 0.2.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### Android Gradle variables

This plugin no longer reads the following variable from your app's `variables.gradle` file:

- `androidPlayServicesBaseVersion` (`com.google.android.gms:play-services-base`)

If you never set this variable, nothing changes for you. If you did, the plugin now ignores it and you can remove it, unless something else in your app still uses it.

If you need another version of the library, set it in your app's `android/app/build.gradle` file:

```groovy
dependencies {
    constraints {
        implementation('com.google.android.gms:play-services-base') {
            version {
                strictly '<version>'
            }
        }
    }
}
```

### `isAvailable` on iOS and Web

On iOS and Web, the `isAvailable` method now resolves with `isAvailable: false` instead of rejecting with `UNIMPLEMENTED`. If your app catches this error, read `isAvailable` instead. `Capacitor.isPluginAvailable('GooglePlayServices')` now returns `true` on iOS and Web. If your app uses it to find out whether the plugin works, check the platform with `Capacitor.getPlatform()` instead.

### Error codes

On Android, the `makeAvailable` method now rejects with `UNAVAILABLE` if Google Play Services is still missing, outdated or disabled when the user returns from the system dialog, or at once if the installation is invalid. Before, it rejected without a code. If your app handles this error, check for `UNAVAILABLE`.
