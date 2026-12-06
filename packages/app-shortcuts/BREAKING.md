# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 9.x.x](#version-9xx)
- [Version 8.x.x](#version-8xx)

## Version 9.x.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### Shortcut handling on iOS

The plugin no longer receives the tapped shortcut through a notification. The `AppShortcutsPlugin.notificationName` and `AppShortcutsPlugin.userInfoShortcutItemKey` constants are removed. Call `AppShortcutsPlugin.handleShortcutItem(_:)` from both methods of your app's `SceneDelegate.swift` instead. If your project uses CocoaPods, import `CapawesomeCapacitorAppShortcuts` rather than `AppShortcutsPlugin`:

```swift
import AppShortcutsPlugin

class SceneDelegate: UIResponder, UIWindowSceneDelegate {
    func scene(_ scene: UIScene, willConnectTo session: UISceneSession, options connectionOptions: UIScene.ConnectionOptions) {
        if let shortcutItem = connectionOptions.shortcutItem {
            AppShortcutsPlugin.handleShortcutItem(shortcutItem)
        }
    }

    func windowScene(_ windowScene: UIWindowScene, performActionFor shortcutItem: UIApplicationShortcutItem, completionHandler: @escaping (Bool) -> Void) {
        AppShortcutsPlugin.handleShortcutItem(shortcutItem)
        completionHandler(true)
    }
}
```

## Version 8.x.x

### Capacitor 8

This plugin now supports **Capacitor 8**. The minimum Android SDK version is **24** and the iOS deployment target is **15.0**. Ensure your project meets these requirements before upgrading.
