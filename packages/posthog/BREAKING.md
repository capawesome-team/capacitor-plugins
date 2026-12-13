# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 9.x.x](#version-9xx)
- [Version 8.x.x](#version-8xx)
- [Version 7.x.x](#version-7xx)

## Version 9.x.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### Android variables

The `kotlin_version` variable is no longer used, because the Android Gradle Plugin now compiles Kotlin itself. The plugin ignores the variable if your app still sets it.

The `androidxCoreKtxVersion` variable is replaced by `androidxCoreVersion`, because the plugin now depends on `androidx.core:core` and no longer on `androidx.core:core-ktx`. If your app sets `androidxCoreKtxVersion` in its `variables.gradle` file, rename it.

This plugin no longer reads the following variable from your app's `variables.gradle` file:

- `posthogVersion` (`com.posthog:posthog-android`)

If you never set this variable, nothing changes for you. If you did, the plugin now ignores it and you can remove it, unless something else in your app still uses it.

If you need another 4.x version of the library, set it in your app's `android/app/build.gradle` file:

```groovy
dependencies {
    constraints {
        implementation('com.posthog:posthog-android') {
            version {
                strictly '<version>'
            }
        }
    }
}
```

### CocoaPods

This plugin no longer supports CocoaPods on iOS, because new versions of its native SDK are no longer published to CocoaPods. Your app must use Swift Package Manager. See the [Capacitor documentation](https://capacitorjs.com/docs/ios/spm) for how to migrate your app from CocoaPods.

### PostHog SDK 4

This plugin now uses version 4 of the PostHog Android SDK and the PostHog iOS SDK. This changes the following behavior on Android and iOS:

- Events are now sent to the `/i/v1/analytics/events` path, with the project token in an `Authorization: Bearer <token>` header. If `apiHost` points to your own reverse proxy or to a self-hosted PostHog instance, make sure that it serves this path. It must pass the `Authorization` header and all `PostHog-*` headers through unchanged. Proxies set up from the PostHog proxy guides before October 29, 2026 must be updated. The PostHog managed reverse proxy needs no change.
- `getFeatureFlagPayload(...)` now returns `null` for a payload that is not valid JSON, such as plain text saved as `hello`. Save such payloads as valid JSON in PostHog.
- On iOS, `isFeatureEnabled(...)` now returns `false` for a feature flag whose variant is an empty string, as on Android. Rename such variants in PostHog.
- Session replay now always records screenshots. Before, it recorded wireframes unless `screenshotMode` was enabled, and the web view of your app was only a placeholder. Now the web view is masked as a whole while `maskAllTextInputs` or `maskAllImages` is enabled, which is the default. If you disable both options, the web view is recorded with its full content. Check your recordings after the update.
- PostHog now drops events with a distinct ID longer than 200 bytes. If you identify users with a long ID, shorten or hash it.
- The `$locale` property now holds the first preferred language of the device with its region, such as `de-CH`. The new `$app_language` property holds the language your app shows, where the platform reports it. Update insights and cohorts that filter on `$locale`.
- On iOS, an event property with a `null` value is no longer sent.

See the migration guides of the [Android SDK](https://github.com/PostHog/posthog-android/blob/main/MIGRATION.md) and the [iOS SDK](https://github.com/PostHog/posthog-ios/blob/main/MIGRATION.md) for all changes.

### `screenshotMode` property

The `screenshotMode` property of the `SessionReplayOptions` interface has been removed, because session replay now always records masked screenshots. Remove the property from your `setup(...)` options and from `sessionReplayConfig` in your Capacitor configuration file.

### `register(...)` method

The `register(...)` method now rejects with the message `value must be provided.` on all platforms if the `value` is `null` or missing. Before, iOS registered a `null` value and the Web registered a `null` or missing value. Use the `unregister(...)` method to remove a super property.

## Version 8.x.x

### Capacitor 8

This plugin now supports **Capacitor 8**. The minimum Android SDK version is **24** and the iOS deployment target is **15.0**. Ensure your project meets these requirements before upgrading.

### Peer Dependencies

The `posthog-js` peer dependency has been updated to version `^1.306.2`. Ensure your project uses a compatible version of `posthog-js` before upgrading.

## Version 7.x.x

### Variables

- On Android, the `posthogVersion` variable has been updated to `3.27.2`.
