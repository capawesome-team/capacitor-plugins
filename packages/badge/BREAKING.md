# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 9.x.x](#version-9xx)
- [Version 8.x.x](#version-8xx)
- [Version 5.x.x](#version-5xx)

## Version 9.x.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### Android Gradle variables

This plugin no longer reads the following variable from your app's `variables.gradle` file:

- `shortcutBadgerVersion` (`me.leolin:ShortcutBadger`)

If you never set this variable, nothing changes for you. If you did, the plugin now ignores it and you can remove it, unless something else in your app still uses it.

If you need another version of the library, set it in your app's `android/app/build.gradle` file:

```groovy
dependencies {
    constraints {
        implementation('me.leolin:ShortcutBadger') {
            version {
                strictly '<version>'
            }
        }
    }
}
```

### Launchers and browsers without badges

On Android, all methods except `isAvailable` and `isSupported` now reject with `UNAVAILABLE` on a launcher that does not accept the badge, such as the Pixel Launcher. Before, these methods resolved there, and `set`, `increase`, `decrease` and `clear` stored the count.

On a launcher that accepts badges, `set`, `increase`, `decrease` and `clear` now reject with `UNAVAILABLE` if the launcher call fails, and the count is not stored. Before, the plugin stored the count first and the method resolved.

On Web, all methods except `isAvailable` and `isSupported` now reject with `UNAVAILABLE` if the browser has no Badging API. Before, `set`, `increase` and `clear` failed there with a `TypeError`. `decrease` resolved, because the count was always 0 there. `get`, `checkPermissions` and `requestPermissions` resolved too.

On iOS, nothing changes.

Call `isAvailable` first or catch `UNAVAILABLE`. If your app calls one of these methods with `await` and without a `catch`, the code after the call no longer runs on such a device.

## Version 8.x.x

### Capacitor 8

This plugin now supports **Capacitor 8**. The minimum Android SDK version is **24** and the iOS deployment target is **15.0**. Ensure your project meets these requirements before upgrading.

### Error Handling

On iOS 16 and later, the plugin no longer uses the deprecated `applicationIconBadgeNumber` API. Instead, it now utilizes the `UNUserNotificationCenter` to manage badge numbers. This change may affect how errors are handled when setting badge numbers.

## Version 5.x.x

### Capacitor 5

This plugin now supports Capacitor 5 only. Please run `npx cap sync` after updating this package.

If you want to use this plugin with Capacitor 4, please install version `2.0.2`:

```
npm i @capawesome/capacitor-badge@2.0.2
```
