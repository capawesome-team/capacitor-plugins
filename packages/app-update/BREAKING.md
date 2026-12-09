# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 9.x.x](#version-9xx)
- [Version 8.x.x](#version-8xx)
- [Version 7.x.x](#version-7xx)
- [Version 6.x.x](#version-6xx)
- [Version 5.x.x](#version-5xx)

## Version 9.x.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### Android Gradle variables

This plugin no longer reads the following variables from your app's `variables.gradle` file:

- `androidPlayAppUpdateVersion` (`com.google.android.play:app-update`)
- `androidPlayServicesBaseVersion` (`com.google.android.gms:play-services-base`)

If you never set these variables, nothing changes for you. If you did, the plugin now ignores them and you can remove them, unless something else in your app still uses them.

If you need another version of one of the libraries, set it in your app's `android/app/build.gradle` file:

```groovy
dependencies {
    constraints {
        implementation('com.google.android.play:app-update') {
            version {
                strictly '<version>'
            }
        }
    }
}
```

### Error codes

- On Android, the `getAppUpdateInfo` method now rejects with `UNAVAILABLE` if Google Play Services is missing, disabled or too old, if the Play Store app is missing or if the in-app update API is not available on the device. Before, it rejected without a code.
- On Android, the `completeFlexibleUpdate` method now rejects with `UNAVAILABLE` if the Play Store app is missing or if the in-app update API is not available on the device. Before, it rejected without a code.
- On Android, the `openAppStore` method now rejects with `UNAVAILABLE` if neither a store app nor a browser can open the store page. Before, it rejected without a code.
- On iOS, the `openAppStore` method now rejects without a code if the App Store page could not be opened. Before, it resolved.
- On iOS, the `performImmediateUpdate`, `startFlexibleUpdate` and `completeFlexibleUpdate` methods now reject with `UNIMPLEMENTED`. Before, they rejected without a code.
- On Web, all methods now reject with `UNIMPLEMENTED`. Before, they rejected without a code.

If your app handles these errors, check for the codes named above. The rejection of `openAppStore` on iOS has no code.

## Version 8.x.x

### Capacitor 8

This plugin now supports **Capacitor 8**. The minimum Android SDK version is **24** and the iOS deployment target is **15.0**. Ensure your project meets these requirements before upgrading.

### Variables

- On Android, the `androidPlayServicesBaseVersion` variable has been updated to `18.9.0`.

## Version 7.x.x

### `OpenAppStoreOptions` interface

The `country` property has been replaced by the `appId` property in the `OpenAppStoreOptions` interface.

**Attention**: The `appId` is required on **iOS**.

## Version 6.x.x

### `currentVersion` property

The `currentVersion` property has been replaced by the `currentVersionCode` and `currentVersionName` properties in the `AppUpdateInfo` interface.

### `availableVersion` property

The `availableVersion` property has been replaced by the `availableVersionCode` and `availableVersionName` properties in the `AppUpdateInfo` interface.

## Version 5.x.x

### Capacitor 5

This plugin now supports Capacitor 5 only. Please run `npx cap sync` after updating this package.

If you want to use this plugin with Capacitor 4, please install version `2.1.1`:

```
npm i @capawesome/capacitor-app-update@2.1.1
```

### Android Variables

The project variable `androidPlayCore` (defined in your app’s `variables.gradle` file) was renamed to `androidPlayCoreVersion`.
