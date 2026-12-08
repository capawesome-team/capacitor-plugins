# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 0.2.x](#version-02x)

## Version 0.2.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### Android Gradle variables

This plugin no longer reads the following variable from your app's `variables.gradle` file:

- `squareMobilePaymentsSdkVersion` (`com.squareup.sdk:mobile-payments-sdk`, `com.squareup.sdk:mockreader-ui`)

If you never set this variable, nothing changes for you. If you did, the plugin now ignores it and you can remove it, unless something else in your app still uses it.

If you need another version of the libraries, set it in your app's `android/app/build.gradle` file:

```groovy
dependencies {
    constraints {
        implementation('com.squareup.sdk:mobile-payments-sdk') {
            version {
                strictly '<version>'
            }
        }
        implementation('com.squareup.sdk:mockreader-ui') {
            version {
                strictly '<version>'
            }
        }
    }
}
```

### `paymentAttemptId` (Android)

On Android, the plugin now passes `paymentAttemptId` to Square as the payment attempt ID, like on iOS. Before, it was passed as the idempotency key. Generate a new `paymentAttemptId` for every payment attempt. If the SDK has already recorded the ID, the payment fails with `USAGE_ERROR` before the payment prompt appears. To retry a declined payment, keep the same `referenceId` and pass a new `paymentAttemptId`.

### `readerDidChange` event (iOS)

On iOS, your app can get more `readerDidChange` events with the change `STATUS_DID_CHANGE`, because the SDK now also reports when the firmware update status or the scheduled firmware update time of a reader changes.
