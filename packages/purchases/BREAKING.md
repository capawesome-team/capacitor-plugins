# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 0.5.x](#version-05x)
- [Version 0.4.x](#version-04x)
- [Version 0.3.x](#version-03x)

## Version 0.5.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### Google Play Billing Library

On Android, the Google Play Billing Library has been updated to version `9.1.0`. If another library in your app uses an older version of the Google Play Billing Library, Gradle now picks version `9.1.0` for it as well. See the [migration guide](https://developer.android.com/google/play/billing/migrate-gpblv9) for the changes of the library.

### Android Gradle variables

This plugin no longer reads the following variable from your app's `variables.gradle` file:

- `googlePlayBillingVersion` (`com.android.billingclient:billing`)

If you never set this variable, nothing changes for you. If you did, the plugin now ignores it and you can remove it, unless something else in your app still uses it.

If you need another version of the library, set it in your app's `android/app/build.gradle` file:

```groovy
dependencies {
    constraints {
        implementation('com.android.billingclient:billing') {
            version {
                strictly '<version>'
            }
        }
    }
}
```

## Version 0.4.x

### Finish Transaction

On Android, `finishTransaction(...)` now acknowledges one-time purchases instead of consuming them. Apps that sell consumables must pass `isConsumable: true`, otherwise the next purchase of the same product fails because the product is still owned. An already acknowledged consumable can still be consumed later by calling `finishTransaction({ transactionId, isConsumable: true })`.

## Version 0.3.x

### Capacitor 8

This plugin now supports **Capacitor 8**. The minimum Android SDK version is **24** and the iOS deployment target is **15.0**. Ensure your project meets these requirements before upgrading.

### Variables

- On Android, the `googlePlayBillingVersion` variable has been updated to `8.2.0`.
