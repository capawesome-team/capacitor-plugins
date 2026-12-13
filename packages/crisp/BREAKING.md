# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 0.2.x](#version-02x)

## Version 0.2.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### CocoaPods

This plugin no longer supports CocoaPods on iOS, because new versions of its native SDK are no longer published to CocoaPods. Your app must use Swift Package Manager. See the [Capacitor documentation](https://capacitorjs.com/docs/ios/spm) for how to migrate your app from CocoaPods.

### iOS Dependencies

The Crisp iOS SDK has been updated to version `3.1.2`. This version has a new chat interface, and the chatbox now supports audio and video calls that an operator starts. See the [release notes](https://github.com/crisp-im/crisp-sdk-ios/releases) of the Crisp iOS SDK.

The chat no longer starts if the `Info.plist` file of your app lacks the `NSCameraUsageDescription` or the `NSMicrophoneUsageDescription` key. Add the missing key to your `ios/App/App/Info.plist` file:

```xml
<key>NSMicrophoneUsageDescription</key>
<string>The app needs access to your microphone to send voice messages in the chat.</string>
```

### `error.data.code` removed

Errors that the plugin rejects on the Web no longer repeat the error code in `error.data.code`. Read the code from `error.code`, as on Android and iOS.

### Android Gradle variables

This plugin no longer reads the following variables from your app's `variables.gradle` file:

- `crispSdkVersion` (`im.crisp:crisp-sdk`)
- `firebaseMessagingVersion` (`com.google.firebase:firebase-messaging`)

If you never set these variables, nothing changes for you. If you did, the plugin now ignores them and you can remove them, unless something else in your app still uses them.

If you need another version of one of the libraries, set it in your app's `android/app/build.gradle` file:

```groovy
dependencies {
    constraints {
        implementation('im.crisp:crisp-sdk') {
            version {
                strictly '<version>'
            }
        }
    }
}
```
