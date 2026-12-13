# example-native-api

Test app for the native API of `@capawesome/capacitor-live-update`. The native class `LiveUpdateApp` updates another web app in the same native app, next to the main web app. See the [native API guide](../docs/native-api.md).

This is a plain Capacitor app with a small custom Capacitor plugin (`LiveUpdateAppTest`). The plugin calls `LiveUpdateApp` from native code and returns the results to the web page. The app has no `LiveUpdate` configuration, because the native API needs none.

## How it is wired up

- **Android**: `LiveUpdateAppTestPlugin.java` lives in `android/app/src/main/java/com/example/plugin/` and is registered in `MainActivity.java`.
- **iOS**: `LiveUpdateAppTestPlugin.swift` lives in `ios/App/App/` and is registered in `MyViewController.swift`. The iOS project uses Swift Package Manager.

## Setup

```bash
npm install
npm run build
npx cap sync
```

Then run the app:

```bash
npx cap run android
# or
npx cap run ios
```

## Test UI

Each of these buttons creates a `LiveUpdateApp` from the values of the form and calls one of its functions:

| Button                 | What it does                                                                                                                                              |
| ---------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `Fetch Latest Bundle`  | Returns the latest bundle of the channel with its custom properties. Downloads nothing.                                                                   |
| `Sync`                 | Downloads the latest bundle if needed and makes it the bundle in use. Returns its ID as `nextBundleId`, or `null` if the bundle in use did not change.     |
| `Rollback`             | Forgets the bundle in use and blocks it, so the next sync does not install it again.                                                                      |
| `Get Bundle Directory` | Returns the folder of the bundle in use, or `null` without a bundle.                                                                                      |
| `Get Bundle ID`        | Returns the ID of the bundle in use, or `null` without a bundle.                                                                                          |

The form fields fill the configuration:

| Field         | Required | Notes                                                                    |
| ------------- | -------- | ------------------------------------------------------------------------ |
| `appId`       | yes      | The ID of your app in Capawesome Cloud.                                  |
| `channel`     | no       | The channel to get bundles from.                                         |
| `versionName` | no       | The version name of the web app. Default: the version name of this app.  |
| `versionCode` | no       | The version code of the web app. Default: the version code of this app.  |

## Things worth checking

- **Restart**: sync, stop the app, start it again, enter the same values and tap `Get Bundle Directory`. The folder is still there without a sync.
- **Two apps**: sync with two different `appId` values. Each app ID has its own folder and its own bundle.
- **Native version**: sync with a `versionName` or a `versionCode`, then change the value. The folder is `null` until the next sync.
- **Rollback**: sync, tap `Rollback` and sync again. The folder stays `null`, because the bundle is blocked.
- **Download progress**: watch the native log during a sync that downloads a bundle. It shows one line per progress value.

## Notes

- The app uses `com.example.plugin` as its ID, like the other example apps. Uninstall the other example apps first, because an install over another example keeps its data.
- The app contains no app ID. Enter the ID of one of your own apps in the form.
