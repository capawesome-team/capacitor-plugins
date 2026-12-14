# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 0.2.x](#version-02x)

## Version 0.2.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### Coarse location on Android

On Android, the Google Mobile Ads SDK has been updated to version `1.7.0`. Since this version, the SDK collects the coarse location for ad requests by default if the user has granted your app the `ACCESS_COARSE_LOCATION` permission. See [Collect coarse location](https://developers.google.com/admob/android/next-gen/targeting#collect_coarse_location) to learn more.

### Android Gradle variables

This plugin no longer reads the following variables from your app's `variables.gradle` file:

- `adsMobileSdkVersion` (`com.google.android.libraries.ads.mobile.sdk:ads-mobile-sdk`)
- `userMessagingPlatformVersion` (`com.google.android.ump:user-messaging-platform`)

If you never set these variables, nothing changes for you. If you did, the plugin now ignores them and you can remove them, unless something else in your app still uses them.

If you need another version of one of the libraries, set it in your app's `android/app/build.gradle` file:

```groovy
dependencies {
    constraints {
        implementation('com.google.android.libraries.ads.mobile.sdk:ads-mobile-sdk') {
            version {
                strictly '<version>'
            }
        }
    }
}
```
