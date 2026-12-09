# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the different releases.

## Versions

- [Version 0.3.x](#version-03x)
- [Version 0.2.x](#version-02x)

## Version 0.3.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### Error codes

The `BROWSER_NOT_FOUND` error code is now `UNAVAILABLE`. The `openInExternalBrowser` and `openInSystemBrowser` methods reject with `UNAVAILABLE` where they rejected with `BROWSER_NOT_FOUND` before. This happens when no app on the device can open the URL. The `BROWSER_NOT_FOUND` value has been removed from the `ErrorCode` enum. If your app checks for `BROWSER_NOT_FOUND`, check for `UNAVAILABLE` instead.

### Option names

The options of the `openInSystemBrowser(...)` and `openInWebView(...)` methods have new names. The `android` and `ios` objects have been removed. All options are now set directly on the options object:

| Method                | Before                                             | After                                   |
| --------------------- | -------------------------------------------------- | --------------------------------------- |
| `openInSystemBrowser` | `android.hideToolbarOnScroll`, `ios.barCollapsing` | `hideToolbarOnScroll`                   |
| `openInSystemBrowser` | `android.showTitle`                                | `showTitle`                             |
| `openInSystemBrowser` | `android.toolbarColor`, `ios.toolbarColor`         | `toolbarBackgroundColor`                |
| `openInSystemBrowser` | `ios.dismissButtonStyle`                           | `iosDismissButtonStyle`                 |
| `openInSystemBrowser` | `ios.readerMode`                                   | `enterReaderMode`                       |
| `openInWebView`       | `android.allowZoom`                                | `allowZoom`                             |
| `openInWebView`       | `android.hardwareBackButton`                       | `androidGoBackOnBackPress`              |
| `openInWebView`       | `android.pauseMediaWhenHidden`                     | `pauseMediaInBackground`                |
| `openInWebView`       | `ios.allowsBackForwardNavigationGestures`          | `iosAllowBackForwardNavigationGestures` |
| `openInWebView`       | `ios.overscroll`                                   | `allowOverscroll`                       |
| `openInWebView`       | `dataStore`                                        | `dataStoreMode`                         |
| `openInWebView`       | `mediaPlaybackRequiresUserAction`                  | `requireUserActionForMediaPlayback`     |
| `openInWebView`       | `visible`                                          | `preload`                               |
| `openInWebView`       | `toolbar.color`                                    | `toolbar.textColor`                     |
| `openInWebView`       | `toolbar.visible`                                  | `toolbar.show`                          |

Some options also changed their meaning, default or values:

- The `preload` option has the opposite meaning of the `visible` option. Replace `visible: false` with `preload: true`.
- The `hideToolbarOnScroll` option is `false` by default on both platforms. On iOS, the toolbar collapsed by default before. Set `hideToolbarOnScroll: true` to keep this behavior.
- The `hideToolbarOnScroll` and `toolbarBackgroundColor` options now apply to both platforms. If you used a different value per platform, choose the value with `Capacitor.getPlatform()`.
- The `iosDismissButtonStyle` and `dataStoreMode` options now take the `IosDismissButtonStyle` and `DataStoreMode` enums, which the plugin exports. Their values are upper case, for example `'CLOSE'` and `'ISOLATED'`.

An old option name or an old lower case value is ignored without an error, so make sure to update every call:

```typescript
// Before
await InAppBrowser.openInWebView({
  url: 'https://capawesome.io',
  dataStore: 'isolated',
  ios: {
    overscroll: false,
  },
  toolbar: {
    color: '#FFFFFF',
  },
  visible: false,
});

// After
await InAppBrowser.openInWebView({
  url: 'https://capawesome.io',
  allowOverscroll: false,
  dataStoreMode: DataStoreMode.Isolated,
  preload: true,
  toolbar: {
    textColor: '#FFFFFF',
  },
});
```

The `OpenInSystemBrowserAndroidOptions`, `OpenInSystemBrowserIosOptions`, `OpenInWebViewAndroidOptions` and `OpenInWebViewIosOptions` interfaces and the `DismissButtonStyle` and `WebViewDataStore` types have been removed.

## Version 0.2.x

### `clearSessionData()` method

The `clearSessionData()` method has been replaced by the `clearCookies()` method. The previous implementation also deleted the web storage of the app's own origin, which could corrupt the state of the app. The new method only clears cookies and accepts an optional `url` parameter to clear only the cookies of a specific URL:

```typescript
// Before
await InAppBrowser.clearSessionData();

// After
await InAppBrowser.clearCookies();
// or
await InAppBrowser.clearCookies({ url: 'https://capawesome.io' });
```
