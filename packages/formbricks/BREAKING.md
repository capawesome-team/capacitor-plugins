# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 0.2.x](#version-02x)

## Version 0.2.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### CocoaPods

This plugin no longer supports CocoaPods on iOS, because new versions of its native SDK are no longer published to CocoaPods. Your app must use Swift Package Manager. See the [Capacitor documentation](https://capacitorjs.com/docs/ios/spm) for how to migrate your app from CocoaPods.

### Capacitor CLI

On iOS, this plugin now requires version `9.1.1` or later of the Capacitor CLI (`@capacitor/cli`), because older versions cannot resolve the Formbricks iOS SDK. Update the Capacitor CLI and run `npx cap sync ios`.

### Android Gradle variables

The `kotlin_version` variable is no longer used, because the Android Gradle Plugin now compiles Kotlin itself. The plugin ignores the variable if your app still sets it.

This plugin no longer reads the following variable from your app's `variables.gradle` file:

- `formbricksAndroidVersion` (`com.formbricks:android`)

If you never set this variable, nothing changes for you. If you did, the plugin now ignores it and you can remove it, unless something else in your app still uses it.

If you need another version of the library, set it in your app's `android/app/build.gradle` file:

```groovy
dependencies {
    constraints {
        implementation('com.formbricks:android') {
            version {
                strictly '<version>'
            }
        }
    }
}
```

### `environmentId` option

The `environmentId` option of the `setup(...)` method has been renamed to `workspaceId`, because the Formbricks SDKs now use this name. Pass the same ID as before:

```typescript
// Before
await Formbricks.setup({
  appUrl: 'https://app.formbricks.com',
  environmentId: 'YOUR_ENVIRONMENT_ID',
});

// After
await Formbricks.setup({
  appUrl: 'https://app.formbricks.com',
  workspaceId: 'YOUR_WORKSPACE_ID',
});
```

### Formbricks JS SDK

On the Web, this plugin now requires version 5 of the `@formbricks/js` package. Update it with `npm install @formbricks/js@5`. If you host Formbricks yourself, your instance must run Formbricks 5.0.0 or later.
