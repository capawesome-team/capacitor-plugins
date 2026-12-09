# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 9.x.x](#version-9xx)
- [Version 8.x.x](#version-8xx)
- [Version 6.x.x](#version-6xx)
- [Version 5.x.x](#version-5xx)

## Version 9.x.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### Error codes

- On Android, the `pickFiles`, `pickDirectory`, `pickImages`, `pickMedia` and `pickVideos` methods now reject with `UNAVAILABLE` if no app on the device can show the picker. Before, they rejected without a code.
- On iOS, the `checkPermissions` and `requestPermissions` methods now reject with `UNIMPLEMENTED`. Before, the promise of these calls never settled. Call these methods only on Android.

If your app calls these methods, handle `UNAVAILABLE` and `UNIMPLEMENTED`.

## Version 8.x.x

### Capacitor 8

This plugin now supports **Capacitor 8**. The minimum Android SDK version is **24** and the iOS deployment target is **15.0**. Ensure your project meets these requirements before upgrading.

## Version 6.x.x

### `multiple` property

The `multiple` property has been replaced by a new `limit` property in the `PickFilesOptions` and `PickMediaOptions` interfaces.

### `File` interface

The `File` interface has been replaced by the `PickedFile` interface.

### `skipTranscoding` property

The default value of the `skipTranscoding` property has been changed to `true`.

## Version 5.x.x

### Capacitor 5

This plugin now supports Capacitor 5 only. Please run `npx cap sync` after updating this package.

If you want to use this plugin with Capacitor 4, please install version `0.6.3`:

```
npm i @capawesome/capacitor-file-picker@0.6.3
```
