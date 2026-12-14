# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 0.3.x](#version-03x)
- [Version 0.2.x](#version-02x)

## Version 0.3.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### OkHttp

On Android, OkHttp has been updated to version `5.5.1`. If another library in your app uses OkHttp 4, Gradle now picks version `5.5.1` for it as well. See the [change log](https://github.com/square/okhttp/blob/master/CHANGELOG.md) for the changes of the library.

### `error.data.code` removed

Errors that the plugin rejects on the Web no longer repeat the error code in `error.data.code`. Read the code from `error.code`, as on Android and iOS.

### Android Gradle variables

This plugin no longer reads the following variable from your app's `variables.gradle` file:

- `okhttpVersion` (`com.squareup.okhttp3:okhttp`)

If you never set this variable, nothing changes for you. If you did, the plugin now ignores it and you can remove it, unless something else in your app still uses it.

If you need another version of the library, set it in your app's `android/app/build.gradle` file:

```groovy
dependencies {
    constraints {
        implementation('com.squareup.okhttp3:okhttp') {
            version {
                strictly '<version>'
            }
        }
    }
}
```

### Error code

On Web, the following methods now reject with `UNIMPLEMENTED` instead of `UNAVAILABLE`: `pauseTransferById(...)`, `resumeTransferById(...)`, `startDownload(...)` and `startUpload(...)`. If your app checks for `UNAVAILABLE` on these methods, check for `UNIMPLEMENTED` instead.

On Web, `setConfig(...)` now rejects with `UNIMPLEMENTED`. Before, it resolved without doing anything. Call it on Android and iOS only.

## Version 0.2.x

### `androidNotification` option

All running transfers now share one notification that lists them by their `title` and shows their combined progress. The `androidNotification` option has been removed from `startDownload(...)` and `startUpload(...)`. The title and channel name of the notification are set once with the new `setConfig(...)` method, and the line of a transfer is its new `title` option:

```typescript
// Before
await FileTransfer.startDownload({
  url,
  path,
  androidNotification: {
    title: 'Downloading',
    text: 'file.zip',
    progress: true,
  },
});

// After
await FileTransfer.setConfig({
  androidNotification: { title: 'Downloads' },
});
await FileTransfer.startDownload({
  url,
  path,
  title: 'file.zip',
});
```

The `progress` property has no replacement, because the progress bar is now always part of the notification.

### `interrupted` state

Transfers that are stopped by the system are no longer `failed`. They are now `interrupted`, carry an `interruptionReason` and are reported through the new `transferInterrupted` event instead of `transferFailed`. On iOS, a transfer canceled by the system after a force quit is no longer retried automatically. Resume interrupted transfers with `resumeTransferById(...)`.
