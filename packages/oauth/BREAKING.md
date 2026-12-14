# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 0.2.x](#version-02x)

## Version 0.2.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### `error.data.code` removed

Errors that the plugin rejects on the Web no longer repeat the error code in `error.data.code`. Read the code from `error.code`, as on Android and iOS. The `handleRedirectCallback(...)` method still passes the error of the provider in `error.data.code`.

### Android Gradle variables

This plugin no longer reads the following variable from your app's `variables.gradle` file:

- `appAuthVersion` (`net.openid:appauth`)

If you never set this variable, nothing changes for you. If you did, the plugin now ignores it and you can remove it, unless something else in your app still uses it.

If you need another version of the library, set it in your app's `android/app/build.gradle` file:

```groovy
dependencies {
    constraints {
        implementation('net.openid:appauth') {
            version {
                strictly '<version>'
            }
        }
    }
}
```

### CocoaPods

This plugin no longer supports CocoaPods on iOS, because new versions of its native SDK are no longer published to CocoaPods. Your app must use Swift Package Manager. See the [Capacitor documentation](https://capacitorjs.com/docs/ios/spm) for how to migrate your app from CocoaPods.

### `postLogoutRedirectUrl` is required

`logout(...)` now requires the `postLogoutRedirectUrl` option on all platforms. A call without it rejects. Before, the option was only required on iOS with `BrowserMode.External`.

Register a post-logout redirect URL at your provider and pass it to `logout(...)`. On Android and iOS it can be a URL with the custom scheme of your app, for example `com.example.app://oauth/logout`. On Android, a custom scheme must be the one that you set as `appAuthRedirectScheme`, and an `https` URL needs an App Links intent filter for its path. On the Web, it is a URL of your web app.

### Redirect URLs in the in-app browser on iOS

- An `https` `redirectUrl` or `postLogoutRedirectUrl` in the in-app browser now needs the `webcredentials` associated domain for its host. Without it, `login(...)` and `logout(...)` reject at once with the error code `USER_CANCELED` and no longer open the browser. On iOS below 17.4, they always reject at once. A rejected `logout(...)` does not end the session at the provider. Use `BrowserMode.External` for `https` redirect URLs.
- If the provider redirects to a URL that does not match `redirectUrl`, `login(...)` now rejects. Before, it never settled.

### iOS dependencies

If your app also uses another package that depends on AppAuth 2, Swift Package Manager can no longer resolve your app's dependencies. Update that package to a version that supports AppAuth 3. For example, Google Sign-In supports AppAuth 3 from version 10.0.0.
