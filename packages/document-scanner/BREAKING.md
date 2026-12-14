# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 0.2.x](#version-02x)

## Version 0.2.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### Android Gradle variables

This plugin no longer reads the following variable from your app's `variables.gradle` file:

- `playServicesMlkitDocumentScannerVersion` (`com.google.android.gms:play-services-mlkit-document-scanner`)

If you never set this variable, nothing changes for you. If you did, the plugin now ignores it and you can remove it, unless something else in your app still uses it.

If you need another version of the library, set it in your app's `android/app/build.gradle` file:

```groovy
dependencies {
    constraints {
        implementation('com.google.android.gms:play-services-mlkit-document-scanner') {
            version {
                strictly '<version>'
            }
        }
    }
}
```

### `isAvailable()`

On Web, `isAvailable()` now resolves with `isAvailable: false`. Before, it rejected with `UNIMPLEMENTED`. If your app catches this error, you can remove that code.

### Document scanner not available

On iOS, `scanDocument(...)` now rejects with the error code `UNAVAILABLE` if the device cannot scan documents. Before, it rejected with an error message and no error code. Handle `UNAVAILABLE` where you handle the other errors of `scanDocument(...)`.
