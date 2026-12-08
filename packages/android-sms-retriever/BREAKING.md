# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 9.x.x](#version-9xx)

## Version 9.x.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### Google Play services

On Android, the `com.google.android.gms:play-services-auth` library has been updated to version `22.0.0`. This version no longer contains the legacy Google Sign-In API. If another library in your app still uses this API, set version `21.6.0` of the library in your app's `android/app/build.gradle` file, as shown under [Android Gradle variables](#android-gradle-variables).

### Android Gradle variables

This plugin no longer reads the following variables from your app's `variables.gradle` file:

- `playServicesAuthVersion` (`com.google.android.gms:play-services-auth`)
- `playServicesAuthApiPhoneVersion` (`com.google.android.gms:play-services-auth-api-phone`)

If you never set these variables, nothing changes for you. If you did, the plugin now ignores them and you can remove them, unless something else in your app still uses them.

If you need another version of one of the libraries, set it in your app's `android/app/build.gradle` file:

```groovy
dependencies {
    constraints {
        implementation('com.google.android.gms:play-services-auth') {
            version {
                strictly '<version>'
            }
        }
    }
}
```
