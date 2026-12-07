# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the different releases.

## Versions

- [Version 0.3.x](#version-03x)
- [Version 0.2.x](#version-02x)

## Version 0.3.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### `error.data.code` removed

Errors no longer repeat the error code in `error.data.code`. This applies to the Web and to `createMap(...)` on Android and iOS. Read the code from `error.code`.

## Version 0.2.x

### `maplibre-gl` dependency

`maplibre-gl` is now an optional peer dependency instead of a dependency. If you use the plugin on the Web platform, you must install it yourself:

```bash
npm install @capawesome/capacitor-maplibre maplibre-gl
```
