# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 0.6.x](#version-06x)
- [Version 0.5.x](#version-05x)
- [Version 0.4.x](#version-04x)
- [Version 0.3.x](#version-03x)

## Version 0.6.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### Android Gradle variables

This plugin no longer reads the following variable from your app's `variables.gradle` file:

- `androidPlayAgeSignalsVersion` (`com.google.android.play:age-signals`)

If you never set this variable, nothing changes for you. If you did, the plugin now ignores it and you can remove it, unless something else in your app still uses it.

If you need another version of the library, set it in your app's `android/app/build.gradle` file:

```groovy
dependencies {
    constraints {
        implementation('com.google.android.play:age-signals') {
            version {
                strictly '<version>'
            }
        }
    }
}
```

### Error codes

The plugin now rejects with `UNAVAILABLE` (`ExceptionCode.Unavailable` of `@capacitor/core`) if the device cannot run the called method:

- On Android, if the Play Store app or Play Services is missing or too old, or if the Play Age Signals API does not support the device. This affects the `getAgeRange()`, `getRegulatoryRequirements()` and `requestAgeRange(...)` methods. They used to reject with `API_NOT_AVAILABLE`, `NOT_SUPPORTED`, `PLAY_SERVICES_NOT_FOUND`, `PLAY_SERVICES_VERSION_OUTDATED`, `PLAY_STORE_NOT_FOUND` or `PLAY_STORE_VERSION_OUTDATED`.
- On iOS, if the iOS version is too old for the method. This affects the `getRegulatoryRequirements()`, `requestAgeRange(...)` and `showSignificantUpdateAcknowledgment(...)` methods. They used to reject with `NOT_SUPPORTED`. If the app was built with an Xcode version below 26.4, `showSignificantUpdateAcknowledgment(...)` now rejects without an error code.

The `NOT_SUPPORTED`, `PLAY_SERVICES_NOT_FOUND`, `PLAY_SERVICES_VERSION_OUTDATED`, `PLAY_STORE_NOT_FOUND` and `PLAY_STORE_VERSION_OUTDATED` values have been removed from the `ErrorCode` enum. If your app checks for one of these codes, check for `UNAVAILABLE` instead. `API_NOT_AVAILABLE` is now only used on iOS. If your app checks for it, check for `UNAVAILABLE` on Android and keep the check for `API_NOT_AVAILABLE` on iOS.

The fake manager methods `setNextAgeSignalsException(...)`, `setNextApplicableAgeFeaturesException(...)` and `setNextRequestAgeSignalsAccessException(...)` no longer accept the removed codes or `API_NOT_AVAILABLE`. These failures can no longer be simulated with the fake manager.

## Version 0.5.x

### Play Age Signals 0.0.4

On Android, this plugin now uses version `0.0.4` of the Play Age Signals library. Google has removed the `userStatus` field from the API and split it into two independent fields, and has introduced a separate step to request access to the age signals. The API of this plugin has been redesigned accordingly.

### Methods

- The `checkAgeSignals(...)` method has been renamed to `requestAgeRange(...)`. On Android, it now requests access to the age signals first and only reads the age range if the user has shared it.
- The `checkEligibility()` method has been replaced by the `getRegulatoryRequirements()` method. The `isEligible` property has been renamed to `ageAssuranceRequired` and the result contains the new `regulatoryFeatures` property.
- The new `getAgeRange()` method reads the age range without showing a prompt. Use it to poll for changes.
- The new `isAvailable()` method checks whether age signals are available on the device.
- The new `showSignificantUpdateAcknowledgment(...)` method shows the system interface to acknowledge a significant change of the app.
- The new `setNextAgeSignalsAccessResult(...)` and `setNextRequestAgeSignalsAccessException(...)` methods configure the fake manager for the access request.
- The `setUseFakeManager(...)` method now rejects with `FAKE_MANAGER_NOT_ALLOWED` if the app is not debuggable. The fake manager allows age signals to be forged, so it must not be reachable in a release build.

### Results

- The `ageLower` and `ageUpper` properties have been renamed to `lowerBound` and `upperBound` and have been moved into the new `ageRange` property.
- The `ageRangeDeclaration` property has been moved into the new `ageRange` property.
- The `mostRecentApprovalDate` property has been renamed to `approvalDate` and has been moved into the new `significantChange` property. The value is now formatted as an ISO 8601 string.
- The `userStatus` property has been removed. Use the new `status` property to determine whether the user has shared their age range, the new `ageRange.ageRangeSource` property to determine how the age range was established, and the new `significantChange.status` property to determine the parental approval state.

### Enums

- The `UserStatus` enum has been removed. Use the new `AgeRangeStatus`, `AgeRangeSource` and `SignificantChangeStatus` enums instead.
- The `AgeRangeDeclaration` enum has six new values. Make sure to handle them.
- The `ErrorCode` enum has the new values `FAKE_MANAGER_NOT_ALLOWED`, `FAKE_MANAGER_NOT_ENABLED`, `INVALID_REQUEST`, `NOT_SUPPORTED` and `PRESENTATION_CONTEXT_UNAVAILABLE`.

### Options

- The `ageGates` array may now contain 1 to 3 ages. It previously had to contain 2 to 3 ages.

### Error handling

On Android, the error codes returned by the Play Age Signals library were never mapped, so every error was rejected with the raw message of the library. This has been fixed. Make sure your error handling does not rely on the previous messages.

### Variables

- On Android, the `androidPlayAgeSignalsVersion` variable has been updated to `0.0.4`.

## Version 0.4.x

### Variables

- On Android, the `androidPlayAgeSignalsVersion` variable has been updated to `0.0.3`.

## Version 0.3.x

### Capacitor 8

This plugin now supports **Capacitor 8**. The minimum Android SDK version is **24** and the iOS deployment target is **15.0**. Ensure your project meets these requirements before upgrading.

### Variables

- On Android, the `androidPlayAgeSignalsVersion` variable has been updated to `0.0.2`.
