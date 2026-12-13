# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 9.x.x](#version-9xx)
- [Version 8.x.x](#version-8xx)
- [Version 7.x.x](#version-7xx)

## Version 9.x.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### Android Gradle variables

The `kotlin_version` variable is no longer used, because the Android Gradle Plugin now compiles Kotlin itself. The plugin ignores the variable if your app still sets it.

This plugin no longer reads the following variables from your app's `variables.gradle` file:

- `okhttp3Version` (`com.squareup.okhttp3:okhttp`, `com.squareup.okhttp3:okhttp-brotli`)
- `zip4jVersion` (`net.lingala.zip4j:zip4j`)
- `ionicLiveUpdateProviderVersion` (`io.ionic:liveupdateprovider`)

If you never set these variables, nothing changes for you. If you did, the plugin now ignores them and you can remove them, unless something else in your app still uses them.

If you need another version of one of the libraries, set it in your app's `android/app/build.gradle` file:

```groovy
dependencies {
    constraints {
        implementation('com.squareup.okhttp3:okhttp') {
            version {
                strictly '<version>'
            }
        }
        implementation('com.squareup.okhttp3:okhttp-brotli') {
            version {
                strictly '<version>'
            }
        }
    }
}
```

### `fetchLatestBundle()` method

The `fetchLatestBundle()` method now returns `artifactType`, `checksum`, `downloadUrl` and `signature` only for self-hosted bundles. For a bundle that is hosted on Capawesome Cloud, these properties are no longer set.

If your app downloads bundles from Capawesome Cloud with `fetchLatestBundle()` and `downloadBundle()`, use the new `downloadLatestBundle()` method instead. It downloads and verifies the latest bundle without setting it as the next bundle:

```typescript
// Before
const result = await LiveUpdate.fetchLatestBundle({ channel: 'production' });
if (result.bundleId && result.downloadUrl) {
  await LiveUpdate.downloadBundle({
    artifactType: result.artifactType,
    bundleId: result.bundleId,
    url: result.downloadUrl,
  });
  await LiveUpdate.setNextBundle({ bundleId: result.bundleId });
}

// After
const result = await LiveUpdate.downloadLatestBundle({ channel: 'production' });
if (result.bundleId) {
  await LiveUpdate.setNextBundle({ bundleId: result.bundleId });
}
```

If your app checks `downloadUrl` before it downloads a bundle from Capawesome Cloud, it now skips the download without an error. If it passes `downloadUrl` without a check, `downloadBundle()` now rejects. Make sure to update every call.

The `downloadLatestBundle()` method follows the rules of `sync()`, not the rules of `downloadBundle()`:

- It rejects with `SYNC_IN_PROGRESS` while a sync is in progress.
- It returns no bundle if the latest bundle is blocked or the app already runs it.
- It returns the bundle without a new download if the bundle is already on the device. It does not reject with `BUNDLE_ALREADY_EXISTS`.

You can still call `fetchLatestBundle()` first to check whether a new bundle is available. The `sync()` method is not affected. If you host your bundles yourself, nothing changes for you.

## Version 8.x.x

### Capacitor 8

This plugin now supports **Capacitor 8**. The minimum Android SDK version is **24** and the iOS deployment target is **15.0**. Ensure your project meets these requirements before upgrading.

### Variables

- On Android, the `okhttp3Version` variable has been updated to `5.3.2`.

## Version 7.x.x

### `getBundle()` method

The `getBundle()` method has been replaced by the `getCurrentBundle()` method.

### `setBundle()` method

The `setBundle()` method has been replaced by the `setNextBundle()` method.

### `DownloadBundleOptions` interface

The `checksum` property has been removed from the `DownloadBundleOptions` interface. The server should now return a `X-Checksum` header instead.

### `enabled` configuration option

The `enabled` configuration option has been removed. The plugin is now always enabled.

### `location` configuration option

The `location` configuration option has been replaced by the `serverDomain` configuration option.

### `readyTimeout` configuration option

The default value of the `readyTimeout` configuration option has been changed from `10000` to `0` to disable the timeout by default.
However, it is strongly **recommended** to configure this option so that the plugin can roll back to the default bundle in case of problems.

### `resetOnUpdate` configuration option

The `resetOnUpdate` configuration option has been removed. Capacitor always resets the app to the default bundle during a native update.
