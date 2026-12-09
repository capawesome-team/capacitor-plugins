# Capacitor Android Restore Credentials Plugin

Capacitor plugin for zero-tap sign-in restoration on Android via the Restore Credentials API.

<div class="capawesome-z29o10a">
  <a href="https://capawesome.io/" target="_blank">
    <img alt="Try Capawesome Cloud free for 14 days — iOS builds without a Mac" src="https://capawesome.io/assets/banners/cloud-free-trial-capacitor-apps.png" />
  </a>
</div>

## Features

The Capacitor Android Restore Credentials plugin lets your app sign users in again on a new Android device without any interaction. Here are some of the key features:

- 📲 **Zero-tap sign-in restoration**: Sign users in again on a new Android device without any user interaction.
- 🔑 **Restore credentials**: Create, get and clear the restore credential of your app via the [Restore Credentials API](https://developer.android.com/identity/sign-in/restore-credentials) of Credential Manager.
- ☁️ **Cloud backup and device transfer**: The restore credential reaches the new device by a device-to-device transfer or from an end-to-end encrypted cloud backup.
- 🌐 **WebAuthn standard**: The requests and responses are WebAuthn JSON, so any WebAuthn server library can create and verify them.
- 🧩 **Any sign-in method**: Works with passwords, OAuth, social sign-in and passkeys, because the restore credential is created after the sign-in.
- 🤝 **Compatibility**: Works alongside the [Apple Sign-In](https://capawesome.io/docs/sdks/capacitor/apple-sign-in/), [Google Sign-In](https://capawesome.io/docs/sdks/capacitor/google-sign-in/), [OAuth](https://capawesome.io/docs/sdks/capacitor/oauth/) and [Passkeys](https://capawesome.io/docs/sdks/capacitor/passkeys/) plugins.
- 🔁 **Up-to-date**: Always supports the latest Capacitor version.

Missing a feature? Just [open an issue](https://github.com/capawesome-team/capacitor-plugins/issues) and we'll take a look!

## Use Cases

The Android Restore Credentials plugin is typically used to keep users signed in when they switch to a new device, for example:

- **Device migration**: Sign users in again automatically when they set up a new Android device and restore their data.
- **Google Play requirement**: From April 2027, Google Play [requires](https://support.google.com/googleplay/android-developer/answer/17492799) apps with user sign-in to support zero-tap sign-in restoration. This plugin provides the part that runs in your app.
- **Less sign-in friction**: Spare your users passwords, one-time codes and sign-in screens on the first start on a new device.

## Compatibility

| Plugin Version | Capacitor Version | Status         |
| -------------- | ----------------- | -------------- |
| 0.1.x          | >=9.x.x           | Active support |

## Installation

You can use our **AI-Assisted Setup** to install the plugin.
Paste the following prompt into your AI tool:

```
Install the `@capawesome/capacitor-android-restore-credentials` plugin in this project, following https://capawesome.io/docs/sdks/capacitor/android-restore-credentials.md. Use the plugin version that fits my Capacitor version. If you cannot run commands, read that page and give me the steps to do it myself.
```

If you prefer **Manual Setup**, install the plugin by running the following commands and follow the platform-specific instructions below:

```bash
npm install @capawesome/capacitor-android-restore-credentials
npx cap sync
```

This plugin is only available on **Android**. On iOS and Web, `isAvailable()` resolves with `false` and all other methods reject as unimplemented.

### Android

#### Variables

This plugin will use the following project variables (defined in your app’s `variables.gradle` file):

- `$androidxCredentialsVersion` version of `androidx.credentials:credentials` and `androidx.credentials:credentials-play-services-auth` (default: `1.6.0`)

## Configuration

No configuration required for this plugin.

## Usage

The plugin covers the part that runs in your app. The requests are created and the responses are verified by your own server (see [Server](#server)). The following examples use placeholder URLs for it.

### Create a restore credential

Create a restore credential after the user has signed in, whatever sign-in method you use. The restore credential is created silently and is transferred to the new device when the user restores their data:

```typescript
import { AndroidRestoreCredentials } from '@capawesome/capacitor-android-restore-credentials';

const createRestoreCredential = async () => {
  const { isAvailable } = await AndroidRestoreCredentials.isAvailable();
  if (!isAvailable) {
    return;
  }
  // Request the WebAuthn creation options for the signed-in user from your server.
  const optionsResponse = await fetch(
    'https://example.com/restore-credential/registration-options',
    { method: 'POST' },
  );
  const requestJson = await optionsResponse.text();
  const { responseJson } =
    await AndroidRestoreCredentials.createRestoreCredential({ requestJson });
  // Let your server verify the response and store the public key.
  await fetch('https://example.com/restore-credential/registration', {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: responseJson,
  });
};
```

### Sign in with the restore credential

Get the restore credential when the app starts and the user is not signed in. On a new device, your server can then sign the user in without any interaction:

```typescript
import {
  AndroidRestoreCredentials,
  ErrorCode,
} from '@capawesome/capacitor-android-restore-credentials';

const signInWithRestoreCredential = async () => {
  const { isAvailable } = await AndroidRestoreCredentials.isAvailable();
  if (!isAvailable) {
    return;
  }
  // Request the WebAuthn request options from your server.
  const optionsResponse = await fetch(
    'https://example.com/restore-credential/authentication-options',
    { method: 'POST' },
  );
  const requestJson = await optionsResponse.text();
  try {
    const { responseJson } =
      await AndroidRestoreCredentials.getRestoreCredential({ requestJson });
    // Let your server verify the response and sign the user in.
    await fetch('https://example.com/restore-credential/authentication', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: responseJson,
    });
  } catch (error) {
    if (error.code === ErrorCode.RestoreCredentialNotFound) {
      // The device has no restore credential. Show your sign-in screen.
      return;
    }
    throw error;
  }
};
```

### Clear the restore credential

Clear the restore credential when the user signs out. Otherwise, the user would be signed in again on a new device:

```typescript
import { AndroidRestoreCredentials } from '@capawesome/capacitor-android-restore-credentials';

const clearRestoreCredential = async () => {
  await AndroidRestoreCredentials.clearRestoreCredential();
};
```

### Check if restore credentials are available

Check whether restore credentials are available before you call the other methods. On Android, this resolves with `true` if the device runs Android 9 (API level 28) or higher and has Google Play services 24.22 or higher. On iOS and Web, this always resolves with `false`:

```typescript
import { AndroidRestoreCredentials } from '@capawesome/capacitor-android-restore-credentials';

const isAvailable = async () => {
  const { isAvailable } = await AndroidRestoreCredentials.isAvailable();
  return isAvailable;
};
```

## API

<docgen-index>

* [`clearRestoreCredential()`](#clearrestorecredential)
* [`createRestoreCredential(...)`](#createrestorecredential)
* [`getRestoreCredential(...)`](#getrestorecredential)
* [`isAvailable()`](#isavailable)
* [Interfaces](#interfaces)

</docgen-index>

<docgen-api>
<!--Update the source file JSDoc comments and rerun docgen to update the docs below-->

### clearRestoreCredential()

```typescript
clearRestoreCredential() => Promise<void>
```

Delete the restore credential of the app from the device.

Call this method when the user signs out, so that the user
is not signed in again on a new device.

Only available on Android.

**Since:** 0.1.0

--------------------


### createRestoreCredential(...)

```typescript
createRestoreCredential(options: CreateRestoreCredentialOptions) => Promise<CreateRestoreCredentialResult>
```

Create a restore credential for the signed-in user.

Call this method after the user has signed in. The restore credential
is created without any user interaction and is transferred to a new
device when the user restores their data.

Only available on Android.

| Param         | Type                                                                                      |
| ------------- | ----------------------------------------------------------------------------------------- |
| **`options`** | <code><a href="#createrestorecredentialoptions">CreateRestoreCredentialOptions</a></code> |

**Returns:** <code>Promise&lt;<a href="#createrestorecredentialresult">CreateRestoreCredentialResult</a>&gt;</code>

**Since:** 0.1.0

--------------------


### getRestoreCredential(...)

```typescript
getRestoreCredential(options: GetRestoreCredentialOptions) => Promise<GetRestoreCredentialResult>
```

Get the restore credential to sign the user in on a new device.

Call this method when the app starts and the user is not signed in.
The call rejects with the `RESTORE_CREDENTIAL_NOT_FOUND` error code
if the device has no restore credential.

Only available on Android.

| Param         | Type                                                                                |
| ------------- | ----------------------------------------------------------------------------------- |
| **`options`** | <code><a href="#getrestorecredentialoptions">GetRestoreCredentialOptions</a></code> |

**Returns:** <code>Promise&lt;<a href="#getrestorecredentialresult">GetRestoreCredentialResult</a>&gt;</code>

**Since:** 0.1.0

--------------------


### isAvailable()

```typescript
isAvailable() => Promise<IsAvailableResult>
```

Check if restore credentials are available on this device.

On Android, this resolves to `true` if the device runs Android 9 (API level 28) or higher
and has Google Play services 24.22 or higher.
On iOS and Web, this always resolves to `false`.

**Returns:** <code>Promise&lt;<a href="#isavailableresult">IsAvailableResult</a>&gt;</code>

**Since:** 0.1.0

--------------------


### Interfaces


#### CreateRestoreCredentialResult

| Prop               | Type                | Description                                                                                                               | Since |
| ------------------ | ------------------- | ------------------------------------------------------------------------------------------------------------------------- | ----- |
| **`responseJson`** | <code>string</code> | The WebAuthn registration response as a JSON string. Send it to your server, which verifies it and stores the public key. | 0.1.0 |


#### CreateRestoreCredentialOptions

| Prop                  | Type                 | Description                                                                                                                                                                                                                                                                                                                       | Default            | Since |
| --------------------- | -------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------ | ----- |
| **`requestJson`**     | <code>string</code>  | The WebAuthn creation options (`PublicKeyCredentialCreationOptions`) from your server as a JSON string.                                                                                                                                                                                                                           |                    | 0.1.0 |
| **`skipCloudBackup`** | <code>boolean</code> | Whether to keep the restore credential on this device only. By default, the restore credential is also backed up to the cloud with end-to-end encryption if the device supports it. A restore credential that is kept on the device only is transferred by a device-to-device transfer, but not by a restore from a cloud backup. | <code>false</code> | 0.1.0 |


#### GetRestoreCredentialResult

| Prop               | Type                | Description                                                                                                             | Since |
| ------------------ | ------------------- | ----------------------------------------------------------------------------------------------------------------------- | ----- |
| **`responseJson`** | <code>string</code> | The WebAuthn authentication response as a JSON string. Send it to your server, which verifies it and signs the user in. | 0.1.0 |


#### GetRestoreCredentialOptions

| Prop              | Type                | Description                                                                                           | Since |
| ----------------- | ------------------- | ----------------------------------------------------------------------------------------------------- | ----- |
| **`requestJson`** | <code>string</code> | The WebAuthn request options (`PublicKeyCredentialRequestOptions`) from your server as a JSON string. | 0.1.0 |


#### IsAvailableResult

| Prop              | Type                 | Description                                               | Since |
| ----------------- | -------------------- | --------------------------------------------------------- | ----- |
| **`isAvailable`** | <code>boolean</code> | Whether restore credentials are available on this device. | 0.1.0 |

</docgen-api>

## Server

A restore credential is a WebAuthn public key credential. Your server acts as the WebAuthn relying party, the same way as for passkeys. It needs four endpoints:

1. **Registration options**: Return the WebAuthn creation options (`PublicKeyCredentialCreationOptions`) for the signed-in user as JSON. The `pubKeyCredParams` must contain ES256 (`alg: -7`). The `challenge` and the `user.id` must be base64url-encoded without padding.
2. **Registration**: Verify the response of `createRestoreCredential(...)` and store the public key and the credential ID for the user.
3. **Authentication options**: Return the WebAuthn request options (`PublicKeyCredentialRequestOptions`) as JSON, with a `challenge`, your `rpId` and no `allowCredentials`. This endpoint is called before the user is signed in.
4. **Authentication**: Find the stored public key by the credential ID of the response of `getRestoreCredential(...)`, verify the signature and sign the user in.

A WebAuthn server library such as [SimpleWebAuthn](https://simplewebauthn.dev/) (Node.js) or [java-webauthn-server](https://github.com/Yubico/java-webauthn-server) (Java) can create the options and verify the responses. Keep the following in mind:

- **No user verification**: A restore credential is created and used without a screen lock prompt, so the user verification flag of both responses is `false`. Your server must not require user verification for restore credentials. With SimpleWebAuthn, pass `requireUserVerification: false` to both verify functions.
- **Origin**: The origin of both responses is `android:apk-key-hash:<hash>`, where `<hash>` is the base64url-encoded SHA-256 fingerprint of the signing certificate of your app. Your server must expect this origin.
- **No Digital Asset Links**: The restore credential is bound to the package name and the signing certificate of your app. You do not need to host an `assetlinks.json` file for it.
- **Sign-out**: Delete the stored public key on your server when the user signs out, in addition to calling `clearRestoreCredential()`.

See [Implement Restore Credentials](https://developer.android.com/identity/sign-in/restore-credentials-implementation) in the Android documentation for all details.

## Testing

Keep the following in mind when testing your integration:

- **Google Play services**: Use a device or an emulator with a Google Play system image and Google Play services 24.22 or higher.
- **Restore without a second device**: Android Studio can back up and restore the data of an app on a single device or emulator. See [Test Restore Credentials](https://developer.android.com/identity/sign-in/test-restore-credentials) in the Android documentation.
- **Cloud backup**: A restore from a cloud backup needs a Google account and a screen lock (PIN, pattern or password) on the device. Without them, the restore credential is only kept on the device and is only transferred by a device-to-device transfer.

## Limitations

- **No restore during device setup**: Your app gets the restore credential while it runs, for example on its first start on the new device. A restore in the background during device setup is not supported, because it would have to call your server from native code before the web view exists.
- **One restore credential per app**: A device holds at most one restore credential per app. If several users are signed in, create the restore credential for the main account.
- **Google Play services required**: On devices without Google Play services 24.22 or higher, `isAvailable()` resolves with `false` and the other methods reject as unavailable.

## FAQ

### How is this plugin different from other similar plugins?

It is a thin, fully typed wrapper around the Restore Credentials API of Android's Credential Manager. It passes the WebAuthn JSON of your server through unchanged. It falls back to a device-only restore credential when a cloud backup is not possible. On iOS and Web, you can call `isAvailable()` safely, so your app needs no platform checks.

### Does this plugin make my app meet the Google Play requirement?

It provides the part that runs in your app: creating, getting and clearing the restore credential. To meet the requirement, your server must also create the requests and verify the responses (see [Server](#server)), and your app must sign the user in with the result when it starts on the new device. See the [Play Console Help](https://support.google.com/googleplay/android-developer/answer/17492799) for the full requirement.

### Do I need my own server to use this plugin?

Yes. The requests for `createRestoreCredential(...)` and `getRestoreCredential(...)` must be created by a WebAuthn server, and the responses must be verified by it. See the [Server](#server) section for more details.

### Are passkeys or Google Sign-In not enough?

No. According to Google, federated sign-in and passkeys alone do not meet the requirement, because the user still has to interact with them on the new device. A restore credential signs the user in without any interaction. You can keep your existing sign-in method and add the restore credential to it.

### Which devices support restore credentials?

Restore credentials are supported on Android 9 (API level 28) and higher with Google Play services 24.22 or higher. Use the `isAvailable()` method to check this at runtime.

### What happens if the device has no screen lock or no backup account?

A cloud backup of the restore credential needs a backup account and a screen lock. Without them, the plugin creates the restore credential for this device only. It is then transferred by a device-to-device transfer, but not by a restore from a cloud backup.

### Does this plugin work on iOS or Web?

No, the Restore Credentials API only exists on Android. On iOS and Web, `isAvailable()` resolves with `false` and all other methods reject as unimplemented.

### Can I use this plugin with Ionic, React, Vue or Angular?

Yes, the plugin is framework-agnostic. It works in any Capacitor app regardless of the web framework, including Ionic with Angular, React, or Vue, as well as plain JavaScript projects.

## Related Plugins

- [Apple Sign-In](https://capawesome.io/docs/sdks/capacitor/apple-sign-in/): Sign in with Apple.
- [Google Sign-In](https://capawesome.io/docs/sdks/capacitor/google-sign-in/): Sign in with Google.
- [OAuth](https://capawesome.io/docs/sdks/capacitor/oauth/): Communicate with OAuth 2.0 and OpenID Connect providers.
- [Passkeys](https://capawesome.io/docs/sdks/capacitor/passkeys/): Create and authenticate with passkeys based on the WebAuthn standard.
- [Secure Preferences](https://capawesome.io/docs/sdks/capacitor/secure-preferences/): Securely store key/value pairs such as passwords or tokens.

## Newsletter

Stay up to date with the latest news and updates about the Capawesome, Capacitor, and Ionic ecosystem by subscribing to our [Capawesome Newsletter](https://cloud.capawesome.io/newsletter/).

## Changelog

See [CHANGELOG.md](https://github.com/capawesome-team/capacitor-plugins/blob/main/packages/android-restore-credentials/CHANGELOG.md).

## License

See [LICENSE](https://github.com/capawesome-team/capacitor-plugins/blob/main/packages/android-restore-credentials/LICENSE).
