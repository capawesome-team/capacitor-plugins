# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 9.x.x](#version-9xx)
- [Version 8.x.x](#version-8xx)

## Version 9.x.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### Android Gradle variables

This plugin no longer reads the following variable from your app's `variables.gradle` file:

- `androidPlayReviewVersion` (`com.google.android.play:review`)

If you never set this variable, nothing changes for you. If you did, the plugin now ignores it and you can remove it, unless something else in your app still uses it.

If you need another version of the library, set it in your app's `android/app/build.gradle` file:

```groovy
dependencies {
    constraints {
        implementation('com.google.android.play:review') {
            version {
                strictly '<version>'
            }
        }
    }
}
```

### Error codes

- On Android, the `requestReview` method now rejects with `UNAVAILABLE` if no official Play Store app is installed. Before, it rejected without a code.
- On Android, the `openAppStore` method now rejects with `UNAVAILABLE` if neither a store app nor a browser can open the store page. Before, it rejected without a code.
- On iOS, the `openAppStore` method now rejects without a code if the App Store page could not be opened. Before, it resolved.

If your app handles these cases, check for `UNAVAILABLE` on Android and handle the rejection on iOS.

## Version 8.x.x

### Capacitor 8

This plugin now supports **Capacitor 8**. The minimum Android SDK version is **24** and the iOS deployment target is **15.0**. Ensure your project meets these requirements before upgrading.
