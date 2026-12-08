# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 9.x.x](#version-9xx)
- [Version 8.x.x](#version-8xx)
- [Version 7.x.x](#version-7xx)

## Version 9.x.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### Android variables

The `androidxCoreKtxVersion` variable is replaced by `androidxCoreVersion`, because the plugin now depends on `androidx.core:core` and no longer on `androidx.core:core-ktx`. If your app sets `androidxCoreKtxVersion` in its `variables.gradle` file, rename it.

This plugin no longer reads the following variable from your app's `variables.gradle` file:

- `posthogVersion` (`com.posthog:posthog-android`)

If you never set this variable, nothing changes for you. If you did, the plugin now ignores it and you can remove it, unless something else in your app still uses it.

If you need another version of the library, set it in your app's `android/app/build.gradle` file:

```groovy
dependencies {
    constraints {
        implementation('com.posthog:posthog-android') {
            version {
                strictly '<version>'
            }
        }
    }
}
```

## Version 8.x.x

### Capacitor 8

This plugin now supports **Capacitor 8**. The minimum Android SDK version is **24** and the iOS deployment target is **15.0**. Ensure your project meets these requirements before upgrading.

### Peer Dependencies

The `posthog-js` peer dependency has been updated to version `^1.306.2`. Ensure your project uses a compatible version of `posthog-js` before upgrading.

## Version 7.x.x

### Variables

- On Android, the `posthogVersion` variable has been updated to `3.27.2`.
