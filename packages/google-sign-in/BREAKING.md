# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 9.x.x](#version-9xx)

## Version 9.x.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### Error codes

On **Android**, `signIn(...)` now rejects with `SIGN_IN_CANCELED` only if the user canceled the sign-in flow. Google Play services also reports failures such as `[16] Account reauth failed.` (e.g. caused by a wrong SHA-1 fingerprint) as a cancellation. These failures now reject without an error code and keep the original error message. The error message of a user cancellation is now always `The user canceled the sign-in flow.`, as on iOS.

On **Android**, `signIn(...)` now rejects with `UNAVAILABLE` instead of `PROVIDER_CONFIGURATION_ERROR` if Credential Manager has no provider on the device, for example because Google Play services is missing. `signOut()` now rejects with `UNAVAILABLE` in the same case. Before, it rejected without a code. The `PROVIDER_CONFIGURATION_ERROR` value has been removed from the `ErrorCode` enum. If your app checks for `PROVIDER_CONFIGURATION_ERROR`, check for `UNAVAILABLE` instead.

### Parallel calls

On **Android** and **iOS**, a `signIn(...)` call that is made while another `signIn(...)` or `authorize(...)` call is still running now rejects. Before, it started a second sign-in flow.

### Android Gradle variables

This plugin no longer reads the following variables from your app's `variables.gradle` file:

- `googleIdVersion` (`com.google.android.libraries.identity.googleid:googleid`)
- `playServicesAuthVersion` (`com.google.android.gms:play-services-auth`)

If you never set these variables, nothing changes for you. If you did, the plugin now ignores them and you can remove them, unless something else in your app still uses them.

If you need another version of one of the libraries, set it in your app's `android/app/build.gradle` file:

```groovy
dependencies {
    constraints {
        implementation('com.google.android.libraries.identity.googleid:googleid') {
            version {
                strictly '<version>'
            }
        }
    }
}
```

### Variables

- On Android, the `androidxCredentialsVersion` variable has been updated to `1.6.0`.

### Android Dependencies

The plugin now uses version `22.0.0` of `com.google.android.gms:play-services-auth` and version `1.2.1` of `com.google.android.libraries.identity.googleid:googleid`. See the [release notes](https://developers.google.com/android/guides/releases) of Google Play services.

Version `22.0.0` of `play-services-auth` no longer contains the legacy Google Sign-In API. If another library in your app still uses this API, set version `21.6.0` of `com.google.android.gms:play-services-auth` with the snippet in [Android Gradle variables](#android-gradle-variables).

On Android, the `email` property in the result of `signIn(...)` can now be `null` if the ID token contains no email address. Before, it was always a string on Android.

### iOS Dependencies

The Google Sign-In SDK has been updated to version `10.1.0`. It uses AppAuth 3 and GTMAppAuth 6. If another package in your app needs an older major version of AppAuth or GTMAppAuth, the dependencies cannot be resolved. See the [release notes](https://github.com/google/GoogleSignIn-iOS/releases) of the Google Sign-In SDK.
