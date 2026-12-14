# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 0.2.x](#version-02x)

## Version 0.2.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### Variables

- On Android, the `androidxCameraVersion` variable has been updated to `1.7.0`.

### `error.data.code` removed

Errors that the plugin rejects on the Web no longer repeat the error code in `error.data.code`. Read the code from `error.code`, as on Android and iOS.

### Android Gradle variables

This plugin no longer reads the following variable from your app's `variables.gradle` file:

- `mlkitBarcodeScanningVersion` (`com.google.mlkit:barcode-scanning`)

If you never set this variable, nothing changes for you. If you did, the plugin now ignores it and you can remove it, unless something else in your app still uses it.

If you need another version of the library, set it in your app's `android/app/build.gradle` file:

```groovy
dependencies {
    constraints {
        implementation('com.google.mlkit:barcode-scanning') {
            version {
                strictly '<version>'
            }
        }
    }
}
```

### Camera not available

These methods now reject with the error code `UNAVAILABLE` if they cannot work on the device:

- `scan(...)` and `startScan(...)` if the device has no camera with the requested `lensFacing`. Before, they rejected with `SCAN_FAILED` on iOS and with an error message and no error code on Android.
- `setTorchEnabled(...)` if the active camera has no torch. Before, it resolved without doing anything.
- On Android and iOS, `checkPermissions()`, `requestPermissions()`, `getZoomRatioRange()`, `pauseScan()`, `resumeScan()`, `setScanFrame(...)`, `setTorchEnabled(...)`, `setZoomRatio(...)` and `stopScan()` if the device has no camera at all. Before, the permission methods returned a permission state and the other methods rejected with `NOT_SCANNING`.
- On the Web, `checkPermissions()`, `requestPermissions()`, `pauseScan()`, `resumeScan()`, `setScanFrame(...)`, `startScan(...)` and `stopScan()` if the browser has no camera access or no `BarcodeDetector` API, which is the case in which `isAvailable()` returns `false`. Before, `checkPermissions()` returned `prompt`, `requestPermissions()` returned `denied`, `startScan(...)` rejected with `PERMISSION_DENIED` or with `UNAVAILABLE` and the other methods rejected with `NOT_SCANNING`.

Use `isAvailable()` and `getAvailableCameras()` to check before you call them.
