# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 0.3.x](#version-03x)
- [Version 0.2.x](#version-02x)

## Version 0.3.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### Android Gradle variables

This plugin no longer reads the following variable from your app's `variables.gradle` file:

- `realtimekitUiVersion` (`com.cloudflare.realtimekit:ui-android`)

If you never set this variable, nothing changes for you. If you did, the plugin now ignores it and you can remove it, unless something else in your app still uses it.

If you need another version of the library, set it in your app's `android/app/build.gradle` file:

```groovy
dependencies {
    constraints {
        implementation('com.cloudflare.realtimekit:ui-android') {
            version {
                strictly '<version>'
            }
        }
    }
}
```

### RealtimeKit SDKs 3

The RealtimeKit SDKs have been updated to version 3 on Android and iOS. This changes the following for your app:

- The SDKs no longer support Dyte. Meetings and participant tokens that still use Dyte no longer work. Move them to Cloudflare RealtimeKit.
- The server no longer provides meeting plugins such as the whiteboard, and this plugin does not declare any. They are no longer available in the meeting.
- Since SDK version 3.1.0, the SDK asks for the microphone or camera permission when a user unmutes audio or video in a meeting that you started with `enableAudio` or `enableVideo` set to `false`. Before, the button was disabled in this case.
- On iOS, the SDKs moved to the repositories [`cloudflare/realtimekit-ios-core`](https://github.com/cloudflare/realtimekit-ios-core) and [`cloudflare/realtimekit-ios-ui`](https://github.com/cloudflare/realtimekit-ios-ui). If your Xcode project adds one of the old `dyte-in` packages itself, replace it with the new repository at version `3.3.0`.

## Version 0.2.x

### Capacitor 8

This plugin now supports **Capacitor 8**. The minimum Android SDK version is **24** and the iOS deployment target is **15.0**. Ensure your project meets these requirements before upgrading.

### Variables

- On Android, the `realtimekitUiVersion` variable has been updated to `0.3.1`.
