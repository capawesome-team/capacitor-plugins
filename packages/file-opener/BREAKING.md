# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 9.x.x](#version-9xx)
- [Version 8.x.x](#version-8xx)
- [Version 5.x.x](#version-5xx)

## Version 9.x.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### Error codes

On Web, the `openFile` method now rejects with `OPEN_FAILED` if the browser does not open the new window, for example because of a popup blocker. Before, it resolved. Call this method from a user gesture, such as a click, and handle `OPEN_FAILED`.

On Android, the `openFile` method now rejects with `UNAVAILABLE` instead of `OPEN_FAILED` if no app on the device can open the file. This also happens if no app can open the type set in `mimeType`, so make sure that the type is right. On iOS and Web, the method still rejects with `OPEN_FAILED` if the file cannot be opened. `UNAVAILABLE` is the `ExceptionCode.Unavailable` code of `@capacitor/core`. If your app checks for `OPEN_FAILED` on Android, check for `UNAVAILABLE` instead.

## Version 8.x.x

### Capacitor 8

This plugin now supports **Capacitor 8**. The minimum Android SDK version is **24** and the iOS deployment target is **15.0**. Ensure your project meets these requirements before upgrading.

### Variables

- On Android, the `androidxDocumentFileVersion` variable has been updated to `1.1.0`.

## Version 5.x.x

### Capacitor 5

This plugin now supports Capacitor 5 only. Please run `npx cap sync` after updating this package.

If you want to use this plugin with Capacitor 4, please install version `0.0.2`:

```
npm i @capawesome/capacitor-file-opener@0.0.2
```
