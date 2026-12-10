# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 0.3.x](#version-03x)
- [Version 0.2.x](#version-02x)

## Version 0.3.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### Devices without haptic feedback

On Android and iOS, the `impact`, `notification`, `playPattern`, `selectionChanged`, `selectionEnd`, `selectionStart` and `vibrate` methods now reject with `UNAVAILABLE` on a device without haptic feedback. On Android, the same applies to `performAndroidHapticFeedback`. Before, these methods resolved without effect, except `playPattern` on iOS. On iOS, this affects every iPad, because iPads have no haptic hardware. On Android, it affects devices without a vibrator, which is common for tablets. `playAndroidComposition` already rejected with `UNAVAILABLE` on Android before. On Web, `selectionChanged`, `selectionEnd` and `selectionStart` now also reject with `UNAVAILABLE` in a browser without the Vibration API, as `impact`, `notification`, `playPattern` and `vibrate` already did.

On such a device, a call without a `catch` now ends in an unhandled error. With `await`, the code after the call no longer runs. Call `isAvailable()` once and skip the haptics calls if it resolves with `isAvailable: false`, or catch `UNAVAILABLE`.

## Version 0.2.x

### Milliseconds

All times and durations are now in milliseconds. `HapticEvent.time`, `HapticEvent.duration` and `HapticParameterCurveControlPoint.time` were in seconds before. Multiply existing values by `1000`.

### `performAndroidHapticFeedback(...)`

`performAndroidHaptic(...)` has been renamed to `performAndroidHapticFeedback(...)`, `PerformAndroidHapticOptions` to `PerformAndroidHapticFeedbackOptions` and `AndroidHapticType` to `AndroidHapticFeedbackType`.

### Error codes

The `PATTERN_PLAYBACK_FAILED` error code has been renamed to `PLAYBACK_FAILED`.
