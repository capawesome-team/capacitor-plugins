# Capacitor Vault Plugin

Capacitor plugin to securely store key/value pairs in lockable, biometric-protected vaults.

<div class="capawesome-z29o10a">
  <a href="https://capawesome.io/" target="_blank">
    <img alt="Ship a fix in one command with Capawesome Cloud Live Updates, no store review" src="https://capawesome.io/assets/banners/cloud-ship-a-fix-in-one-command.png" />
  </a>
</div>

## Features

The Capacitor Vault plugin is one of the most complete secure storage solutions for Capacitor apps. Here are some of the key features:

- 🖥️ **Cross-platform**: Native secure vault on Android and iOS, with a `localStorage`-backed web implementation for development.
- 🔒 **Secure**: Hardware-backed encryption via the [Android Keystore](https://developer.android.com/privacy-and-security/keystore) and [iOS Keychain](https://developer.apple.com/documentation/security/keychain-services).
- 🔓 **Lockable**: Unlock once with a biometric or passcode prompt, then perform many read/write operations until `lock()` is called.
- ⏱️ **Auto-lock**: Automatically lock the vault after the app has been backgrounded for a configurable duration.
- 🗂️ **Multi-vault**: Create multiple independent vaults with different configurations on the same device.
- 🔐 **Multiple vault types**: Authenticate with biometrics, the device passcode, either, or a custom passcode set by your app.
- ♻️ **Key invalidation**: Optionally invalidate the encryption key when the device's biometric set changes.
- 🚨 **Error Codes**: Provides detailed error codes for better error handling.
- ✨ **Customizable**: Customize the authentication prompt with a title, subtitle, and button text.
- 🤝 **Compatibility**: Compatible with the [Biometrics](https://capawesome.io/docs/sdks/capacitor/biometrics/) and [Secure Preferences](https://capawesome.io/docs/sdks/capacitor/secure-preferences/) plugins.
- 📦 **CocoaPods & SPM**: Supports CocoaPods and Swift Package Manager for iOS.
- 🔁 **Up-to-date**: Always supports the latest Capacitor version.
- ⭐️ **Support**: Priority support from the Capawesome Team.
- ✨ **Handcrafted**: Built from the ground up with care and expertise, not forked or AI-generated.

Missing a feature? Just [open an issue](https://github.com/capawesome-team/capacitor-plugins/issues) and we'll take a look!

## Use Cases

The Vault plugin is typically used whenever access to stored data should require an explicit user authentication, for example:

- **App lock**: Protect sensitive parts of your app behind a biometric or device-passcode prompt.
- **Password managers**: Store user credentials that are only readable after the user unlocks the vault.
- **Authenticator apps**: Keep TOTP secrets locked until the user authenticates.
- **Master key storage**: Protect the master password or encryption key that guards other data, such as an encrypted database.
- **Session protection**: Automatically lock stored data when the app has been backgrounded for a configurable duration.

## Compatibility

| Plugin Version | Capacitor Version | Status         |
| -------------- | ----------------- | -------------- |
| 0.3.x          | >=9.x.x           | Active support |
| 0.2.x          | 8.x.x             | Deprecated     |
| 0.1.x          | 8.x.x             | Deprecated     |

## Demo

A working example can be found [here](https://github.com/capawesome-team/capacitor-vault-demo).

| Android                                                                                                                                                | iOS                                                                                                                                                |
| ------------------------------------------------------------------------------------------------------------------------------------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------- |
| <video src="https://capawesome.io/docs/assets/videos/posts/announcing-the-capacitor-vault-plugin/vault-demo-android.mp4" width="324" controls></video> | <video src="https://capawesome.io/docs/assets/videos/posts/announcing-the-capacitor-vault-plugin/vault-demo-ios.mp4" width="266" controls></video> |

## Guides

- [Announcing the Capacitor Vault Plugin](https://capawesome.io/blog/announcing-the-capacitor-vault-plugin/)
- [Alternatives to Ionic Enterprise Plugins](https://capawesome.io/blog/alternatives-to-ionic-enterprise-plugins/)
- [Alternative to the Ionic Identity Vault Plugin](https://capawesome.io/blog/alternative-to-ionic-identity-vault-plugin/)

## Videos

- [How to Secure Sensitive Data Using Capacitor Vault Plugin](https://youtu.be/wCNMqVBnQqs?si=mePC0ADiRHy_rFQz)

## Installation

This plugin is only available with a [Capawesome Cloud](https://capawesome.io/pricing/) plan.
First, make sure you have the Capawesome npm registry set up.
You can do this by running the following commands:

```
npm config set @capawesome-team:registry https://npm.registry.capawesome.io
npm config set //npm.registry.capawesome.io/:_authToken <YOUR_LICENSE_KEY>
```

**Attention**: Replace `<YOUR_LICENSE_KEY>` with your license key. See [License Keys](https://capawesome.io/docs/cloud/license-keys/) to learn how to get one.

Next, you can use our **AI-Assisted Setup** to install the plugin.
Paste the following prompt into your AI tool:

```
Install the `@capawesome-team/capacitor-vault` plugin in this project, following https://capawesome.io/docs/sdks/capacitor/vault.md. The Capawesome npm registry is already set up. Use the plugin version that fits my Capacitor version. If you cannot run commands, read that page and give me the steps to do it myself.
```

If you prefer **Manual Setup**, install the plugin by running the following commands and follow the platform-specific instructions below:

```bash
npm install @capawesome-team/capacitor-vault
npx cap sync
```

### Android

#### Minimum Android version

The `DEVICE_PASSCODE` and `BIOMETRIC_OR_DEVICE_PASSCODE` vault types require Android API 30 (Android 11) or higher. On lower versions, `initialize(...)` will reject with the `AUTHENTICATOR_UNAVAILABLE` error code. The `BIOMETRIC` and `CUSTOM_PASSCODE` vault types are supported on all supported Android versions, and `CUSTOM_PASSCODE` does not need a screen lock.

#### Variables

If needed, you can define the following project variables in your app's `variables.gradle` file to change the default version of the dependencies:

- `$androidxBiometricVersion` version of `androidx.biometric:biometric` (default: `1.4.0`)
- `$androidxLifecycleProcessVersion` version of `androidx.lifecycle:lifecycle-process` (default: `2.11.1`)

This can be useful if you encounter dependency conflicts with other plugins in your project.

### iOS

#### Privacy Descriptions

Add the `NSFaceIDUsageDescription` key to the `ios/App/App/Info.plist` file, which tells the user why your app needs access to Face ID:

```xml
<key>NSFaceIDUsageDescription</key>
<string>This app uses Face ID to unlock your data.</string>
```

### Web

**Attention**: The web implementation uses `localStorage` to make cross-platform development easier. It is intended for development and testing purposes only and should NOT be used in production.

## Configuration

No configuration required for this plugin.

## Usage

The following examples show how to initialize a vault, check whether one exists, unlock and lock it, use a custom passcode, store and retrieve values, clear or destroy it, and listen for lock and unlock events.

### Initialize the vault

Initialize the vault with the desired configuration once per session before calling any other method. The `lockAfterBackgrounded` option automatically locks the vault after the app has been backgrounded for the given duration in milliseconds:

```typescript
import { Vault, VaultType, ErrorCode } from '@capawesome-team/capacitor-vault';

const options = {
  type: VaultType.Biometric,
  title: 'Unlock vault',
  cancelButtonText: 'Cancel',
  lockAfterBackgrounded: 30000,
};

// Call once per session before any other method.
const initialize = async () => {
  try {
    await Vault.initialize(options);
  } catch (error) {
    if (error.code === ErrorCode.AuthenticatorUnavailable) {
      // No passcode or biometrics set up.
    } else if (error.code === ErrorCode.KeyInvalidated) {
      // All values are lost; start over.
      await Vault.destroy();
      await Vault.initialize(options);
    } else {
      throw error;
    }
  }
};
```

### Check whether a vault exists

Check whether a vault was created in a previous session, for example to decide between a fresh setup and an unlock flow:

```typescript
import { Vault } from '@capawesome-team/capacitor-vault';

// Check whether a vault was created in a previous session.
const exists = async () => {
  const { exists } = await Vault.exists();
  return exists;
};
```

### Unlock and lock the vault

Unlocking prompts the user for biometric authentication or the device credential, depending on the vault's type. Once unlocked, you can perform many read and write operations until the vault is locked again:

```typescript
import { Vault, ErrorCode } from '@capawesome-team/capacitor-vault';

// Prompt the user for biometric authentication.
const unlock = async () => {
  try {
    await Vault.unlock();
  } catch (error) {
    if (error.code === ErrorCode.UnlockCanceled) {
      console.log('The user canceled the authentication prompt.');
    } else if (error.code === ErrorCode.AuthenticatorLockedOut) {
      console.log('Biometrics are locked until the device is unlocked with its passcode.');
    } else if (error.code === ErrorCode.KeyInvalidated) {
      // All values are lost; start over.
      await Vault.destroy();
      await initialize(); // See "Initialize the vault".
    } else {
      throw error;
    }
  }
};

// Check whether the vault is currently locked.
const isLocked = async () => {
  const { isLocked } = await Vault.isLocked();
  return isLocked;
};

// Lock the vault manually.
const lock = async () => {
  await Vault.lock();
};
```

### Use a custom passcode

A `CUSTOM_PASSCODE` vault is unlocked with a passcode that your app sets, so it works without a device passcode or biometrics and on every supported Android version. Your app shows its own passcode screen, and the plugin only verifies the passcode and never shows a prompt. Use `exists()` to decide between a setup screen and an unlock screen:

```typescript
import { Vault, VaultType, ErrorCode } from '@capawesome-team/capacitor-vault';

// Call once per session before any other method.
const initialize = async () => {
  await Vault.initialize({
    type: VaultType.CustomPasscode,
    lockAfterBackgrounded: 900000,
  });
};

// Create the vault with the passcode the user chose on your setup screen.
// The vault is unlocked afterwards. Three wrong passcodes in a row delete it.
const setPasscode = async (passcode: string) => {
  await Vault.setPasscode({ passcode, failedUnlockCountLimit: 3 });
};

// Verify the passcode the user entered on your unlock screen.
const unlock = async (passcode: string) => {
  try {
    await Vault.unlock({ passcode });
  } catch (error) {
    if (error.code === ErrorCode.PasscodeInvalid) {
      // `remainingAttemptCount` is only set when a limit was configured.
      console.log(`Attempts left: ${error.data?.remainingAttemptCount}`);
    } else if (error.code === ErrorCode.PasscodeLimitReached) {
      // The vault and all values were deleted. Show the setup screen again.
    } else {
      throw error;
    }
  }
};

// Change the passcode while the vault is unlocked.
// Verifying the old passcode first is up to your app.
const changePasscode = async (oldPasscode: string, newPasscode: string) => {
  await Vault.unlock({ passcode: oldPasscode });
  await Vault.setPasscode({ passcode: newPasscode, failedUnlockCountLimit: 3 });
};
```

The plugin enforces no passcode policy, so your app decides the length and format. A short passcode protects less than the device credential: set `failedUnlockCountLimit` and keep `lockAfterBackgrounded` short. The iOS simulator accepts any passcode, so test the wrong-passcode handling on a real device.

### Store and retrieve values

Store, retrieve, and remove key/value pairs. The vault must be unlocked before calling these methods:

```typescript
import { Vault, ErrorCode } from '@capawesome-team/capacitor-vault';

// Store a value.
const setValue = async () => {
  await Vault.setValue({ key: 'token', value: 'abc123' });
};

// Retrieve a value.
const getValue = async () => {
  try {
    const { value } = await Vault.getValue({ key: 'token' });
    return value;
  } catch (error) {
    if (error.code === ErrorCode.VaultLocked) {
      // Unlock the vault first.
    } else if (error.code === ErrorCode.DecryptionFailed) {
      // The value is unreadable; remove it.
      await Vault.removeValue({ key: 'token' });
      return null;
    }
    throw error;
  }
};

// Remove a single value.
const removeValue = async () => {
  await Vault.removeValue({ key: 'token' });
};

// List all keys currently stored in the vault.
const getKeys = async () => {
  const { keys } = await Vault.getKeys();
  return keys;
};
```

### Clear or destroy the vault

Remove all values while preserving the vault's configuration, or destroy the vault entirely so that it must be reinitialized before use:

```typescript
import { Vault } from '@capawesome-team/capacitor-vault';

// Remove all values without destroying the vault.
const clear = async () => {
  await Vault.clear();
};

// Permanently destroy the vault.
const destroy = async () => {
  await Vault.destroy();
};
```

### Listen for lock and unlock events

React to the vault being locked or unlocked, for example to navigate to a lock screen when the vault locks:

```typescript
import { Vault } from '@capawesome-team/capacitor-vault';

// React to lock and unlock events.
const addListeners = async () => {
  await Vault.addListener('lock', ({ vaultId, trigger }) => {
    console.log(`Vault ${vaultId} locked (trigger: ${trigger}).`);
  });
  await Vault.addListener('unlock', ({ vaultId }) => {
    console.log(`Vault ${vaultId} unlocked.`);
  });
};
```

## API

<docgen-index>

* [`clear(...)`](#clear)
* [`destroy(...)`](#destroy)
* [`exists(...)`](#exists)
* [`exportData(...)`](#exportdata)
* [`getKeys(...)`](#getkeys)
* [`getValue(...)`](#getvalue)
* [`importData(...)`](#importdata)
* [`initialize(...)`](#initialize)
* [`isEmpty(...)`](#isempty)
* [`isLocked(...)`](#islocked)
* [`lock(...)`](#lock)
* [`removeValue(...)`](#removevalue)
* [`setPasscode(...)`](#setpasscode)
* [`setValue(...)`](#setvalue)
* [`unlock(...)`](#unlock)
* [`addListener('lock', ...)`](#addlistenerlock-)
* [`addListener('unlock', ...)`](#addlistenerunlock-)
* [`removeAllListeners()`](#removealllisteners)
* [Interfaces](#interfaces)
* [Enums](#enums)

</docgen-index>

<docgen-api>
<!--Update the source file JSDoc comments and rerun docgen to update the docs below-->

### clear(...)

```typescript
clear(options?: ClearOptions | undefined) => Promise<void>
```

Remove all values from the vault while preserving its configuration.

The vault must be unlocked before calling this method.

| Param         | Type                                                  |
| ------------- | ----------------------------------------------------- |
| **`options`** | <code><a href="#clearoptions">ClearOptions</a></code> |

**Since:** 0.1.0

--------------------


### destroy(...)

```typescript
destroy(options?: DestroyOptions | undefined) => Promise<void>
```

Destroy the vault, removing all values and its configuration.

After calling this method, the vault must be reinitialized before use.

If the call rejects, part of the vault may remain. What remains keeps the
vault closed, and calling this method again finishes the removal.

| Param         | Type                                                      |
| ------------- | --------------------------------------------------------- |
| **`options`** | <code><a href="#destroyoptions">DestroyOptions</a></code> |

**Since:** 0.1.0

--------------------


### exists(...)

```typescript
exists(options?: ExistsOptions | undefined) => Promise<ExistsResult>
```

Check whether a vault with the given identifier exists on the device.

Returns `true` as long as the vault's encryption key or any stored
values exist, even if `initialize()` has not been called in the
current session. Useful for detecting whether a fresh setup or an
unlock flow is required. If the key is gone while values are still
stored, `initialize()` rejects with `KEY_INVALIDATED`.

| Param         | Type                                                    |
| ------------- | ------------------------------------------------------- |
| **`options`** | <code><a href="#existsoptions">ExistsOptions</a></code> |

**Returns:** <code>Promise&lt;<a href="#existsresult">ExistsResult</a>&gt;</code>

**Since:** 0.1.0

--------------------


### exportData(...)

```typescript
exportData(options?: ExportDataOptions | undefined) => Promise<ExportDataResult>
```

Export all values from the vault as a key/value map.

The vault must be unlocked before calling this method. Values that
cannot be decrypted are left out of the map and reported in the
`skippedCount` property.

**Note**: Designed for small datasets such as backup/restore flows.
The entire set of values is loaded into memory and serialized across
the Capacitor bridge in a single call. Avoid using this method on
vaults with large amounts of data to prevent out-of-memory errors.

| Param         | Type                                                            |
| ------------- | --------------------------------------------------------------- |
| **`options`** | <code><a href="#exportdataoptions">ExportDataOptions</a></code> |

**Returns:** <code>Promise&lt;<a href="#exportdataresult">ExportDataResult</a>&gt;</code>

**Since:** 0.1.0

--------------------


### getKeys(...)

```typescript
getKeys(options?: GetKeysOptions | undefined) => Promise<GetKeysResult>
```

Get a list of all keys stored in the vault.

The vault must be unlocked before calling this method.

| Param         | Type                                                      |
| ------------- | --------------------------------------------------------- |
| **`options`** | <code><a href="#getkeysoptions">GetKeysOptions</a></code> |

**Returns:** <code>Promise&lt;<a href="#getkeysresult">GetKeysResult</a>&gt;</code>

**Since:** 0.1.0

--------------------


### getValue(...)

```typescript
getValue(options: GetValueOptions) => Promise<GetValueResult>
```

Get the value associated with a key.

The vault must be unlocked before calling this method.

Rejects with `DECRYPTION_FAILED` if the stored value cannot be
decrypted.

| Param         | Type                                                        |
| ------------- | ----------------------------------------------------------- |
| **`options`** | <code><a href="#getvalueoptions">GetValueOptions</a></code> |

**Returns:** <code>Promise&lt;<a href="#getvalueresult">GetValueResult</a>&gt;</code>

**Since:** 0.1.0

--------------------


### importData(...)

```typescript
importData(options: ImportDataOptions) => Promise<void>
```

Import a key/value map into the vault, replacing all existing values.

The vault must be unlocked before calling this method. Any values
previously stored in the vault are removed before the new entries are
written. On partial failure, the vault may be left in an inconsistent
state — callers that need atomicity should call `exportData()` first
and re-import on failure.

**Note**: Designed for small datasets such as backup/restore flows.
The entire set of values is loaded into memory and serialized across
the Capacitor bridge in a single call. Avoid using this method on
vaults with large amounts of data to prevent out-of-memory errors.

| Param         | Type                                                            |
| ------------- | --------------------------------------------------------------- |
| **`options`** | <code><a href="#importdataoptions">ImportDataOptions</a></code> |

**Since:** 0.1.0

--------------------


### initialize(...)

```typescript
initialize(options: InitializeOptions) => Promise<void>
```

Initialize a vault with the given configuration.

Must be called once per session before any other method.

The `type`, `invalidateOnBiometricEnrollment` and `androidUseStrongBox`
options are baked into the encryption key at vault creation and cannot
be changed afterwards. Values passed for existing vaults are silently
ignored.

Rejects with `UNAVAILABLE` if `androidUseStrongBox` is set and the
device has no StrongBox, also for an existing vault.

Rejects with `KEY_INVALIDATED` if the encryption key is gone while
encrypted values are still stored. No new key is created in that case,
because it could not decrypt them.

`CUSTOM_PASSCODE` vaults get their key from `setPasscode()`, not from
this method. Initializing a `CUSTOM_PASSCODE` vault with another type,
or a vault of another type that already holds values as
`CUSTOM_PASSCODE`, rejects with `VAULT_TYPE_MISMATCH`.

| Param         | Type                                                            |
| ------------- | --------------------------------------------------------------- |
| **`options`** | <code><a href="#initializeoptions">InitializeOptions</a></code> |

**Since:** 0.1.0

--------------------


### isEmpty(...)

```typescript
isEmpty(options?: IsEmptyOptions | undefined) => Promise<IsEmptyResult>
```

Check whether the vault contains no values.

| Param         | Type                                                      |
| ------------- | --------------------------------------------------------- |
| **`options`** | <code><a href="#isemptyoptions">IsEmptyOptions</a></code> |

**Returns:** <code>Promise&lt;<a href="#isemptyresult">IsEmptyResult</a>&gt;</code>

**Since:** 0.1.0

--------------------


### isLocked(...)

```typescript
isLocked(options?: IsLockedOptions | undefined) => Promise<IsLockedResult>
```

Check whether the vault is currently locked.

Rejects with `VAULT_NOT_FOUND` if the vault has not been initialized
in the current session.

| Param         | Type                                                        |
| ------------- | ----------------------------------------------------------- |
| **`options`** | <code><a href="#islockedoptions">IsLockedOptions</a></code> |

**Returns:** <code>Promise&lt;<a href="#islockedresult">IsLockedResult</a>&gt;</code>

**Since:** 0.1.0

--------------------


### lock(...)

```typescript
lock(options?: LockOptions | undefined) => Promise<void>
```

Lock the vault.

Clears the in-memory encryption key. Stored values remain encrypted
on disk and are recoverable via `unlock()`.

| Param         | Type                                                |
| ------------- | --------------------------------------------------- |
| **`options`** | <code><a href="#lockoptions">LockOptions</a></code> |

**Since:** 0.1.0

--------------------


### removeValue(...)

```typescript
removeValue(options: RemoveValueOptions) => Promise<void>
```

Remove the value associated with a key.

The vault must be unlocked before calling this method.

| Param         | Type                                                              |
| ------------- | ----------------------------------------------------------------- |
| **`options`** | <code><a href="#removevalueoptions">RemoveValueOptions</a></code> |

**Since:** 0.1.0

--------------------


### setPasscode(...)

```typescript
setPasscode(options: SetPasscodeOptions) => Promise<void>
```

Set the passcode of a `CUSTOM_PASSCODE` vault.

On a vault without a passcode, this creates the encryption key and
leaves the vault unlocked. On an existing vault, the vault must be
unlocked; the stored values are kept and only the key protection is
replaced, so changing the passcode does not re-encrypt the values.
To require the old passcode first, call `unlock()` with it before.

The passcode and `failedUnlockCountLimit` are persisted until the vault
is destroyed. The plugin enforces no passcode policy; the app decides
length and format.

Rejects for vaults of any other `type`.

Rejects with `UNAVAILABLE` if the vault was initialized with
`androidUseStrongBox` and StrongBox cannot create the encryption key.

| Param         | Type                                                              |
| ------------- | ----------------------------------------------------------------- |
| **`options`** | <code><a href="#setpasscodeoptions">SetPasscodeOptions</a></code> |

**Since:** 0.2.2

--------------------


### setValue(...)

```typescript
setValue(options: SetValueOptions) => Promise<void>
```

Set the value associated with a key.

The vault must be unlocked before calling this method.

On **Web**, the value is stored unencrypted in `localStorage`.
This is for development purposes only and should NOT be used in production.

| Param         | Type                                                        |
| ------------- | ----------------------------------------------------------- |
| **`options`** | <code><a href="#setvalueoptions">SetValueOptions</a></code> |

**Since:** 0.1.0

--------------------


### unlock(...)

```typescript
unlock(options?: UnlockOptions | undefined) => Promise<void>
```

Unlock the vault.

Prompts the user for biometric authentication or device credential,
depending on the vault's `type`. For `CUSTOM_PASSCODE` vaults no prompt
is shown and the `passcode` option is verified instead; the prompt
options of `initialize()` are ignored. A passcode passed to an already
unlocked vault is verified as well: a wrong passcode counts toward the
limit, and the vault stays unlocked unless the limit is reached.

Rejects with `PASSCODE_INVALID` if the passcode is wrong, and with
`PASSCODE_LIMIT_REACHED` once `failedUnlockCountLimit` is reached; the
vault's key and values are deleted in that case.

Rejects with `KEY_INVALIDATED` if the encryption key can no longer be
used, for example because the device's biometric set changed or the key
was lost while encrypted values are still stored.

| Param         | Type                                                    |
| ------------- | ------------------------------------------------------- |
| **`options`** | <code><a href="#unlockoptions">UnlockOptions</a></code> |

**Since:** 0.1.0

--------------------


### addListener('lock', ...)

```typescript
addListener(eventName: 'lock', listenerFunc: (event: LockEvent) => void) => Promise<PluginListenerHandle>
```

Add a listener for vault events.

| Param              | Type                                                                |
| ------------------ | ------------------------------------------------------------------- |
| **`eventName`**    | <code>'lock'</code>                                                 |
| **`listenerFunc`** | <code>(event: <a href="#lockevent">LockEvent</a>) =&gt; void</code> |

**Returns:** <code>Promise&lt;<a href="#pluginlistenerhandle">PluginListenerHandle</a>&gt;</code>

**Since:** 0.1.0

--------------------


### addListener('unlock', ...)

```typescript
addListener(eventName: 'unlock', listenerFunc: (event: UnlockEvent) => void) => Promise<PluginListenerHandle>
```

Add a listener for vault events.

| Param              | Type                                                                    |
| ------------------ | ----------------------------------------------------------------------- |
| **`eventName`**    | <code>'unlock'</code>                                                   |
| **`listenerFunc`** | <code>(event: <a href="#unlockevent">UnlockEvent</a>) =&gt; void</code> |

**Returns:** <code>Promise&lt;<a href="#pluginlistenerhandle">PluginListenerHandle</a>&gt;</code>

**Since:** 0.1.0

--------------------


### removeAllListeners()

```typescript
removeAllListeners() => Promise<void>
```

Remove all listeners registered for this plugin.

**Since:** 0.1.0

--------------------


### Interfaces


#### ClearOptions

| Prop          | Type                | Description                  | Default                | Since |
| ------------- | ------------------- | ---------------------------- | ---------------------- | ----- |
| **`vaultId`** | <code>string</code> | The identifier of the vault. | <code>'default'</code> | 0.1.0 |


#### DestroyOptions

| Prop          | Type                | Description                  | Default                | Since |
| ------------- | ------------------- | ---------------------------- | ---------------------- | ----- |
| **`vaultId`** | <code>string</code> | The identifier of the vault. | <code>'default'</code> | 0.1.0 |


#### ExistsResult

| Prop         | Type                 | Description                                                                                                                      | Since |
| ------------ | -------------------- | -------------------------------------------------------------------------------------------------------------------------------- | ----- |
| **`exists`** | <code>boolean</code> | Whether or not the vault has been initialized. For `CUSTOM_PASSCODE` vaults this is `true` once `setPasscode()` has been called. | 0.1.0 |


#### ExistsOptions

| Prop          | Type                | Description                  | Default                | Since |
| ------------- | ------------------- | ---------------------------- | ---------------------- | ----- |
| **`vaultId`** | <code>string</code> | The identifier of the vault. | <code>'default'</code> | 0.1.0 |


#### ExportDataResult

| Prop               | Type                                    | Description                                                                          | Since |
| ------------------ | --------------------------------------- | ------------------------------------------------------------------------------------ | ----- |
| **`data`**         | <code>{ [key: string]: string; }</code> | The exported key/value map.                                                          | 0.1.0 |
| **`skippedCount`** | <code>number</code>                     | The number of stored values that could not be decrypted and were therefore left out. | 0.2.0 |


#### ExportDataOptions

| Prop          | Type                | Description                  | Default                | Since |
| ------------- | ------------------- | ---------------------------- | ---------------------- | ----- |
| **`vaultId`** | <code>string</code> | The identifier of the vault. | <code>'default'</code> | 0.1.0 |


#### GetKeysResult

| Prop       | Type                  | Description                             | Since |
| ---------- | --------------------- | --------------------------------------- | ----- |
| **`keys`** | <code>string[]</code> | The keys currently stored in the vault. | 0.1.0 |


#### GetKeysOptions

| Prop          | Type                | Description                  | Default                | Since |
| ------------- | ------------------- | ---------------------------- | ---------------------- | ----- |
| **`vaultId`** | <code>string</code> | The identifier of the vault. | <code>'default'</code> | 0.1.0 |


#### GetValueResult

| Prop        | Type                        | Description                                                            | Since |
| ----------- | --------------------------- | ---------------------------------------------------------------------- | ----- |
| **`value`** | <code>string \| null</code> | The retrieved value, or `null` if no value is associated with the key. | 0.1.0 |


#### GetValueOptions

| Prop          | Type                | Description                               | Default                | Since |
| ------------- | ------------------- | ----------------------------------------- | ---------------------- | ----- |
| **`key`**     | <code>string</code> | The key associated with the stored value. |                        | 0.1.0 |
| **`vaultId`** | <code>string</code> | The identifier of the vault.              | <code>'default'</code> | 0.1.0 |


#### ImportDataOptions

| Prop          | Type                                    | Description                                                                            | Default                | Since |
| ------------- | --------------------------------------- | -------------------------------------------------------------------------------------- | ---------------------- | ----- |
| **`data`**    | <code>{ [key: string]: string; }</code> | The key/value map to import into the vault. Replaces all existing values in the vault. |                        | 0.1.0 |
| **`vaultId`** | <code>string</code>                     | The identifier of the vault.                                                           | <code>'default'</code> | 0.1.0 |


#### InitializeOptions

| Prop                                  | Type                                            | Description                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     | Default                | Since |
| ------------------------------------- | ----------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------- | ----- |
| **`androidUseStrongBox`**             | <code>boolean</code>                            | Whether to request that the Android Keystore creates the encryption key in StrongBox, a hardware security module that some devices have. By default, the Android Keystore decides where the key is created. If the device has no StrongBox, `initialize(...)` rejects with the `UNAVAILABLE` error code. The plugin does not fall back to another key storage. To do so, call `initialize(...)` again without this option. **Note**: This option is applied when the encryption key is created. An existing vault keeps its key, also when this option is set later. To apply the option, call `destroy()` and initialize the vault again. Only available on Android.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           | <code>false</code>     | 0.3.0 |
| **`cancelButtonText`**                | <code>string</code>                             | The text displayed on the cancel button of the authentication prompt. Only available on Android and iOS.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |                        | 0.1.0 |
| **`invalidateOnBiometricEnrollment`** | <code>boolean</code>                            | Whether `unlock()` should reject after the device's biometric set has changed (e.g., a new fingerprint or face is enrolled). If `true` and a change is detected, `unlock()` rejects with `KEY_INVALIDATED`. The app must then call `destroy()` and reinitialize. Only applies to these vault types: - `BIOMETRIC`: the operating system invalidates the encryption key. - `BIOMETRIC_OR_DEVICE_PASSCODE`: the plugin asks the operating system before every `unlock()` whether the biometric set has changed. It applies to vaults created with version 0.3.0 or later. Such a vault can only be created while a biometric is enrolled, which must be a Strong biometric on Android. Otherwise, `initialize(...)` rejects with `AUTHENTICATOR_UNAVAILABLE`. Use the `BIOMETRIC` type if the operating system itself must invalidate the key. When a change is reported depends on the operating system and its version. Typically, this happens on Android when a biometric is enrolled or all biometrics are removed, and on iOS when a biometric is added or removed. **Note**: This option is applied when the vault is created. The value passed when reinitializing an existing vault is silently ignored. | <code>false</code>     | 0.1.0 |
| **`iosFallbackButtonText`**           | <code>string</code>                             | The text displayed on the fallback button of the authentication prompt. `BIOMETRIC` vaults show no fallback button, so the text is ignored there. Only available on iOS.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |                        | 0.1.0 |
| **`lockAfterBackgrounded`**           | <code>number</code>                             | The duration in milliseconds the app must be backgrounded before the vault is automatically locked. If omitted, the vault is never automatically locked. The duration is measured with a monotonic clock, so changing the device time does not affect it. It is evaluated when the app returns to the foreground.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |                        | 0.1.0 |
| **`subtitle`**                        | <code>string</code>                             | The subtitle of the authentication prompt.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |                        | 0.1.0 |
| **`title`**                           | <code>string</code>                             | The title of the authentication prompt.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |                        | 0.1.0 |
| **`type`**                            | <code><a href="#vaulttype">VaultType</a></code> | The type of the vault.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |                        | 0.1.0 |
| **`vaultId`**                         | <code>string</code>                             | The identifier of the vault.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    | <code>'default'</code> | 0.1.0 |


#### IsEmptyResult

| Prop          | Type                 | Description                           | Since |
| ------------- | -------------------- | ------------------------------------- | ----- |
| **`isEmpty`** | <code>boolean</code> | Whether the vault contains no values. | 0.1.0 |


#### IsEmptyOptions

| Prop          | Type                | Description                  | Default                | Since |
| ------------- | ------------------- | ---------------------------- | ---------------------- | ----- |
| **`vaultId`** | <code>string</code> | The identifier of the vault. | <code>'default'</code> | 0.1.0 |


#### IsLockedResult

| Prop           | Type                 | Description                            | Since |
| -------------- | -------------------- | -------------------------------------- | ----- |
| **`isLocked`** | <code>boolean</code> | Whether the vault is currently locked. | 0.1.0 |


#### IsLockedOptions

| Prop          | Type                | Description                  | Default                | Since |
| ------------- | ------------------- | ---------------------------- | ---------------------- | ----- |
| **`vaultId`** | <code>string</code> | The identifier of the vault. | <code>'default'</code> | 0.1.0 |


#### LockOptions

| Prop          | Type                | Description                  | Default                | Since |
| ------------- | ------------------- | ---------------------------- | ---------------------- | ----- |
| **`vaultId`** | <code>string</code> | The identifier of the vault. | <code>'default'</code> | 0.1.0 |


#### RemoveValueOptions

| Prop          | Type                | Description                               | Default                | Since |
| ------------- | ------------------- | ----------------------------------------- | ---------------------- | ----- |
| **`key`**     | <code>string</code> | The key associated with the stored value. |                        | 0.1.0 |
| **`vaultId`** | <code>string</code> | The identifier of the vault.              | <code>'default'</code> | 0.1.0 |


#### SetPasscodeOptions

| Prop                         | Type                | Description                                                                                                                                                                                                                                                                                                                                                                                         | Default                | Since |
| ---------------------------- | ------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------- | ----- |
| **`failedUnlockCountLimit`** | <code>number</code> | The number of consecutive failed `unlock()` calls after which the vault's key and values are deleted. Must be at least `1`. If omitted, failed attempts are counted but the vault is never deleted. The counter is reset by a successful unlock or by this method. Changing the limit needs an unlocked vault and another `setPasscode()` call; omitting it on that call removes an existing limit. |                        | 0.2.2 |
| **`passcode`**               | <code>string</code> | The passcode that unlocks the vault. Must not be empty.                                                                                                                                                                                                                                                                                                                                             |                        | 0.2.2 |
| **`vaultId`**                | <code>string</code> | The identifier of the vault.                                                                                                                                                                                                                                                                                                                                                                        | <code>'default'</code> | 0.2.2 |


#### SetValueOptions

| Prop          | Type                | Description                               | Default                | Since |
| ------------- | ------------------- | ----------------------------------------- | ---------------------- | ----- |
| **`key`**     | <code>string</code> | The key associated with the stored value. |                        | 0.1.0 |
| **`value`**   | <code>string</code> | The value to store.                       |                        | 0.1.0 |
| **`vaultId`** | <code>string</code> | The identifier of the vault.              | <code>'default'</code> | 0.1.0 |


#### UnlockOptions

| Prop           | Type                | Description                                                                                                                  | Default                | Since |
| -------------- | ------------------- | ---------------------------------------------------------------------------------------------------------------------------- | ---------------------- | ----- |
| **`passcode`** | <code>string</code> | The passcode of a `CUSTOM_PASSCODE` vault. Required to unlock a locked `CUSTOM_PASSCODE` vault, ignored for all other types. |                        | 0.2.2 |
| **`vaultId`**  | <code>string</code> | The identifier of the vault.                                                                                                 | <code>'default'</code> | 0.1.0 |


#### PluginListenerHandle

| Prop         | Type                                      |
| ------------ | ----------------------------------------- |
| **`remove`** | <code>() =&gt; Promise&lt;void&gt;</code> |


#### LockEvent

| Prop          | Type                                                | Description                              | Since |
| ------------- | --------------------------------------------------- | ---------------------------------------- | ----- |
| **`trigger`** | <code><a href="#locktrigger">LockTrigger</a></code> | What caused the vault to lock.           | 0.1.0 |
| **`vaultId`** | <code>string</code>                                 | The identifier of the vault that locked. | 0.1.0 |


#### UnlockEvent

| Prop          | Type                | Description                                | Since |
| ------------- | ------------------- | ------------------------------------------ | ----- |
| **`vaultId`** | <code>string</code> | The identifier of the vault that unlocked. | 0.1.0 |


### Enums


#### VaultType

| Members                         | Value                                       | Description                                                                                                                                                                                                                                                                            | Since |
| ------------------------------- | ------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ----- |
| **`Biometric`**                 | <code>'BIOMETRIC'</code>                    | The vault is unlocked with the device's biometric authentication. Requires a Class 3 (Strong) biometric sensor on Android. Initialization rejects with `AUTHENTICATOR_UNAVAILABLE` if no Strong biometric is available. On iOS, the authentication prompt offers no passcode fallback. | 0.1.0 |
| **`BiometricOrDevicePasscode`** | <code>'BIOMETRIC_OR_DEVICE_PASSCODE'</code> | The vault is unlocked with either the device's biometric authentication or the device's credential (PIN, pattern, or password).                                                                                                                                                        | 0.1.0 |
| **`CustomPasscode`**            | <code>'CUSTOM_PASSCODE'</code>              | The vault is unlocked with a passcode the app sets via `setPasscode()`. Works without a device passcode or biometrics and on every supported Android version. The app owns the passcode screen; the plugin only verifies the passcode and never shows a prompt.                        | 0.2.2 |
| **`DevicePasscode`**            | <code>'DEVICE_PASSCODE'</code>              | The vault is unlocked with the device's credential (PIN, pattern, or password).                                                                                                                                                                                                        | 0.1.0 |


#### LockTrigger

| Members       | Value                  | Description                                                                                | Since |
| ------------- | ---------------------- | ------------------------------------------------------------------------------------------ | ----- |
| **`Manual`**  | <code>'MANUAL'</code>  | The vault was locked by an explicit call to `lock()`.                                      | 0.1.0 |
| **`Timeout`** | <code>'TIMEOUT'</code> | The vault was locked because the app was backgrounded longer than `lockAfterBackgrounded`. | 0.1.0 |

</docgen-api>

## FAQ

### Where is the data stored?

On Android, the encryption key is stored in the [Android Keystore](https://developer.android.com/privacy-and-security/keystore) and the encrypted values are stored in two `SharedPreferences` files per vault. On iOS, both the encryption key and the encrypted values are stored as separate [Keychain](https://developer.apple.com/documentation/security/keychain-services) items.

By default, the Android Keystore decides where the key is created. With the `androidUseStrongBox` option of `initialize(...)`, the plugin requests a key in StrongBox, a hardware security module that some devices have.

For `CUSTOM_PASSCODE` vaults, the passcode itself is never stored. On Android, a key in the Android Keystore derives a wrapping key from the passcode and a random salt (HMAC-SHA256), and that wrapping key encrypts the vault's encryption key (AES-GCM). The salt, the wrapped encryption key, the failed-attempt counter and the limit are stored in the key `SharedPreferences` file. On iOS, the key item is protected by the passcode through the Keychain's application password access control, and a second Keychain item holds the failed-attempt counter and the limit.

The encryption key is never included in cloud backups on either platform. On Android, the encrypted values in `SharedPreferences` are part of [Android Auto Backup](https://developer.android.com/identity/data/autobackup) by default, but the backed-up ciphertext is unusable on another device without the Keystore key; to exclude the preference files (`capawesome_capacitor_vault_key_<vaultId>.xml` and `capawesome_capacitor_vault_data_<vaultId>.xml`) from backup, see the [Android documentation](https://developer.android.com/identity/data/autobackup#IncludingFiles). On iOS, the Keychain items use the `*ThisDeviceOnly` accessibility classes, so they are never synced to iCloud Keychain and can never be restored to another device. The key items of the `BIOMETRIC`, `BIOMETRIC_OR_DEVICE_PASSCODE` and `DEVICE_PASSCODE` vault types are never backed up at all. All other items, including every item of a `CUSTOM_PASSCODE` vault, can be part of an encrypted device backup that is restored to the same device.

### What does the plugin protect against?

The plugin protects stored values against other apps on the same device and against anyone who holds the device while it is locked, lost or stolen. It relies on the security of the operating system. On a device that is rooted, jailbroken or otherwise compromised, or that an attacker uses while it is unlocked, this protection does not hold. A custom passcode is only as strong as its failed-attempt limit, and a compromised device can reset that limit.

The plugin returns the stored values to the JavaScript code of your app. As with every Capacitor plugin, all code that runs in the WebView can call the plugin, so it can read the values of an unlocked vault. Only load code that you trust, and call `lock()` when the vault is no longer needed.

For a `BIOMETRIC` vault, we recommend setting the `invalidateOnBiometricEnrollment` option to `true`. A fingerprint or face that is enrolled later then cannot unlock the vault. `unlock()` rejects with the `KEY_INVALIDATED` error code instead.

### Is the data removed when the app is uninstalled?

On Android, yes: both `SharedPreferences` files and the Keystore key of every vault are deleted. On iOS, no: Keychain items survive an uninstall and are available again after a reinstall with the same bundle identifier, including the passcode and the failed-attempt counter of `CUSTOM_PASSCODE` vaults. Apple does not document or guarantee this behavior.

To start with empty vaults after a reinstall, keep a marker in `UserDefaults`, which is removed with the app, and call `destroy()` for every vault your app uses on the first launch when it is missing:

```typescript
import { Preferences } from '@capacitor/preferences';
import { Vault } from '@capawesome-team/capacitor-vault';

const destroyAfterReinstall = async () => {
  const { value } = await Preferences.get({ key: 'installed' });
  if (value === null) {
    for (const vaultId of ['default', 'settings']) {
      await Vault.destroy({ vaultId });
    }
    await Preferences.set({ key: 'installed', value: 'true' });
  }
};
```

### When should I use Vault instead of Secure Preferences or SQLite?

All three plugins protect data on the device, but they target different problems:

- **[Secure Preferences](https://capawesome.io/docs/sdks/capacitor/secure-preferences/)** is a transparent key/value store. Values are encrypted at rest using the Android Keystore and iOS Keychain, but the app can read them without prompting the user. Reach for it when you need to keep small bits of sensitive data around that the app itself reads. Typical examples are OAuth refresh tokens, server-issued API keys, or preference flags that contain personal information.

- **[SQLite](https://capawesome.io/docs/sdks/capacitor/sqlite/)** is a full relational database with optional SQLCipher encryption. Use it when the shape of your data calls for queries, joins, indexes, or large record sets — for example, an offline-first app that syncs structured records, or anything you would otherwise model with a server-side database.

- **Vault** (this plugin) is a key/value store with an active lock state and biometric or device-passcode gating. The user has to unlock it before any read or write, and it locks again on demand or after a configurable background timeout. Reach for it when access to the data should require an explicit user action — a password manager's entries, an authenticator app's TOTP secrets, or the credentials sitting behind an "app lock" screen.

A quick decision tree:

- Need queries, relations, or large datasets? → **SQLite**.
- Need encrypted key/value storage the app can read without asking the user? → **Secure Preferences**.
- Need encrypted key/value storage the user must actively unlock with biometrics or a passcode? → **Vault**.

The three plugins are designed to coexist. A real-world app might use Secure Preferences for app-managed tokens, SQLite for synced records, and Vault for the master password that protects everything else.

### Is this plugin an alternative to Ionic Identity Vault?

Yes. This plugin was built as an alternative to [Ionic Identity Vault](https://ionic.io/products/identity-vault) and offers a similar feature set:

- Hardware-backed encryption using the Android Keystore and iOS Keychain
- Biometric, device passcode, or combined authentication
- Custom app passcode with a configurable failed-attempt limit
- Lockable session model with manual lock and auto-lock on background
- Multiple independent vaults per device
- Key invalidation when the device's biometric set changes

### How do I migrate from Ionic Identity Vault?

For an AI-assisted migration of your code, add the [Capawesome Skills](https://github.com/capawesome-team/skills) to your AI tool and use the `ionic-enterprise-sdk-migration` skill to migrate your project to `@capawesome-team/capacitor-vault`. Alternatively, you can follow the manual instructions and the complete runtime migration example in the blog post [Alternative to the Ionic Identity Vault plugin](https://capawesome.io/blog/alternative-to-ionic-identity-vault-plugin/).

The stored data needs to be migrated at runtime while **both** plugins are still installed: Identity Vault exposes `exportVault()`, which returns a plain key/value map after the user unlocks the vault, and that map has the exact shape expected by this plugin's [`importData(...)`](#importdata) method, so the two can be bridged directly. Note that the user has to authenticate once during the migration to unlock the old vault — this is unavoidable, since the data is protected by the device's biometric or passcode authentication by design. Once all users have migrated (for example, after a release cycle in which everyone has opened the app at least once), you can remove the Identity Vault dependency in a follow-up release.

### Can this plugin and Ionic Identity Vault be installed at the same time?

Yes, the runtime migration depends on it. On iOS, the plugin registers its class as `CapawesomeVaultPlugin`, so it does not clash with the `VaultPlugin` class of Identity Vault. Run `npx cap sync` after installing or updating either plugin so that the generated plugin list is current.

### What happens when the user enrolls a new fingerprint or face?

If the vault was created with the `invalidateOnBiometricEnrollment` option set to `true` and a change of the device's biometric set is detected, `unlock()` rejects with the `KEY_INVALIDATED` error code. The app must then call `destroy()` and reinitialize the vault. The option is applied when the vault is created and cannot be changed afterwards.

For a `BIOMETRIC` vault, the operating system invalidates the encryption key. For a `BIOMETRIC_OR_DEVICE_PASSCODE` vault, the plugin asks the operating system before every `unlock()` whether the biometric set has changed. It applies to vaults created with version 0.3.0 or later. Such a vault can only be created while a biometric is enrolled, which must be a Strong biometric on Android. Otherwise, `initialize()` rejects with the `AUTHENTICATOR_UNAVAILABLE` error code. Use the `BIOMETRIC` type if the operating system itself must invalidate the key.

When a change is reported depends on the operating system and its version. Typically, this happens on Android when a biometric is enrolled or all biometrics are removed, and on iOS when a biometric is added or removed.

Without the option, removing all biometrics still affects a `BIOMETRIC` vault. On iOS, `unlock()` and `initialize()` then reject with the `KEY_INVALIDATED` error code, also after a new enrollment. On Android, `unlock()` rejects with `AUTHENTICATOR_UNAVAILABLE` until a biometric is enrolled again.

The same error code is reported whenever the encryption key is gone while encrypted values are still stored, for example after the device passcode was removed on iOS. `initialize()` and `unlock()` reject in that case instead of creating a new key, because a new key could not decrypt the existing values. The recovery is always the same: call `destroy()` and initialize the vault again.

On iOS, each vault consists of two kinds of Keychain items: the key item holding the encryption key and one data item per stored value.

### Can I use the vault without a device passcode?

Yes, with the `CUSTOM_PASSCODE` vault type. The other vault types need a device passcode, and `BIOMETRIC` needs an enrolled biometric, otherwise `initialize()` rejects with the `AUTHENTICATOR_UNAVAILABLE` error code. A `CUSTOM_PASSCODE` vault is protected by the passcode your app sets, so it works on devices without a screen lock. See [Use a custom passcode](#use-a-custom-passcode).

### How do I find out which vault types the device supports?

Call `initialize()` with the type you prefer. If it rejects with `AUTHENTICATOR_UNAVAILABLE` or `VAULT_TYPE_MISMATCH`, nothing was changed and you can initialize the same vault with another type, for example `CUSTOM_PASSCODE`:

```typescript
import { ErrorCode, Vault, VaultType } from '@capawesome-team/capacitor-vault';

// Returns the type the vault was initialized with, so the app knows which unlock screen to show.
const initialize = async (): Promise<VaultType> => {
  try {
    await Vault.initialize({ type: VaultType.Biometric });
    return VaultType.Biometric;
  } catch (error) {
    if (
      error.code === ErrorCode.AuthenticatorUnavailable ||
      error.code === ErrorCode.VaultTypeMismatch
    ) {
      await Vault.initialize({ type: VaultType.CustomPasscode });
      return VaultType.CustomPasscode;
    }
    throw error;
  }
};
```

The result can change when the user adds or removes the device passcode or a biometric, so repeat this on every app start instead of storing it. A `CUSTOM_PASSCODE` vault rejects every other type with `VAULT_TYPE_MISMATCH` once its passcode is set, and a vault of another type rejects `CUSTOM_PASSCODE` with the same code once it holds values. Between `BIOMETRIC`, `BIOMETRIC_OR_DEVICE_PASSCODE` and `DEVICE_PASSCODE` the key keeps the protection it was created with. A different `type` then changes only the unlock prompt on Android and has no effect on iOS.

### What happens after too many wrong passcodes?

Once `failedUnlockCountLimit` wrong passcodes in a row were passed to `unlock()`, the vault's encryption key and all values are deleted and the call rejects with the `PASSCODE_LIMIT_REACHED` error code. The counter is persisted, so restarting the app does not reset it. A correct passcode resets it to zero. Afterwards `exists()` returns `false` and `setPasscode()` starts over with a fresh vault. Without a limit, the number of attempts is not restricted.

### Can I use this plugin on the Web?

The web implementation stores values unencrypted in `localStorage` to make cross-platform development easier. The same applies to the passcode of a `CUSTOM_PASSCODE` vault, which is stored as plain text and only compared. It is intended for development and testing purposes only and should NOT be used in production. The secure, hardware-backed vault is only available on Android and iOS.

### Can I use this plugin with Ionic, React, Vue or Angular?

Yes, the plugin is framework-agnostic. It works in any Capacitor app regardless of the web framework, including Ionic with Angular, React, or Vue, as well as plain JavaScript projects.

## Related Plugins

- [Biometrics](https://capawesome.io/docs/sdks/capacitor/biometrics/): Request biometric authentication, such as face recognition or fingerprint recognition.
- [Secure Preferences](https://capawesome.io/docs/sdks/capacitor/secure-preferences/): Securely store key/value pairs such as passwords, tokens or other sensitive information.
- [SQLite](https://capawesome.io/docs/sdks/capacitor/sqlite/): Access SQLite databases with support for encryption, transactions, and schema migrations.

## Next steps

Here are a few resources to help you continue:

- Read [Alternative to the Ionic Identity Vault plugin](https://capawesome.io/blog/alternative-to-ionic-identity-vault-plugin/) if you are migrating from Ionic Identity Vault.
- Need simple secure key/value storage without vault locking? Check out the [Capacitor Secure Preferences plugin](https://capawesome.io/docs/sdks/capacitor/secure-preferences/).
- Check out [License Keys](https://capawesome.io/docs/cloud/license-keys/) to learn how to install the plugin.

## Newsletter

Stay up to date with the latest news and updates about the Capawesome, Capacitor, and Ionic ecosystem by subscribing to our [Capawesome Newsletter](https://capawesome.io/newsletter/).

## Changelog

See [CHANGELOG.md](https://github.com/capawesome-team/capacitor-plugins/blob/main/packages/vault/CHANGELOG.md).

## Breaking Changes

See [BREAKING.md](https://github.com/capawesome-team/capacitor-plugins/blob/main/packages/vault/BREAKING.md).

## License

See [LICENSE](https://github.com/capawesome-team/capacitor-plugins/blob/main/packages/vault/LICENSE).
