# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 9.x.x](#version-9xx)

## Version 9.x.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### Error codes

On **Android**, `signIn(...)` now rejects with `SIGN_IN_CANCELED` only if the user canceled the sign-in flow. Google Play services also reports failures such as `[16] Account reauth failed.` (e.g. caused by a wrong SHA-1 fingerprint) as a cancellation. These failures now reject without an error code and keep the original error message. The error message of a user cancellation is now always `The user canceled the sign-in flow.`, as on iOS.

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
