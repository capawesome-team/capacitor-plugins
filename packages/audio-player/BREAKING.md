# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 9.x.x](#version-9xx)
- [Version 8.x.x](#version-8xx)

## Version 9.x.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### Variables

- On Android, the `androidxMedia3ExoPlayerVersion` variable has been updated to `1.11.1`.
- On Android, the `androidxMedia3SessionVersion` variable has been updated to `1.11.1`.

Since version `1.9.0`, the `androidx.media3:media3-exoplayer` library adds the `WAKE_LOCK` permission to the manifest of your app and holds a wake lock during playback by default.

## Version 8.x.x

### Capacitor 8

This plugin now supports **Capacitor 8**. The minimum Android SDK version is **24** and the iOS deployment target is **15.0**. Ensure your project meets these requirements before upgrading.
