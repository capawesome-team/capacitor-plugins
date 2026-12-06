# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 0.2.x](#version-02x)

## Version 0.2.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### Android variables

The `androidxCoreKtxVersion` variable is replaced by `androidxCoreVersion`, because the plugin now depends on `androidx.core:core` and no longer on `androidx.core:core-ktx`. If your app sets `androidxCoreKtxVersion` in its `variables.gradle` file, rename it.
