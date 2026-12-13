# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 0.3.x](#version-03x)
- [Version 0.2.x](#version-02x)

## Version 0.3.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### Android Gradle variables

The `kotlin_version` variable is no longer used, because the Android Gradle Plugin now compiles Kotlin itself. The plugin ignores the variable if your app still sets it.

This plugin no longer reads the following variable from your app's `variables.gradle` file:

- `libsqlVersion` (`tech.turso.libsql:libsql`)

If you never set this variable, nothing changes for you. If you did, the plugin now ignores it and you can remove it, unless something else in your app still uses it.

If you need another version of the library, set it in your app's `android/app/build.gradle` file:

```groovy
dependencies {
    constraints {
        implementation('tech.turso.libsql:libsql') {
            version {
                strictly '<version>'
            }
        }
    }
}
```

### `transactionId` option

The `transactionId` option of `execute(...)` and `query(...)` was removed. The option never had an effect: every statement that runs on a connection with an open transaction is part of that transaction. Remove the option from your calls. `commitTransaction(...)` and `rollbackTransaction(...)` still need the `transactionId`.

## Version 0.2.x

### Capacitor 8

This plugin now supports **Capacitor 8**. The minimum Android SDK version is **24** and the iOS deployment target is **15.0**. Ensure your project meets these requirements before upgrading.

### Variables

- On Android, the `libsqlVersion` variable has been updated to `0.1.2`.

### Error message

On Android, the `sync` method now returns the error message `Not implemented on this platform.` instead of `Not available on this platform.`.
