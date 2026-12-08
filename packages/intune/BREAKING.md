# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 0.2.x](#version-02x)

## Version 0.2.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **18.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### iOS 18

The Microsoft Intune App SDK for iOS has been updated to version 22, which requires iOS 18 and Xcode 27. Set the deployment target of your app to **18.0** or later in Xcode. If you use CocoaPods, also set `platform :ios, '18.0'` in your `ios/App/Podfile`.

If you use Swift Package Manager, also set `experimental.ios.spm.swiftToolsVersion` to `6.0` or higher in your Capacitor configuration file and run `npx cap sync`. Each iOS version needs a minimum Swift tools version: iOS 18 needs `6.0`, iOS 26 needs `6.2` and iOS 27 needs `6.4`. This option is experimental in Capacitor. It only changes the `ios/App/CapApp-SPM/Package.swift` file that the Capacitor CLI generates for your app, not any plugin.

### Android Gradle variables

This plugin no longer reads the following variables from your app's `variables.gradle` file:

- `intuneMamSdkVersion` (`com.microsoft.intune.mam:Microsoft.Intune.MAM.SDK`)
- `msalVersion` (`com.microsoft.identity.client:msal`)

If you never set these variables, nothing changes for you. If you did, the plugin now ignores them and you can remove them, unless something else in your app still uses them.

If you need another version of one of the libraries, set it in your app's `android/app/build.gradle` file:

```groovy
dependencies {
    constraints {
        implementation('com.microsoft.intune.mam:Microsoft.Intune.MAM.SDK') {
            version {
                strictly '<version>'
            }
        }
    }
}
```
