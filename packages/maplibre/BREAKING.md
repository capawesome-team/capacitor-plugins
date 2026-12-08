# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the different releases.

## Versions

- [Version 0.3.x](#version-03x)
- [Version 0.2.x](#version-02x)

## Version 0.3.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### CocoaPods

This plugin no longer supports CocoaPods, because the MapLibre Native SDK for iOS is no longer published to CocoaPods as of version `7.1.0`. If your app uses CocoaPods, [move it to Swift Package Manager](https://capacitorjs.com/docs/ios/spm) before you update.

### `error.data.code` removed

Errors no longer repeat the error code in `error.data.code`. This applies to the Web and to `createMap(...)` on Android and iOS. Read the code from `error.code`.

### Android Gradle variables

This plugin no longer reads the following variables from your app's `variables.gradle` file:

- `mapLibreVersion` (`org.maplibre.gl:android-sdk-vulkan-opengl`)
- `mapLibreAnnotationVersion` (`org.maplibre.gl:android-plugin-annotation`)

If you never set these variables, nothing changes for you. If you did, the plugin now ignores them and you can remove them, unless something else in your app still uses them.

If you need another version of one of the libraries, set it in your app's `android/app/build.gradle` file:

```groovy
dependencies {
    constraints {
        implementation('org.maplibre.gl:android-sdk-vulkan-opengl') {
            version {
                strictly '<version>'
            }
        }
    }
}
```

## Version 0.2.x

### `maplibre-gl` dependency

`maplibre-gl` is now an optional peer dependency instead of a dependency. If you use the plugin on the Web platform, you must install it yourself:

```bash
npm install @capawesome/capacitor-maplibre maplibre-gl
```
