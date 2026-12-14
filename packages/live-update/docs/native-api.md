# Native API

The JavaScript API of this plugin updates the main web app of your Capacitor app. The native API updates every other web app in the same native app, for example a web app that another Capacitor plugin shows in its own web view.

Each of these web apps is its own app in Capawesome Cloud, with its own bundles, its own channel and its own state on the device. A live update of one web app never changes another one.

The native API is available on Android and iOS. If you use Ionic Portals or Federated Capacitor, use the [Ionic Live Update Provider SDK integration](./ionic-live-update-provider-sdk-integration.md) instead. It is built on the same class.

## Contents

- [How it works](#how-it-works)
- [Installation](#installation)
- [Use it in your own plugin](#use-it-in-your-own-plugin)
- [Usage](#usage)
- [Configuration](#configuration)
- [Native version](#native-version)
- [Bundle storage](#bundle-storage)
- [Limitations](#limitations)

## How it works

One `LiveUpdateApp` object stands for one app in Capawesome Cloud:

- `sync()` asks Capawesome Cloud for the latest bundle of the app, downloads it and saves it as the bundle in use.
- `bundleDirectory` on iOS and `getBundleDirectory()` on Android return the folder of the bundle in use. Your code loads the `index.html` of this folder into its web view.
- Without a bundle, the folder is `nil` on iOS and `null` on Android. Ship your web app with your native code and load it in this case. Then the web app also works on the first launch and without a network connection.

A sync never reloads a web view. Your code decides when it reads the folder again, for example the next time the web view opens.

## Installation

Install the plugin in the Capacitor app as described in the [README](../README.md#installation). The native API needs no `LiveUpdate` configuration in the Capacitor config, and it works next to the JavaScript API.

Then create one app in Capawesome Cloud for each web app and upload its bundles with the [Capawesome CLI](https://capawesome.io/docs/cloud/cli/) as usual.

## Use it in your own plugin

A Capacitor plugin of your own can use the native API to update the web app that it shows. Your plugin needs this plugin at build time, so add it in three places.

**1. The `package.json` of your plugin.** Add this plugin as a peer dependency:

```json
{
  "peerDependencies": {
    "@capawesome/capacitor-live-update": ">=9.0.0"
  }
}
```

**2. The `android/build.gradle` of your plugin.** Add the project of this plugin to the `dependencies` block:

```groovy
dependencies {
    implementation project(':capawesome-capacitor-live-update')
}
```

**3. The `Package.swift` of your plugin.** Add the package of this plugin to the `dependencies` of the package, and its product to the `dependencies` of your target:

```swift
// In the `dependencies` of the package:
.package(name: "CapawesomeCapacitorLiveUpdate", path: "../@capawesome/capacitor-live-update")

// In the `dependencies` of your target:
.product(name: "CapawesomeCapacitorLiveUpdate", package: "CapawesomeCapacitorLiveUpdate")
```

The path leads from the folder of your plugin in `node_modules` to the folder of this plugin. If the name of your plugin has a scope, such as `@my-org/checkout`, the path is `../../@capawesome/capacitor-live-update`.

An app that uses your plugin must install this plugin as well:

```bash
npm install @capawesome/capacitor-live-update
npx cap sync
```

The Capacitor CLI only adds the plugins of the app's own `package.json` to the native projects. Without this step, the native build of the app fails.

## Usage

### Sync

#### Android

```java
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.capawesome.capacitorjs.plugins.liveupdate.LiveUpdateApp;
import io.capawesome.capacitorjs.plugins.liveupdate.LiveUpdateAppConfig;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.results.SyncResult;
import io.capawesome.capacitorjs.plugins.liveupdate.interfaces.NonEmptyCallback;
import java.io.File;

public class CheckoutWebApp {

    private final LiveUpdateApp app;

    public CheckoutWebApp(@NonNull Context context) throws Exception {
        LiveUpdateAppConfig config = new LiveUpdateAppConfig("6e351b4f-69a7-415e-a057-4567df7ffe94").setChannel("production");
        app = new LiveUpdateApp(context, config);
    }

    /** Returns the folder to load, or null to load the web app that ships with your native code. */
    @Nullable
    public File getDirectory() {
        return app.getBundleDirectory();
    }

    public void sync() {
        app.sync(
            new NonEmptyCallback<SyncResult>() {
                @Override
                public void success(@NonNull SyncResult result) {
                    // The ID of the new bundle, or null if there was no new bundle.
                    String nextBundleId = result.getNextBundleId();
                }

                @Override
                public void error(@NonNull Exception exception) {
                    // The bundle in use stays as it is.
                }
            }
        );
    }
}
```

The callbacks can be called on a background thread.

#### iOS

With Swift Package Manager the module is `LiveUpdatePlugin`. With CocoaPods import `CapawesomeCapacitorLiveUpdate` instead.

```swift
import Foundation
import LiveUpdatePlugin

final class CheckoutWebApp {
    private let app: LiveUpdateApp

    init() throws {
        let config = LiveUpdateAppConfig(appId: "6e351b4f-69a7-415e-a057-4567df7ffe94", channel: "production")
        app = try LiveUpdateApp(config: config)
    }

    /// The folder to load, or nil to load the web app that ships with your native code.
    var directory: URL? {
        return app.bundleDirectory
    }

    func sync() async throws {
        let result = try await app.sync()
        // The ID of the new bundle, or nil if there was no new bundle.
        print(result.nextBundleId ?? "No new bundle")
    }
}
```

### Check for a bundle before the download

`fetchLatestBundle()` returns the latest bundle of the channel with its [custom properties](https://capawesome.io/docs/cloud/live-updates/bundles/#custom-properties), without a download. Use it to decide what to do before you call `sync()`. The following examples read a custom property with the name `forced`, which you set at the upload with `--custom-property forced=true`.

#### Android

```java
import androidx.annotation.NonNull;
import io.capawesome.capacitorjs.plugins.liveupdate.LiveUpdateApp;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.results.FetchLatestBundleResult;
import io.capawesome.capacitorjs.plugins.liveupdate.interfaces.NonEmptyCallback;
import org.json.JSONObject;

public class CheckoutUpdateCheck {

    public static void run(@NonNull LiveUpdateApp app) {
        app.fetchLatestBundle(
            new NonEmptyCallback<FetchLatestBundleResult>() {
                @Override
                public void success(@NonNull FetchLatestBundleResult latestBundle) {
                    String bundleId = latestBundle.getBundleId();
                    JSONObject customProperties = latestBundle.getCustomProperties();
                    boolean isNew = bundleId != null && !bundleId.equals(app.getBundleId());
                    boolean isForced = isNew && customProperties != null && "true".equals(customProperties.optString("forced"));
                    // Wait for `sync()` before you open the web view if `isForced` is true.
                }

                @Override
                public void error(@NonNull Exception exception) {
                    // Open the web view with the bundle in use.
                }
            }
        );
    }
}
```

#### iOS

```swift
import Foundation
import LiveUpdatePlugin

func isForcedUpdateAvailable(app: LiveUpdateApp) async throws -> Bool {
    let latestBundle = try await app.fetchLatestBundle()
    guard let bundleId = latestBundle.bundleId, bundleId != app.bundleId else {
        return false
    }
    return latestBundle.customProperties?["forced"] as? String == "true"
}
```

### Show the download progress

Set a listener to show the progress of a download, for example while your web view waits for `sync()`.

#### Android

```java
import androidx.annotation.NonNull;
import io.capawesome.capacitorjs.plugins.liveupdate.LiveUpdateApp;

public class CheckoutDownloadProgress {

    public static void show(@NonNull LiveUpdateApp app) {
        app.setDownloadBundleProgressListener((downloadedBytes, totalBytes) -> {
            long percent = Math.min(100, downloadedBytes * 100 / totalBytes);
            // Show the value. This code can run on a background thread.
        });
    }
}
```

#### iOS

```swift
import Foundation
import LiveUpdatePlugin

func showDownloadProgress(of app: LiveUpdateApp) {
    app.downloadBundleProgressListener = { downloadedBytes, totalBytes in
        let percent = min(100, downloadedBytes * 100 / totalBytes)
        // Show the value. This code can run on a background thread.
        print(percent)
    }
}
```

The listener is called for a download that this object started:

- A bundle that is already on the device is not downloaded again, so the listener is not called for it.
- Two objects with the same app ID that sync at the same time share one download. Only the object that started it is called.
- The listener is not called while the size of the download is unknown.
- The calls can come from several threads, so a value can be lower than the one before. Use the values for a progress bar and nothing else.

On iOS, capture your own object weakly in the closure if that object holds the `LiveUpdateApp`.

### Roll back a bundle

Call `rollback(...)` with the ID of a bundle that does not work, for example when your web app did not start with it:

- The bundle is blocked on this device. A later `sync()` does not install it again, although `fetchLatestBundle()` still returns it. Upload a new bundle to fix the problem.
- The next update check reports the bundle as a failed update.
- The `LiveUpdateApp` has no bundle anymore. The folder is `nil` or `null` until the next sync, so your code loads the web app that ships with your native code. If a newer bundle is already on the device, the next sync uses it again without a new download.

A `LiveUpdateApp` cannot know whether your web app has started, so your code decides when a bundle has failed. The following examples decide it when the web view opens the next time. They remember the bundle that the web view opened, and your web app confirms its start through your own bridge to your native code. A bundle that was opened and never confirmed is rolled back.

Call `open()` before your web view opens and load the folder that it returns. Call `confirm()` when your web app tells your native code that it has started.

#### Android

```java
import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.capawesome.capacitorjs.plugins.liveupdate.LiveUpdateApp;
import java.io.File;

public class CheckoutBundleGuard {

    private static final String OPENED_BUNDLE_ID_KEY = "openedBundleId";

    private final LiveUpdateApp app;
    private final SharedPreferences preferences;

    public CheckoutBundleGuard(@NonNull Context context, @NonNull LiveUpdateApp app) {
        this.app = app;
        this.preferences = context.getSharedPreferences("checkout_bundle_guard", Context.MODE_PRIVATE);
    }

    /** Returns the folder to load, or null to load the web app that ships with your native code. */
    @Nullable
    public File open() {
        String unconfirmedBundleId = preferences.getString(OPENED_BUNDLE_ID_KEY, null);
        if (unconfirmedBundleId != null) {
            app.rollback(unconfirmedBundleId);
        }
        preferences.edit().putString(OPENED_BUNDLE_ID_KEY, app.getBundleId()).apply();
        return app.getBundleDirectory();
    }

    public void confirm() {
        preferences.edit().remove(OPENED_BUNDLE_ID_KEY).apply();
    }
}
```

#### iOS

```swift
import Foundation
import LiveUpdatePlugin

final class CheckoutBundleGuard {
    private let app: LiveUpdateApp
    private let openedBundleIdKey = "checkout_opened_bundle_id"

    init(app: LiveUpdateApp) {
        self.app = app
    }

    /// Returns the folder to load, or nil to load the web app that ships with your native code.
    func open() -> URL? {
        if let unconfirmedBundleId = UserDefaults.standard.string(forKey: openedBundleIdKey) {
            app.rollback(bundleId: unconfirmedBundleId)
        }
        UserDefaults.standard.set(app.bundleId, forKey: openedBundleIdKey)
        return app.bundleDirectory
    }

    func confirm() {
        UserDefaults.standard.removeObject(forKey: openedBundleIdKey)
    }
}
```

## Configuration

| Value          | Type   | Description                                                                                                                                          |
| -------------- | ------ | ---------------------------------------------------------------------------------------------------------------------------------------------------- |
| `appId`        | string | The ID of the app in Capawesome Cloud. Required. A value that is not a UUID fails with `appId must be a UUID.`.                                      |
| `channel`      | string | The [channel](https://capawesome.io/docs/cloud/live-updates/channels/) to get bundles from.                                                          |
| `httpTimeout`  | number | The timeout in milliseconds for HTTP requests. Default: `60000`.                                                                                     |
| `publicKey`    | string | The public key to verify the integrity of the bundle, as a PEM-encoded RSA public key in one line. Turns on the verification of signed bundles.      |
| `serverDomain` | string | The API domain of the Capawesome Cloud server **without** scheme or path. Default: `api.cloud.capawesome.io`.                                        |
| `versionCode`  | string | The version code that the web app is built for. See [Native version](#native-version). Default: the version code of the native app.                  |
| `versionName`  | string | The version name that the web app is built for. See [Native version](#native-version). Default: the version name of the native app.                  |

On Android, pass the app ID to the constructor of `LiveUpdateAppConfig` and set the other values with its `set...` functions. On iOS, pass all values to the initializer of `LiveUpdateAppConfig`.

We recommend to sign your bundles in production. See [Code Signing](https://capawesome.io/docs/cloud/live-updates/code-signing/) for how to create a key pair and upload signed bundles.

## Native version

A bundle must only reach a device whose native code can run it. By default, a `LiveUpdateApp` follows the native app:

- The update check sends the version name and the version code of the native app. So [versioned bundles](https://capawesome.io/docs/cloud/live-updates/bundles/#versioned-bundles) work as in the main web app.
- When the version name or the version code of the native app changes, the `LiveUpdateApp` forgets its bundle. The folder is `nil` or `null` again until the next sync.

Set `versionName`, `versionCode` or both if your web app depends on other native code than the app's, for example on the version of the plugin that shows it:

- The update check sends each value that you set in place of the value of the native app.
- The `LiveUpdateApp` forgets its bundle when one of these values changes, also when you set one for the first time or remove it. A new version of the native app alone keeps the bundle.

`versionName` must start with a number, such as `1.2.0`, and `versionCode` must be a whole number, such as `12`. Then Capawesome Cloud can compare them with the range of a versioned bundle. The version type of the app in Capawesome Cloud decides which of the two a range uses. New apps use version names. See [Migrate from version codes](https://capawesome.io/docs/cloud/live-updates/bundles/#migrate-from-version-codes).

## Bundle storage

- Each app ID has its own folder for its bundles and its own state. Both are separate from the bundles of the JavaScript API, so `getBundles()`, `deleteBundle()`, `reset()` and `ready()` never change them.
- All `LiveUpdateApp` objects with the same app ID share one state. Give all of them the same configuration. An app ID can use only one channel and one native version at a time.
- A bundle that was replaced by a sync or rolled back is deleted at the next start of the native app, not right away, because a web view may still show it.
- The device ID and the custom ID are the same as in the JavaScript API.
- A failed download or a rollback is reported with the next update check of the same app ID. Only the latest one is kept until then.
- A bundle with a URL template that failed the signature verification is not downloaded again with the same public key.

## Limitations

- There is no automatic rollback. A bundle stays in use until a newer bundle replaces it or your code calls [`rollback(...)`](#roll-back-a-bundle).
- There is no JavaScript API for these web apps. Call the native API from your native code.
