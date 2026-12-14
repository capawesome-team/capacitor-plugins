# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 9.x.x](#version-9xx)
- [Version 8.x.x](#version-8xx)
- [Version 0.2.x](#version-02x)

## Version 9.x.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### Shared content on iOS

The share extension now passes the shared content to your app through the App Group and no longer in the URL. Update your iOS project as follows:

1. Enable the "App Groups" capability for your main app and your share extension, if you have not done so yet. It is now required for all shared content and no longer for files only.
2. Replace the content of the `ShareViewController.swift` file of your share extension with the code from the [Installation](https://capawesome.io/docs/sdks/capacitor/share-target/#installation) section.
3. Set the `iosAppGroupId` option in your Capacitor configuration.
4. Remove the `ShareTargetPlugin.handleOpenUrl(...)` calls and the import of the plugin from your `SceneDelegate.swift` or `AppDelegate.swift` file. The method no longer exists. The plugin receives the URL from Capacitor.

A share from a share extension that has not been updated is ignored.

### Shared content on the Web

The service worker now passes the shared content to your app through the cache and no longer in the URL. Replace the `handleShareTarget` function in the `sw.js` file of your app with the one from the [Web](https://capawesome.io/docs/sdks/capacitor/share-target/#web) section.

A share from a service worker that has not been updated is ignored.

## Version 8.x.x

### Capacitor 8

This plugin now supports **Capacitor 8**. The minimum Android SDK version is **24** and the iOS deployment target is **15.0**. Ensure your project meets these requirements before upgrading.

### Variables

- On Android, the `androidxExifInterfaceVersion` variable has been updated to `1.4.2`.

## Version 0.2.x

### New `mimeType` and `name` properties for shared files

We have introduced a `SharedFile` interface that provides additional information about shared files. For this, you need to re-install the plugin. Make sure to follow the platform-specific instructions in the [README](./README.md) to update all relevant files. For example, on iOS, the [Share Extension](./README.md#share-extension) has to be updated. On Web, the [Service Worker](./README.md#service-worker) has to be updated.
