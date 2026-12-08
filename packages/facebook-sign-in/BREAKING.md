# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 0.2.x](#version-02x)

## Version 0.2.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### `error.data.code` removed

Errors that the plugin rejects on the Web no longer repeat the error code in `error.data.code`. Read the code from `error.code`, as on Android and iOS.

### Android Gradle variables

This plugin no longer reads the following variable from your app's `variables.gradle` file:

- `facebookLoginVersion` (`com.facebook.android:facebook-login`)

If you never set this variable, nothing changes for you. If you did, the plugin now ignores it and you can remove it, unless something else in your app still uses it.

If you need another version of the library, set it in your app's `android/app/build.gradle` file:

```groovy
dependencies {
    constraints {
        implementation('com.facebook.android:facebook-login') {
            version {
                strictly '<version>'
            }
        }
    }
}
```

### iOS Dependencies

The Facebook SDK is now limited to version `18.0.x` on iOS. Swift Package Manager and CocoaPods resolve version `18.0.3`. Versions `18.1.0` to `19.0.1` of the Facebook SDK can stop an app from starting on iOS versions before iOS 26 after an App Store update, see the [changelog](https://github.com/facebook/facebook-ios-sdk/blob/main/CHANGELOG.md) of the Facebook SDK. This changes two things for your app:

- Your app goes back from version `18.1.x` to version `18.0.3` of the Facebook SDK and loses the changes and fixes of version `18.1`, for example Limited Login Refresh.
- If your app or another package needs a newer version of the Facebook SDK, the dependencies cannot be resolved.
