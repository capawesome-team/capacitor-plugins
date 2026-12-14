# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 9.x.x](#version-9xx)
- [Version 8.x.x](#version-8xx)

## Version 9.x.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### Error code and `isAvailable()`

On Android, `checkPermissions()`, `getLanguages()`, `isListening()`, `requestPermissions()`, `startListening(...)` and `stopListening(...)` now reject with `UNAVAILABLE` when the device has no speech recognition service. Before, none of them rejected with a code in this case.

On Web, `checkPermissions()`, `isListening()`, `requestPermissions()` and `stopListening(...)` now reject with `UNAVAILABLE` when the browser does not support speech recognition. Before, they resolved.

On Android, `getOnDeviceLanguages()`, `downloadOnDeviceLanguage(...)` and `startListening(...)` with `requireOnDeviceRecognition` now reject with `UNAVAILABLE` when the device does not support on-device speech recognition. On iOS, the same applies to `getOnDeviceLanguages()`, `downloadOnDeviceLanguage(...)` and `startListening(...)` with `useSpeechTranscriber` below iOS 26. Before, these methods rejected without a code.

If your app handles these cases, check for `UNAVAILABLE`. Call `isAvailable()` first to find out whether speech recognition works on the device.

On iOS, `isAvailable()` no longer rejects when the `NSSpeechRecognitionUsageDescription` or `NSMicrophoneUsageDescription` key is missing in the `Info.plist` file. Add both keys before you call the other methods.

## Version 8.x.x

### Capacitor 8

This plugin now supports **Capacitor 8**. The minimum Android SDK version is **24** and the iOS deployment target is **15.0**. Ensure your project meets these requirements before upgrading.

### Automatic Permission Requests

The plugin now automatically requests permissions when calling plugin methods instead of throwing an error. If you need to check permission status beforehand, use the `checkPermissions()` method before invoking the methods.

### Default Language

On iOS, the default value for the `language` option has changed from `Locale.current` to `Locale.preferredLanguages`. This change improves language detection based on user preferences. If your application relies on the previous behavior, you may need to explicitly set the `language` option when invoking speech recognition features.
