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
