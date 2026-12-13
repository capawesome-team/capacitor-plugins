# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 0.2.x](#version-02x)

## Version 0.2.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### CocoaPods

This plugin no longer supports CocoaPods on iOS, because new versions of its native SDK are no longer published to CocoaPods. Your app must use Swift Package Manager. See the [Capacitor documentation](https://capacitorjs.com/docs/ios/spm) for how to migrate your app from CocoaPods.

### `error.data.code` removed

Errors that the plugin rejects on the Web no longer repeat the error code in `error.data.code`. Read the code from `error.code`, as on Android and iOS.

### Android Gradle variables

This plugin no longer reads the following variable from your app's `variables.gradle` file:

- `intercomSdkVersion` (`io.intercom.android:intercom-sdk-base`)

If you never set this variable, nothing changes for you. If you did, the plugin now ignores it and you can remove it, unless something else in your app still uses it.

If you need another version of the library, set it in your app's `android/app/build.gradle` file:

```groovy
dependencies {
    constraints {
        implementation('io.intercom.android:intercom-sdk-base') {
            version {
                strictly '<version>'
            }
        }
    }
}
```
