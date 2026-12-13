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
- `kotlinxCoroutinesVersion` (`org.jetbrains.kotlinx:kotlinx-coroutines-android`). The plugin no longer uses this library.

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

### Ionic Live Update Provider SDK integration

This section only applies to you if you use the plugin as a live update provider for **Ionic Portals** or **Federated Capacitor**. The public API of `LiveUpdateIonicManager` is unchanged, so your code still compiles. The following behavior is different:

- **Own bundle storage**: A manager now stores its bundles in its own folder, separate from the bundles of the JavaScript API. After the update of the plugin, each manager serves the seed content once and downloads its bundle again with the next `sync()`. The bundles that an older version of the plugin stored for the manager are deleted.
- **JavaScript API**: `getBundles()`, `getDownloadedBundles()`, `deleteBundle()` and `ready()` with `autoDeleteBundles` no longer reach the bundles of a manager.
- **State per app ID**: The state of a manager is now scoped by its app ID only, no longer by its app ID and channel. Managers with the same app ID share one bundle, so an app ID can use only one channel at a time. If one of these managers has already synced a bundle, `sync()` of the others returns no update for it, and `latestAppDirectory` returns the new bundle for all of them.
- **Native app update**: A manager now forgets its synced bundle when the version code or the version name of the native app changes, on both platforms. Until now only a new version code (`CFBundleVersion` on iOS) had this effect. Set the new configuration key `versionName` or `versionCode` if a manager should keep its bundle across updates of the native app. The update check then sends this value in place of the value of the native app.
- **Configuration keys**: Under Federated Capacitor, the keys `publicKey`, `serverDomain` and `httpTimeout` of the manager configuration are no longer ignored. A key with the wrong type now fails the manager construction there too. A key that is not set falls back to the configuration of the plugin as before.
- **Download progress**: Under Federated Capacitor, the download of a manager no longer sends `downloadBundleProgress` events to the JavaScript API.
- **App ID**: The manager construction now fails with `appId must be a UUID.` if the app ID is not a UUID.
- **Manager that you construct yourself**: A manager that you construct yourself, without `createManager(...)`, no longer uses the values set via `setConfig()` and `setChannel()`. Set `appId` in the manager configuration. Without `channel`, the manager still uses the native channel configuration.
- **Android**: The constructor `LiveUpdate(LiveUpdateConfig, Context)` was removed. Use the native [`LiveUpdateApp`](https://github.com/capawesome-team/capacitor-plugins/blob/main/packages/live-update/docs/native-api.md) class to update a web app without the plugin.

See the [setup guide](https://github.com/capawesome-team/capacitor-plugins/blob/main/packages/live-update/docs/ionic-live-update-provider-sdk-integration.md) for details.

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
