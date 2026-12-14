# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 0.3.x](#version-03x)
- [Version 0.2.x](#version-02x)

## Version 0.3.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### Variables

- On Android, the `androidxBiometricVersion` variable has been updated to `1.4.0`.
- On Android, the `androidxLifecycleProcessVersion` variable has been updated to `2.11.1`.

### `error.data.code` removed

Errors that the plugin rejects on the Web no longer repeat the error code in `error.data.code`. Read the code from `error.code`, as on Android and iOS.

### `invalidateOnBiometricEnrollment` with `BIOMETRIC_OR_DEVICE_PASSCODE` vaults

For a `BIOMETRIC_OR_DEVICE_PASSCODE` vault that is created with `invalidateOnBiometricEnrollment: true`, the plugin now checks before every `unlock(...)` whether the device's biometric set has changed. After a change, `unlock(...)` rejects with the `KEY_INVALIDATED` error code on Android and iOS, whichever way the user would authenticate. The app must call `destroy()` and initialize the vault again.

Such a vault can only be created while a biometric is enrolled, which must be a Strong biometric on Android. Otherwise, `initialize(...)` now rejects with the `AUTHENTICATOR_UNAVAILABLE` error code. On a device without an enrolled biometric, create the vault without the option or with another vault type.

This applies to vaults created with version 0.3.0 or later. To apply it to an older vault, destroy it and create it again.

## Version 0.2.x

### `initialize(...)` and `unlock(...)` reject with `KEY_INVALIDATED`

If the encryption key is gone while encrypted values are still stored, both methods now reject with the `KEY_INVALIDATED` error code instead of creating a new key over the existing data. A new key cannot decrypt those values, so the app must call `destroy()` and initialize the vault again.

### Error message of `KEY_INVALIDATED`

The message of the `KEY_INVALIDATED` error changed from `The encryption key was invalidated because the device's biometric set changed.` to `The encryption key is gone or can no longer be used.`, because a changed biometric set is only one of the reasons the key can become unusable. Match on the error code instead of the error message.

### `skippedCount` in `ExportDataResult`

`ExportDataResult` has a new required `skippedCount` property that reports how many stored values could not be decrypted and were therefore left out of the exported map. Custom implementations or mocks of the plugin interface must provide it.

### `clear(...)`, `destroy(...)`, `importData(...)` and `removeValue(...)` can reject on iOS

All four methods now report a failing Keychain deletion instead of always resolving, for example when the device is locked. Treat a rejection as "not deleted yet" and retry when the app is in the foreground and the device is unlocked; `importData()` rejects before writing anything, so the previous values stay intact. `destroy()` clears the in-memory state first and then deletes the key, the values and the passcode state in that order. It stops at the first failed step, so what remains keeps the vault closed, and calling it again finishes the removal.
