# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 0.2.x](#version-02x)

## Version 0.2.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### CocoaPods

This plugin no longer supports CocoaPods on iOS, because new versions of its native SDK are no longer published to CocoaPods. Your app must use Swift Package Manager. See the [Capacitor documentation](https://capacitorjs.com/docs/ios/spm) for how to migrate your app from CocoaPods.

### IPv6 address collection

The Singular SDK now collects the IPv6 address of the device by default, on Android since version `12.17.0` and on iOS since version `12.16.0`. Check whether this changes the data disclosure of your app.

### Android Gradle variables

This plugin no longer reads the following variable from your app's `variables.gradle` file:

- `singularSdkVersion` (`com.singular.sdk:singular_sdk`)

If you never set this variable, nothing changes for you. If you did, the plugin now ignores it and you can remove it, unless something else in your app still uses it.

If you need another version of the library, set it in your app's `android/app/build.gradle` file:

```groovy
dependencies {
    constraints {
        implementation('com.singular.sdk:singular_sdk') {
            version {
                strictly '<version>'
            }
        }
    }
}
```
