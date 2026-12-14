# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 0.2.x](#version-02x)

## Version 0.2.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### Android variables

The `kotlinVersion` variable is no longer used, because the Android Gradle Plugin now compiles Kotlin itself. The plugin ignores the variable if your app still sets it in its `variables.gradle` file.

This plugin no longer reads the following variable from your app's `variables.gradle` file:

- `mlkitGenaiPromptVersion` (`com.google.mlkit:genai-prompt`)

If you never set this variable, nothing changes for you. If you did, the plugin now ignores it and you can remove it, unless something else in your app still uses it.

If you need another version of the library, set it in your app's `android/app/build.gradle` file:

```groovy
dependencies {
    constraints {
        implementation('com.google.mlkit:genai-prompt') {
            version {
                strictly '<version>'
            }
        }
    }
}
```

### Error code

On iOS, on a device that cannot run the model, `generateText(...)` and `streamText(...)` now reject with `UNAVAILABLE` instead of `MODEL_NOT_AVAILABLE`. `cancelGeneration(...)`, `createChat(...)` and `deleteChat(...)` also reject with `UNAVAILABLE` on such a device, where they resolved before. On iOS, `MODEL_NOT_AVAILABLE` now only means that the model is not ready yet. If your app checks for `MODEL_NOT_AVAILABLE` to detect an unsupported iOS device, check for `UNAVAILABLE` instead. `getAvailability()` still resolves with the `device-not-eligible` status.
