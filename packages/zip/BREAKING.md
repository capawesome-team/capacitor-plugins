# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 9.x.x](#version-9xx)
- [Version 8.x.x](#version-8xx)

## Version 9.x.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### Android Gradle variables

This plugin no longer reads the following variable from your app's `variables.gradle` file:

- `zip4jVersion` (`net.lingala.zip4j:zip4j`)

If you never set this variable, nothing changes for you. If you did, the plugin now ignores it and you can remove it, unless something else in your app still uses it.

If you need another version of the library, set it in your app's `android/app/build.gradle` file:

```groovy
dependencies {
    constraints {
        implementation('net.lingala.zip4j:zip4j') {
            version {
                strictly '<version>'
            }
        }
    }
}
```

### Error code

On Web, `zip(...)` and `unzip(...)` now reject with `UNIMPLEMENTED`. Before, they rejected without a code. If your app catches this error on Web, you can check for `UNIMPLEMENTED`.

## Version 8.x.x

### Minimum iOS Deployment Target

The minimum iOS deployment target has been updated to **16.0** to address security vulnerabilities in ZIP file handling on earlier iOS versions.

If you are using **Swift Package Manager**, update the minimum iOS version in your `Package.swift` file:

```diff
platforms: [
-    .iOS(.v15)
+    .iOS(.v16)
]
```

If you are using **CocoaPods**, update the minimum iOS version in your `ios/App/Podfile` file:

```diff
- platform :ios, '15.0'
+ platform :ios, '16.0'
```

### Capacitor 8

This plugin now supports **Capacitor 8**. The minimum Android SDK version is **24** and the iOS deployment target is **15.0**. Ensure your project meets these requirements before upgrading.
