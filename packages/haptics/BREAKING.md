# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 0.3.x](#version-03x)
- [Version 0.2.x](#version-02x)

## Version 0.3.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

## Version 0.2.x

### Milliseconds

All times and durations are now in milliseconds. `HapticEvent.time`, `HapticEvent.duration` and `HapticParameterCurveControlPoint.time` were in seconds before. Multiply existing values by `1000`.

### `performAndroidHapticFeedback(...)`

`performAndroidHaptic(...)` has been renamed to `performAndroidHapticFeedback(...)`, `PerformAndroidHapticOptions` to `PerformAndroidHapticFeedbackOptions` and `AndroidHapticType` to `AndroidHapticFeedbackType`.

### Error codes

The `PATTERN_PLAYBACK_FAILED` error code has been renamed to `PLAYBACK_FAILED`.
