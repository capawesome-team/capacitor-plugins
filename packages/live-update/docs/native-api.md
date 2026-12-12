# Native API

The JavaScript API of this plugin updates the main web app of your Capacitor app. The native API updates every other web app in the same native app, for example a web app that another Capacitor plugin shows in its own web view.

Each of these web apps is its own app in Capawesome Cloud, with its own bundles, its own channel and its own state on the device. A live update of one web app never changes another one.

The native API is available on Android and iOS. If you use Ionic Portals or Federated Capacitor, use the [Ionic Live Update Provider SDK integration](./ionic-live-update-provider-sdk-integration.md) instead. It is built on the same class.

## Contents

- [How it works](#how-it-works)
- [Installation](#installation)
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

## Configuration

| Value          | Type   | Description                                                                                                                                          |
| -------------- | ------ | ---------------------------------------------------------------------------------------------------------------------------------------------------- |
| `appId`        | string | The ID of the app in Capawesome Cloud. Required. A value that is not a UUID fails with `appId must be a UUID.`.                                      |
| `channel`      | string | The [channel](https://capawesome.io/docs/cloud/live-updates/channels/) to get bundles from.                                                          |
| `httpTimeout`  | number | The timeout in milliseconds for HTTP requests. Default: `60000`.                                                                                     |
| `publicKey`    | string | The public key to verify the integrity of the bundle, as a PEM-encoded RSA public key in one line. Turns on the verification of signed bundles.      |
| `serverDomain` | string | The API domain of the Capawesome Cloud server **without** scheme or path. Default: `api.cloud.capawesome.io`.                                        |
| `versionName`  | string | The native version that the web app is built for. See [Native version](#native-version). Default: the version of the native app.                     |

On Android, pass the app ID to the constructor of `LiveUpdateAppConfig` and set the other values with its `set...` functions. On iOS, pass all values to the initializer of `LiveUpdateAppConfig`.

We recommend to sign your bundles in production. See [Code Signing](https://capawesome.io/docs/cloud/live-updates/code-signing/) for how to create a key pair and upload signed bundles.

## Native version

A bundle must only reach a device whose native code can run it. By default, a `LiveUpdateApp` follows the native app:

- The update check sends the version name and the version code of the native app. So [versioned bundles](https://capawesome.io/docs/cloud/live-updates/bundles/#versioned-bundles) work as in the main web app.
- When the version name or the version code of the native app changes, the `LiveUpdateApp` forgets its bundle. The folder is `nil` or `null` again until the next sync.

Set `versionName` if your web app depends on other native code than the app's, for example on the version of the plugin that shows it:

- The update check sends this value as the version name. The version code stays the one of the native app.
- The `LiveUpdateApp` forgets its bundle only when this value changes. A new version of the native app alone keeps the bundle.

The value must start with a number, such as `1.2.0`, so that Capawesome Cloud can compare it with the range of a versioned bundle.

## Bundle storage

- Each app ID has its own folder for its bundles and its own state. Both are separate from the bundles of the JavaScript API, so `getBundles()`, `deleteBundle()`, `reset()` and `ready()` never change them.
- All `LiveUpdateApp` objects with the same app ID share one state. Give all of them the same configuration. An app ID can use only one channel and one `versionName` at a time.
- A bundle that was replaced by a sync is deleted at the next start of the native app, not right after the sync, because a web view may still show it.
- The device ID and the custom ID are the same as in the JavaScript API.
- A failed download is reported with the next update check of the same app ID.

## Limitations

- There is no automatic rollback. A bundle that was downloaded and verified stays in use until a newer bundle replaces it.
- There is no download progress.
- There is no JavaScript API for these web apps. Call the native API from your native code.
