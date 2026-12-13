# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 0.2.x](#version-02x)

## Version 0.2.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### CocoaPods

This plugin no longer supports CocoaPods on iOS, because new versions of its native SDK are no longer published to CocoaPods. Your app must use Swift Package Manager. See the [Capacitor documentation](https://capacitorjs.com/docs/ios/spm) for how to migrate your app from CocoaPods.

### Google Play Billing Library

On Android, the Superwall SDK has been updated to version `2.11.0`. Since version `2.8.0`, the SDK uses version `9.1.0` of the Google Play Billing Library. If another library in your app uses an older version of the Google Play Billing Library, Gradle now picks version `9.1.0` for it as well. See the [migration guide](https://developer.android.com/google/play/billing/migrate-gpblv9) for the changes of the library.

### IP address collection

Since version `2.9.0`, the Superwall Android SDK collects the public IP address of the device for apps that use the Superwall MMP or set an AppsFlyer ID. Check whether this changes the data safety form of your app.

### Android variables

The `kotlin_version` variable is no longer used, because the Android Gradle Plugin now compiles Kotlin itself. The plugin ignores the variable if your app still sets it.

The `androidxCoreKtxVersion` variable is replaced by `androidxCoreVersion`, because the plugin now depends on `androidx.core:core` and no longer on `androidx.core:core-ktx`. If your app sets `androidxCoreKtxVersion` in its `variables.gradle` file, rename it.

This plugin no longer reads the following variable from your app's `variables.gradle` file:

- `superwallAndroidVersion` (`com.superwall.sdk:superwall-android`)

If you never set this variable, nothing changes for you. If you did, the plugin now ignores it and you can remove it, unless something else in your app still uses it.

If you need another version of the library, set it in your app's `android/app/build.gradle` file:

```groovy
dependencies {
    constraints {
        implementation('com.superwall.sdk:superwall-android') {
            version {
                strictly '<version>'
            }
        }
    }
}
```
