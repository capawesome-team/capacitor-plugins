# Capacitor NFC Plugin

Capacitor plugin for NFC tag reading, writing, and emulation. Supports Android, iOS, and Web with advanced features like HCE and raw command handling.

<div class="capawesome-z29o10a">
  <a href="https://capawesome.io/" target="_blank">
    <img alt="Ship a fix in one command with Capawesome Cloud Live Updates, no store review" src="https://capawesome.io/assets/banners/cloud-ship-a-fix-in-one-command.png" />
  </a>
</div>

## Features

The Capacitor NFC plugin is one of the most complete NFC solutions for Capacitor apps. Here are some of the key features:

- 🖥️ **Cross-platform**: Supports Android, iOS and Web.
- 🔄 **NDEF**: Read and write NFC Data Exchange Format (NDEF) messages.
- 📳 **HCE**: Emulate an NFC card on Android and iOS that other devices can interact with.
- ⌘ **Raw Commands**: Send raw commands to an NFC tag and receive the response.
- 🛠️ **Utils**: Utility functions to make your life easier.
- ⚔️ **Battle-Tested**: Used in more than 500 projects.
- 📚 **Documentation**: Comprehensive documentation to help you get started.
- 🤝 **Compatibility**: Works alongside the [Bluetooth Low Energy](https://capawesome.io/docs/sdks/capacitor/bluetooth-low-energy/), [ML Kit Barcode Scanning](https://capawesome.io/docs/sdks/capacitor/mlkit/barcode-scanning/) and [Wifi](https://capawesome.io/docs/sdks/capacitor/wifi/) plugins.
- 📦 **CocoaPods & SPM**: Supports CocoaPods and Swift Package Manager for iOS.
- 🔁 **Up-to-date**: Always supports the latest Capacitor version.
- ⭐️ **Support**: Priority support from the Capawesome Team.
- ✨ **Handcrafted**: Built from the ground up with care and expertise, not forked or AI-generated.

Missing a feature? Just [open an issue](https://github.com/capawesome-team/capacitor-plugins/issues) and we'll take a look!

## Use Cases

The NFC plugin is typically used whenever an app needs to interact with NFC tags or readers, for example:

- **Inventory and asset tracking**: Scan NFC tags to read their identifiers and NDEF messages, for example to identify equipment or products.
- **Tag provisioning**: Write NDEF messages such as text or URI records to tags and optionally make them permanently read-only.
- **App launching**: Launch your app by scanning a tag containing a URI record, using an intent filter on Android or universal links on iOS.
- **Smartcard communication**: Exchange raw commands such as APDUs with tags and smartcards using the `transceive(...)` method.
- **Card emulation**: Emulate an NFC card on Android and iOS using Host Card Emulation (HCE) so that other devices can interact with it.
- **Tap-to-pair onboarding**: Read a nearby device's identifier from an NFC tag, then connect to it over [Bluetooth Low Energy](https://capawesome.io/docs/sdks/capacitor/bluetooth-low-energy/) — no manual scanning or pairing UI needed.

## Compatibility

| Plugin Version | Capacitor Version | Status         |
| -------------- | ----------------- | -------------- |
| 9.x.x          | >=9.x.x           | Active support |
| 8.x.x          | 8.x.x             | Deprecated     |
| 7.x.x          | 7.x.x             | Deprecated     |
| 6.x.x          | 6.x.x             | Deprecated     |

## Demo

A working example can be found [here](https://github.com/capawesome-team/capacitor-nfc-demo).

| Android                                                                                                                                            | iOS                                                                                                                                            |
| -------------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------- |
| <img src="https://user-images.githubusercontent.com/13857929/184409092-7fdc3a77-67b1-4155-b1b1-0fd34a92a77b.gif" width="324" alt="Android Demo" /> | <img src="https://user-images.githubusercontent.com/13857929/184409000-a81243a3-93e5-4d51-817a-e006c0a385cf.gif" width="266" alt="iOS Demo" /> |

## Guides

- [Announcing the Capacitor NFC Plugin](https://capawesome.io/blog/announcing-the-capacitor-nfc-plugin/)
- [Exploring the Capacitor NFC API](https://capawesome.io/blog/exploring-the-capacitor-nfc-api/)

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
Install the `@capawesome-team/capacitor-nfc` plugin in this project, following https://capawesome.io/docs/sdks/capacitor/nfc.md. The Capawesome npm registry is already set up. Use the plugin version that fits my Capacitor version. If you cannot run commands, read that page and give me the steps to do it myself.
```

If you prefer **Manual Setup**, install the plugin by running the following commands and follow the platform-specific instructions below:

```bash
npm install @capawesome-team/capacitor-nfc
npx cap sync
```

### Android

#### Features

Add the following element to your `AndroidManifest.xml` before or after the `application` tag:

```xml
<uses-feature android:name="android.hardware.nfc" android:required="true" />
```

Set the `android:required` attribute to `true` if your app can't function, or isn't designed to function, when NFC is not available on the device. If your app can function without NFC, set the `android:required` attribute to `false`. This will allow your app to be installed on devices that do not support NFC.

#### Intent Filter

If you want to launch your app through an NFC tag, please take a look at the [Android documentation](https://developer.android.com/guide/topics/connectivity/nfc/nfc#dispatching).
There you will find which changes you have to apply to your `AndroidManifest.xml` ([example](https://developer.android.com/guide/topics/connectivity/nfc/nfc#ndef-disc)).

#### Services

To be able to use Host Card Emulation (HCE), you also need to add the following service **inside** the `application` tag in your `AndroidManifest.xml` (usually `android/app/src/main/AndroidManifest.xml`):

```xml
<service android:name="io.capawesome.capacitorjs.plugins.nfc.NfcHostApduService" android:exported="true"
         android:permission="android.permission.BIND_NFC_SERVICE">
    <intent-filter>
        <action android:name="android.nfc.cardemulation.action.HOST_APDU_SERVICE"/>
    </intent-filter>
    <meta-data android:name="android.nfc.cardemulation.host_apdu_service"
               android:resource="@xml/apduservice"/>
</service>
```

This meta-data tag points to an `apduservice.xml` file. Create this file in the `android/app/src/main/res/xml` folder. The following is an example of such a file with a single AID group declaration containing two proprietary AIDs:

```xml
<host-apdu-service xmlns:android="http://schemas.android.com/apk/res/android"
           android:description="@string/servicedesc"
           android:requireDeviceUnlock="false">
    <aid-group android:description="@string/aiddescription"
               android:category="other">
        <aid-filter android:name="F0010203040506"/>
        <aid-filter android:name="F0394148148100"/>
    </aid-group>
</host-apdu-service>
```

The file refers to the string resources `servicedesc` and `aiddescription`. Add both to your `android/app/src/main/res/values/strings.xml` file.

You can find more information about this in the [Android documentation](https://developer.android.com/develop/connectivity/nfc/hce#manifest-declaration).

### iOS

#### Entitlements

Ensure `Near Field Communication Tag Reading` and `NFC Scan` capabilities have been enabled in your application in Xcode.
See [Add a capability to a target](https://help.apple.com/xcode/mac/current/#/dev88ff319e7) for more information.

This will also create or update the `ios/App/App/App.entitlements` file. Make sure it contains the following key to allow reading NFC tags:

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE plist PUBLIC "-//Apple//DTD PLIST 1.0//EN" "http://www.apple.com/DTDs/PropertyList-1.0.dtd">
<plist version="1.0">
<dict>
	<key>com.apple.developer.nfc.readersession.formats</key>
	<array>
		<string>NDEF</string>
		<string>TAG</string>
	</array>
</dict>
</plist>
```

#### Privacy Descriptions

Add the `NFCReaderUsageDescription` key to the `ios/App/App/Info.plist` file, which tells the user why the app needs to use NFC:

```xml
<key>NFCReaderUsageDescription</key>
<string>The app enables the reading and writing of various NFC tags.</string>
```

#### Universal Links

If you want to launch your app through an NFC tag, please take a look at the [Core NFC documentation](https://developer.apple.com/documentation/corenfc/adding_support_for_background_tag_reading#3032598).
The NFC tag requires a [URI record](https://w3c.github.io/web-nfc/#uri-record) (see [`createNdefUriRecord(...)`](https://github.com/capawesome-team/capacitor-plugins/tree/main/packages/nfc/docs/utils#createndefurirecord)) that must contain either a universal link (see [Deep Linking with Universal and App Links](https://capacitorjs.com/docs/guides/deep-links)) or a [supported URL scheme](https://developer.apple.com/documentation/corenfc/adding_support_for_background_tag_reading#3032600).

#### Host Card Emulation (HCE)

⚠️ **Experimental:** Host Card Emulation on iOS can change in a minor release.

Host Card Emulation (HCE) on iOS uses the [`CardSession`](https://developer.apple.com/documentation/corenfc/cardsession) API and is available on iOS 17.4+ (iPhone XS or later). It requires a dedicated entitlement that must be requested from and approved by Apple. The use of this entitlement is currently limited to organizations established in the European Economic Area (EEA) and to users based in the EEA.

To request the entitlement, the Account Holder of your Apple Developer Program membership must fill out the [HCE Entitlement Request Form](https://developer.apple.com/contact/request/hce-entitlement/). You need to declare your use case (e.g. corporate badges) and the list of Application Identifiers (AIDs) your app handles. Once granted, add the following keys to your `ios/App/App/App.entitlements` file:

```xml
<key>com.apple.developer.nfc.hce</key>
<true/>
<key>com.apple.developer.nfc.hce.iso7816.select-identifier-prefixes</key>
<array>
    <string>F0010203040506</string>
</array>
```

Replace the value(s) of `com.apple.developer.nfc.hce.iso7816.select-identifier-prefixes` with the AIDs you registered with Apple. Each AID must be a hexadecimal string with an even number of 10 to 32 digits.

**Attention**: Only call [`startEmulation(...)`](#startemulation) if your app has these entitlements. Otherwise, the app ends. The app also ends if an AID is not valid.

If users should be able to choose your app as their default contactless app in the iOS Settings app, also add the optional `com.apple.developer.nfc.hce.default-contactless-app` key:

```xml
<key>com.apple.developer.nfc.hce.default-contactless-app</key>
<true/>
```

On iOS, card emulation only supports ISO 7816-4 commands over ISO 14443-4. After [`startEmulation(...)`](#startemulation), the system shows a sheet as soon as an NFC reader is detected. An emulation lasts up to 60 seconds. After that, the session ends and you need to call `startEmulation(...)` again.

You can find more information about this in the [Apple documentation](https://developer.apple.com/support/hce-transactions-in-apps/).

## Configuration

No configuration required for this plugin.

## Usage

The following examples show how to read, write, make read-only, erase, and format NFC tags, send raw commands, check NFC support and permissions, and use Host Card Emulation.

### Read an NFC tag

Start a scan session and listen for the `nfcTagScanned` event to receive the scanned tag. Only one session can be active at a time, so stop the session as soon as you are done. On iOS, starting a scan session triggers the NFC Reader Session alert:

```typescript
import { Nfc } from '@capawesome-team/capacitor-nfc';

const read = async () => {
  return new Promise((resolve) => {
    Nfc.addListener('nfcTagScanned', async (event) => {
      await Nfc.stopScanSession();
      resolve(event.nfcTag);
    });

    Nfc.startScanSession();
  });
};
```

### Write to an NFC tag

Create an NDEF record, for example with `NfcUtils` (see [Utils](#utils)), and write it to the tag from within the `nfcTagScanned` handler:

```typescript
import { Nfc, NfcUtils } from '@capawesome-team/capacitor-nfc';

const createNdefTextRecord = () => {
  const { record } = NfcUtils.createNdefTextRecord({ text: 'Capacitor NFC Plugin' });
  return record;
};

const write = async () => {
  return new Promise((resolve) => {
    const record = createNdefTextRecord();

    Nfc.addListener('nfcTagScanned', async (event) => {
      await Nfc.write({ message: { records: [record] } });
      await Nfc.stopScanSession();
      resolve();
    });

    Nfc.startScanSession();
  });
};
```

### Make an NFC tag read-only

Use the `makeReadOnly()` method to write-protect a tag. **Attention**: This is permanent and cannot be undone:

```typescript
import { Nfc } from '@capawesome-team/capacitor-nfc';

const makeReadOnly = async () => {
  return new Promise((resolve) => {
    Nfc.addListener('nfcTagScanned', async (event) => {
      await Nfc.makeReadOnly();
      await Nfc.stopScanSession();
      resolve();
    });

    Nfc.startScanSession();
  });
};
```

### Erase or format an NFC tag

Use the `erase()` method to write an empty NDEF message to the tag, or the `format()` method to format the tag as NDEF first. The `format()` method is only available on Android:

```typescript
import { Nfc } from '@capawesome-team/capacitor-nfc';

const erase = async () => {
  return new Promise((resolve) => {
    Nfc.addListener('nfcTagScanned', async (event) => {
      await Nfc.erase();
      await Nfc.stopScanSession();
      resolve();
    });

    Nfc.startScanSession();
  });
};

const format = async () => {
  return new Promise((resolve) => {
    Nfc.addListener('nfcTagScanned', async (event) => {
      await Nfc.format();
      await Nfc.stopScanSession();
      resolve();
    });

    Nfc.startScanSession();
  });
};
```

### Send raw commands to an NFC tag

Use the `transceive(...)` method to send raw commands to the tag and receive the response. On Android, you must connect to the tag with `connect(...)` first and close the connection with `close()` afterwards. On iOS, pass the tag technology directly to `transceive(...)`. This method is only available on Android and iOS. The following example reads the signature of a tag:

```typescript
import { Nfc, NfcTagTechType } from '@capawesome-team/capacitor-nfc';
import { Capacitor } from '@capacitor/core';

const readSignature = async () => {
  return new Promise((resolve) => {
    Nfc.addListener('nfcTagScanned', async (event) => {
      if (Capacitor.getPlatform() === 'android') {
        // 1. Connect to the tag.
        await Nfc.connect({ techType: NfcTagTechType.NfcA }); 
        // 2. Send one or more commands to the tag and receive the response.
        const result = await Nfc.transceive({ data: [60, 0] });
        // 3. Close the connection to the tag.
        await Nfc.close();
        await Nfc.stopScanSession();
        resolve(result);
      } else {
        // 1. Send one or more commands to the tag and receive the response.
        const result = await Nfc.transceive({ techType: NfcTagTechType.NfcA, data: [60, 0] });
        await Nfc.stopScanSession();
        resolve(result);
      }
    });

    Nfc.startScanSession();
  });
};
```

### Check whether NFC is supported and enabled

Use the `isAvailable()` method to check whether NFC is available on the device and the `isEnabled()` method to check whether NFC is enabled:

```typescript
import { Nfc } from '@capawesome-team/capacitor-nfc';

const isAvailable = async () => {
  const { nfc } = await Nfc.isAvailable();
  return nfc;
};

const isEnabled = async () => {
  const { isEnabled } = await Nfc.isEnabled();
  return isEnabled;
};
```

### Open the NFC device settings

Open the NFC device settings so that the user can enable or disable NFC. Only available on Android:

```typescript
import { Nfc } from '@capawesome-team/capacitor-nfc';

const openSettings = async () => {
  await Nfc.openSettings();
};
```

### Check and request permissions

Checking and requesting permissions is only needed on Web. On Android and iOS, `granted` is returned on every device with NFC. On a device without NFC, both methods reject with the error code `UNAVAILABLE`:

```typescript
import { Nfc } from '@capawesome-team/capacitor-nfc';

const checkPermissions = async () => {
  const { nfc } = await Nfc.checkPermissions();
  return nfc;
};

const requestPermissions = async () => {
  const { nfc } = await Nfc.requestPermissions();
  return nfc;
};
```

### Remove all listeners

Remove all listeners for this plugin when they are no longer needed:

```typescript
import { Nfc } from '@capawesome-team/capacitor-nfc';

const removeAllListeners = async () => {
  await Nfc.removeAllListeners();
};
```

### Advanced

#### HCE

Host Card Emulation (HCE) allows your device to emulate an NFC card that other devices can interact with. The first example below demonstrates how to send APDU commands from an NFC reader using the `transceive(...)` method:

```typescript
import { Nfc, NfcTagTechType } from '@capawesome-team/capacitor-nfc';
import { Capacitor } from '@capacitor/core';

const sendApduCommands = async () => {
  return new Promise((resolve) => {
    Nfc.addListener('nfcTagScanned', async (event) => {
      // Define APDU commands
      const selectApdu = [0x00, 0xA4, 0x04, 0x00, 0x07, 0xF0, 0x01, 0x02, 0x03, 0x04, 0x05, 0x06, 0x00];
      const customApdu = [0x00, 0x01, 0x00, 0x00, 0x00];

      // Connect to the tag (Android only)
      if (Capacitor.getPlatform() === 'android') {
        await Nfc.connect({ techType: NfcTagTechType.IsoDep });
      }

      // Send SELECT APDU command
      const selectResponse = await Nfc.transceive({
        techType: NfcTagTechType.Iso7816,
        data: selectApdu
      });

      // Send custom APDU command
      const customResponse = await Nfc.transceive({
        techType: NfcTagTechType.Iso7816,
        data: customApdu
      });

      // Close the connection (Android only)
      if (Capacitor.getPlatform() === 'android') {
        await Nfc.close();
      }

      // Stop the scan session
      await Nfc.stopScanSession();
      resolve();
    });
    // Start the scan session
    Nfc.startScanSession();
  });
};
```

The second example below demonstrates how to respond to APDU commands sent by an NFC reader using the `commandReceived` event listener and the `respond(...)` method:

```typescript
import { Nfc } from '@capawesome-team/capacitor-nfc';
import { Capacitor } from '@capacitor/core';

const respondToApduCommands = async () => {
  // Listen for incoming APDU commands
  Nfc.addListener('commandReceived', async (event) => {
    // Parse the incoming command
    const command = event.data;

    // Check if it's a SELECT command
    if (command[0] === 0x00 && command[1] === 0xA4 && command[2] === 0x04 && command[3] === 0x00) {
      // Respond with success status (0x9000)
      const response = [0x90, 0x00];
      await Nfc.respond({ data: response });
    }
    // Check for custom command
    else if (command[0] === 0x00 && command[1] === 0x01) {
      // Respond with custom data
      const response = [0x48, 0x65, 0x6C, 0x6C, 0x6F, 0x90, 0x00]; // "Hello" + success status
      await Nfc.respond({ data: response });
    }
    // Unknown command
    else {
      // Respond with error status (0x6D00 - Instruction not supported)
      const response = [0x6D, 0x00];
      await Nfc.respond({ data: response });
    }
  });

  // Start the emulation session (iOS only).
  // On Android, Host Card Emulation runs through the registered service.
  // On iOS, only call this method if the app has the HCE entitlements.
  if (Capacitor.getPlatform() === 'ios') {
    await Nfc.startEmulation({ alertMessage: 'Keep your iPhone near the reader.' });
  }
};

const stopRespondingToApduCommands = async () => {
  // Stop the emulation session (iOS only)
  if (Capacitor.getPlatform() === 'ios') {
    await Nfc.stopEmulation();
  }
};
```

## API

<docgen-index>

* [`close()`](#close)
* [`connect(...)`](#connect)
* [`erase()`](#erase)
* [`format()`](#format)
* [`getAntennaInfo()`](#getantennainfo)
* [`isAvailable()`](#isavailable)
* [`isEnabled()`](#isenabled)
* [`isSupported()`](#issupported)
* [`makeReadOnly()`](#makereadonly)
* [`openSettings()`](#opensettings)
* [`respond(...)`](#respond)
* [`setAlertMessage(...)`](#setalertmessage)
* [`startEmulation(...)`](#startemulation)
* [`startScanSession(...)`](#startscansession)
* [`stopEmulation(...)`](#stopemulation)
* [`stopScanSession(...)`](#stopscansession)
* [`transceive(...)`](#transceive)
* [`write(...)`](#write)
* [`checkPermissions()`](#checkpermissions)
* [`requestPermissions()`](#requestpermissions)
* [`addListener('commandReceived', ...)`](#addlistenercommandreceived-)
* [`addListener('emulationFailed', ...)`](#addlisteneremulationfailed-)
* [`addListener('nfcLinkDeactivated', ...)`](#addlistenernfclinkdeactivated-)
* [`addListener('nfcTagScanned', ...)`](#addlistenernfctagscanned-)
* [`addListener('scanSessionCanceled', ...)`](#addlistenerscansessioncanceled-)
* [`addListener('scanSessionError', ...)`](#addlistenerscansessionerror-)
* [`removeAllListeners()`](#removealllisteners)
* [Interfaces](#interfaces)
* [Type Aliases](#type-aliases)
* [Enums](#enums)

</docgen-index>

<docgen-api>
<!--Update the source file JSDoc comments and rerun docgen to update the docs below-->

### close()

```typescript
close() => Promise<void>
```

Close the connection to the tag.

This method must be called from within a `nfcTagScanned` handler.

Only available on Android.

**Since:** 6.0.0

--------------------


### connect(...)

```typescript
connect(options: ConnectOptions) => Promise<void>
```

Connect to the tag and enable I/O operations.

This method must be called from within a `nfcTagScanned` handler.

Only available on Android.

| Param         | Type                                                      |
| ------------- | --------------------------------------------------------- |
| **`options`** | <code><a href="#connectoptions">ConnectOptions</a></code> |

**Since:** 6.0.0

--------------------


### erase()

```typescript
erase() => Promise<void>
```

Erase the NFC tag by writing an empty NDEF message.

This method must be called from within a `nfcTagScanned` handler.

**Since:** 0.3.0

--------------------


### format()

```typescript
format() => Promise<void>
```

Format the NFC tag as NDEF and write an empty NDEF message.

This method must be called from within a `nfcTagScanned` handler.

Only available on Android.

**Since:** 0.3.0

--------------------


### getAntennaInfo()

```typescript
getAntennaInfo() => Promise<GetAntennaInfoResult>
```

Returns information regarding Nfc antennas on the device such as their relative positioning on the device.

Only available on Android.

**Returns:** <code>Promise&lt;<a href="#getantennainforesult">GetAntennaInfoResult</a>&gt;</code>

**Since:** 6.1.0

--------------------


### isAvailable()

```typescript
isAvailable() => Promise<IsAvailableResult>
```

Returns whether or not NFC is available.

**Returns:** <code>Promise&lt;<a href="#isavailableresult">IsAvailableResult</a>&gt;</code>

**Since:** 7.2.0

--------------------


### isEnabled()

```typescript
isEnabled() => Promise<IsEnabledResult>
```

Returns whether or not NFC is enabled.

On **iOS**, there is no global NFC on/off setting, so this method returns
`true` on every device with NFC. On **Web**, the plugin cannot read the
setting, so this method returns `true` in every browser that supports
Web NFC.

**Returns:** <code>Promise&lt;<a href="#isenabledresult">IsEnabledResult</a>&gt;</code>

**Since:** 0.0.1

--------------------


### isSupported()

```typescript
isSupported() => Promise<IsSupportedResult>
```

Returns whether or not NFC is supported.

**Returns:** <code>Promise&lt;<a href="#issupportedresult">IsSupportedResult</a>&gt;</code>

**Since:** 0.0.1

--------------------


### makeReadOnly()

```typescript
makeReadOnly() => Promise<void>
```

Make a NFC tag readonly.

This method must be called from within a `nfcTagScanned` handler.

**Attention:** This is permanent and can not be undone.

**Since:** 0.0.1

--------------------


### openSettings()

```typescript
openSettings() => Promise<void>
```

Opens the NFC device settings so that the user can enable or disable NFC.

Only available on Android.

**Since:** 0.0.1

--------------------


### respond(...)

```typescript
respond(options: RespondOptions) => Promise<void>
```

Send a response APDU back to the remote device.

Only available on Android and iOS.

On **iOS**, this must be called in response to a `commandReceived` event
during an active emulation session started with `startEmulation(...)`.

| Param         | Type                                                      |
| ------------- | --------------------------------------------------------- |
| **`options`** | <code><a href="#respondoptions">RespondOptions</a></code> |

**Since:** 6.3.0

--------------------


### setAlertMessage(...)

```typescript
setAlertMessage(options: SetAlertMessageOptions) => Promise<void>
```

Set a custom message, which is displayed in the NFC Reader Session alert.

Only available on iOS.

| Param         | Type                                                                      |
| ------------- | ------------------------------------------------------------------------- |
| **`options`** | <code><a href="#setalertmessageoptions">SetAlertMessageOptions</a></code> |

**Since:** 6.2.0

--------------------


### startEmulation(...)

```typescript
startEmulation(options?: StartEmulationOptions | undefined) => Promise<void>
```

Start a Host Card Emulation (HCE) session so that the device can emulate
an NFC card that other devices can interact with.

The system sheet appears as soon as an NFC reader is detected.

**Attention**: Only call this method if the app has the
`com.apple.developer.nfc.hce` entitlement. Otherwise, the app ends.
Each application identifier in the
`com.apple.developer.nfc.hce.iso7816.select-identifier-prefixes`
entitlement must be a hexadecimal string with an even number of
10 to 32 digits.

⚠️ **Experimental:** This method can change in a minor release.

Only available on iOS.

| Param         | Type                                                                    |
| ------------- | ----------------------------------------------------------------------- |
| **`options`** | <code><a href="#startemulationoptions">StartEmulationOptions</a></code> |

**Since:** 9.0.0

--------------------


### startScanSession(...)

```typescript
startScanSession(options?: StartScanSessionOptions | undefined) => Promise<void>
```

Start a scan session.
Only one session can be active at a time.

Stop the session as soon as you are done using `stopScanSession(...)`.

On iOS, this will trigger the NFC Reader Session alert.

| Param         | Type                                                                        |
| ------------- | --------------------------------------------------------------------------- |
| **`options`** | <code><a href="#startscansessionoptions">StartScanSessionOptions</a></code> |

**Since:** 0.0.1

--------------------


### stopEmulation(...)

```typescript
stopEmulation(options?: StopEmulationOptions | undefined) => Promise<void>
```

Stop the active Host Card Emulation (HCE) session.

⚠️ **Experimental:** This method can change in a minor release.

Only available on iOS.

| Param         | Type                                                                  |
| ------------- | --------------------------------------------------------------------- |
| **`options`** | <code><a href="#stopemulationoptions">StopEmulationOptions</a></code> |

**Since:** 9.0.0

--------------------


### stopScanSession(...)

```typescript
stopScanSession(options?: StopScanSessionOptions | undefined) => Promise<void>
```

Stop the active scan session.

| Param         | Type                                                                      |
| ------------- | ------------------------------------------------------------------------- |
| **`options`** | <code><a href="#stopscansessionoptions">StopScanSessionOptions</a></code> |

**Since:** 0.0.1

--------------------


### transceive(...)

```typescript
transceive(options: TransceiveOptions) => Promise<TransceiveResult>
```

Send raw command to the tag and receive the response.

This method must be called from within a `nfcTagScanned` handler.

On **Android**, the tag must be connected with `connect()` first.

⚠️ **Experimental:** This method could not be tested extensively yet.
Please let us know if you discover any issues!

⚠️ **Attention**: A bad command can damage the tag forever.
Please read the Android and iOS documentation linked below first.

More information on how to use this method on **Android**: https://bit.ly/3ywSkvT

More information on how to use this method on **iOS** with...
- ISO 15693-3: https://apple.co/3Lliaum
- FeliCa: https://apple.co/3LpvRs6

Only available on Android and iOS.

| Param         | Type                                                            |
| ------------- | --------------------------------------------------------------- |
| **`options`** | <code><a href="#transceiveoptions">TransceiveOptions</a></code> |

**Returns:** <code>Promise&lt;<a href="#transceiveresult">TransceiveResult</a>&gt;</code>

**Since:** 0.3.0

--------------------


### write(...)

```typescript
write(options: WriteOptions) => Promise<void>
```

Write to a NFC tag.

This method must be called from within a `nfcTagScanned` handler.

| Param         | Type                                                  |
| ------------- | ----------------------------------------------------- |
| **`options`** | <code><a href="#writeoptions">WriteOptions</a></code> |

**Since:** 0.0.1

--------------------


### checkPermissions()

```typescript
checkPermissions() => Promise<PermissionResult>
```

Check permission for reading and writing NFC tags.

This method is only needed on Web.
On Android and iOS, `granted` is returned on every device with NFC.

**Returns:** <code>Promise&lt;<a href="#permissionresult">PermissionResult</a>&gt;</code>

**Since:** 0.0.1

--------------------


### requestPermissions()

```typescript
requestPermissions() => Promise<PermissionResult>
```

Request permission for reading and writing NFC tags.

This method is only needed on Web.
On Android and iOS, `granted` is returned on every device with NFC.

**Returns:** <code>Promise&lt;<a href="#permissionresult">PermissionResult</a>&gt;</code>

**Since:** 0.0.1

--------------------


### addListener('commandReceived', ...)

```typescript
addListener(eventName: 'commandReceived', listenerFunc: (event: CommandReceivedEvent) => void) => Promise<PluginListenerHandle>
```

Called whenever a NFC reader sends an Application Protocol Data Unit (APDU).

Only available on Android and iOS.

On **iOS**, this is only emitted during an active emulation session
started with `startEmulation(...)`.

| Param              | Type                                                                                      |
| ------------------ | ----------------------------------------------------------------------------------------- |
| **`eventName`**    | <code>'commandReceived'</code>                                                            |
| **`listenerFunc`** | <code>(event: <a href="#commandreceivedevent">CommandReceivedEvent</a>) =&gt; void</code> |

**Returns:** <code>Promise&lt;<a href="#pluginlistenerhandle">PluginListenerHandle</a>&gt;</code>

**Since:** 6.3.0

--------------------


### addListener('emulationFailed', ...)

```typescript
addListener(eventName: 'emulationFailed', listenerFunc: (event: EmulationFailedEvent) => void) => Promise<PluginListenerHandle>
```

Called when an emulation session failed with an error.

⚠️ **Experimental:** This event can change in a minor release.

Only available on iOS.

| Param              | Type                                                                                      |
| ------------------ | ----------------------------------------------------------------------------------------- |
| **`eventName`**    | <code>'emulationFailed'</code>                                                            |
| **`listenerFunc`** | <code>(event: <a href="#emulationfailedevent">EmulationFailedEvent</a>) =&gt; void</code> |

**Returns:** <code>Promise&lt;<a href="#pluginlistenerhandle">PluginListenerHandle</a>&gt;</code>

**Since:** 9.0.0

--------------------


### addListener('nfcLinkDeactivated', ...)

```typescript
addListener(eventName: 'nfcLinkDeactivated', listenerFunc: (event: NfcLinkDeactivatedEvent) => void) => Promise<PluginListenerHandle>
```

Called when the NFC link has been deactivated or lost.

Only available on Android and iOS.

On **iOS**, this is only emitted during an active emulation session
started with `startEmulation(...)`.

| Param              | Type                                                                                            |
| ------------------ | ----------------------------------------------------------------------------------------------- |
| **`eventName`**    | <code>'nfcLinkDeactivated'</code>                                                               |
| **`listenerFunc`** | <code>(event: <a href="#nfclinkdeactivatedevent">NfcLinkDeactivatedEvent</a>) =&gt; void</code> |

**Returns:** <code>Promise&lt;<a href="#pluginlistenerhandle">PluginListenerHandle</a>&gt;</code>

**Since:** 6.3.0

--------------------


### addListener('nfcTagScanned', ...)

```typescript
addListener(eventName: 'nfcTagScanned', listenerFunc: (event: NfcTagScannedEvent) => void) => Promise<PluginListenerHandle>
```

Called when a new NFC tag is scanned.

| Param              | Type                                                                                  |
| ------------------ | ------------------------------------------------------------------------------------- |
| **`eventName`**    | <code>'nfcTagScanned'</code>                                                          |
| **`listenerFunc`** | <code>(event: <a href="#nfctagscannedevent">NfcTagScannedEvent</a>) =&gt; void</code> |

**Returns:** <code>Promise&lt;<a href="#pluginlistenerhandle">PluginListenerHandle</a>&gt;</code>

**Since:** 0.0.1

--------------------


### addListener('scanSessionCanceled', ...)

```typescript
addListener(eventName: 'scanSessionCanceled', listenerFunc: () => void) => Promise<PluginListenerHandle>
```

Called when the user cancels the scan session.

It is not called when the app stops the session with `stopScanSession(...)`.

Only available on iOS.

| Param              | Type                               |
| ------------------ | ---------------------------------- |
| **`eventName`**    | <code>'scanSessionCanceled'</code> |
| **`listenerFunc`** | <code>() =&gt; void</code>         |

**Returns:** <code>Promise&lt;<a href="#pluginlistenerhandle">PluginListenerHandle</a>&gt;</code>

**Since:** 0.0.1

--------------------


### addListener('scanSessionError', ...)

```typescript
addListener(eventName: 'scanSessionError', listenerFunc: (event: ScanSessionErrorEvent) => void) => Promise<PluginListenerHandle>
```

Called when an error occurs during the scan session.

| Param              | Type                                                                                        |
| ------------------ | ------------------------------------------------------------------------------------------- |
| **`eventName`**    | <code>'scanSessionError'</code>                                                             |
| **`listenerFunc`** | <code>(event: <a href="#scansessionerrorevent">ScanSessionErrorEvent</a>) =&gt; void</code> |

**Returns:** <code>Promise&lt;<a href="#pluginlistenerhandle">PluginListenerHandle</a>&gt;</code>

**Since:** 0.0.1

--------------------


### removeAllListeners()

```typescript
removeAllListeners() => Promise<void>
```

Remove all listeners for this plugin.

**Since:** 0.0.1

--------------------


### Interfaces


#### ConnectOptions

| Prop           | Type                                                      | Description                                                        | Since |
| -------------- | --------------------------------------------------------- | ------------------------------------------------------------------ | ----- |
| **`techType`** | <code><a href="#nfctagtechtype">NfcTagTechType</a></code> | The NFC tag technology to connect with. Only available on Android. | 6.0.0 |


#### GetAntennaInfoResult

| Prop                    | Type                   | Description                               | Since |
| ----------------------- | ---------------------- | ----------------------------------------- | ----- |
| **`availableAntennas`** | <code>Antenna[]</code> | The available NFC antennas on the device. | 6.1.0 |
| **`deviceHeight`**      | <code>number</code>    | The height of the device in millimeters.  | 6.1.0 |
| **`deviceWidth`**       | <code>number</code>    | The width of the device in millimeters.   | 6.1.0 |
| **`isDeviceFoldable`**  | <code>boolean</code>   | Whether or not the device is foldable.    | 6.1.0 |


#### Antenna

| Prop            | Type                | Description                                                   | Since |
| --------------- | ------------------- | ------------------------------------------------------------- | ----- |
| **`locationX`** | <code>number</code> | The location of the NFC antenna on the X axis in millimeters. | 6.1.0 |
| **`locationY`** | <code>number</code> | The location of the NFC antenna on the Y axis in millimeters. | 6.1.0 |


#### IsAvailableResult

| Prop      | Type                 | Description                                                                                                                                                                                                                                      | Since |
| --------- | -------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | ----- |
| **`hce`** | <code>boolean</code> | Whether or not Host Card Emulation (HCE) is available on the device. On **iOS**, this is `true` if the device supports card emulation (iOS 17.4 and later). It does not check the entitlement or the region. On **Web**, this is always `false`. | 7.2.0 |
| **`nfc`** | <code>boolean</code> | Whether or not NFC is available on the device.                                                                                                                                                                                                   | 7.2.0 |


#### IsEnabledResult

| Prop            | Type                 | Since |
| --------------- | -------------------- | ----- |
| **`isEnabled`** | <code>boolean</code> | 0.0.1 |


#### IsSupportedResult

| Prop              | Type                 | Description                                                                                              | Since |
| ----------------- | -------------------- | -------------------------------------------------------------------------------------------------------- | ----- |
| **`isSupported`** | <code>boolean</code> |                                                                                                          | 0.0.1 |
| **`nfc`**         | <code>boolean</code> | Whether or not NFC is supported on the device.                                                           | 6.3.0 |
| **`hce`**         | <code>boolean</code> | Whether or not Host Card Emulation (HCE) is supported on the device. On **iOS**, this is always `false`. | 6.3.0 |


#### RespondOptions

| Prop       | Type                  | Description    | Since |
| ---------- | --------------------- | -------------- | ----- |
| **`data`** | <code>number[]</code> | Bytes to send. | 6.3.0 |


#### SetAlertMessageOptions

| Prop          | Type                | Description                                                             | Since |
| ------------- | ------------------- | ----------------------------------------------------------------------- | ----- |
| **`message`** | <code>string</code> | The custom message, which is displayed in the NFC Reader Session alert. | 6.2.0 |


#### StartEmulationOptions

| Prop               | Type                | Description                                                               | Since |
| ------------------ | ------------------- | ------------------------------------------------------------------------- | ----- |
| **`alertMessage`** | <code>string</code> | A custom message, which is displayed in the system sheet while emulating. | 9.0.0 |


#### StartScanSessionOptions

| Prop                    | Type                          | Description                                                                                                                                                                                                  | Default                                                       | Since |
| ----------------------- | ----------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | ------------------------------------------------------------- | ----- |
| **`alertMessage`**      | <code>string</code>           | A custom message, which is displayed in the NFC Reader Session alert. Only available on iOS.                                                                                                                 |                                                               | 0.0.1 |
| **`compatibilityMode`** | <code>boolean</code>          | Whether or not to use the [`NFCNDEFReaderSession`](https://developer.apple.com/documentation/corenfc/nfcndefreadersession). **Attention:** This mode only supports reading NDEF tags. Only available on iOS. | <code>false</code>                                            | 6.4.0 |
| **`techTypes`**         | <code>NfcTagTechType[]</code> | The NFC tag technologies to filter on in this session. Only available on Android.                                                                                                                            |                                                               | 0.0.1 |
| **`mimeTypes`**         | <code>string[]</code>         | Mime types to filter on in this session. Only available on Android.                                                                                                                                          |                                                               | 0.0.1 |
| **`pollingOptions`**    | <code>PollingOption[]</code>  | Type of tags to detect during a polling sequence. Only available on iOS.                                                                                                                                     | <code>[PollingOption.iso14443, PollingOption.iso15693]</code> | 0.2.0 |


#### StopEmulationOptions

| Prop         | Type                                                        | Description                                                        | Default                              | Since |
| ------------ | ----------------------------------------------------------- | ------------------------------------------------------------------ | ------------------------------------ | ----- |
| **`status`** | <code><a href="#emulationstatus">EmulationStatus</a></code> | The status to display in the system sheet when the emulation ends. | <code>EmulationStatus.Success</code> | 9.0.0 |


#### StopScanSessionOptions

| Prop               | Type                | Description                                                                                        | Since |
| ------------------ | ------------------- | -------------------------------------------------------------------------------------------------- | ----- |
| **`errorMessage`** | <code>string</code> | A custom error message, which is displayed in the NFC Reader Session alert. Only available on iOS. | 0.0.1 |


#### TransceiveResult

| Prop           | Type                  | Description                 | Since |
| -------------- | --------------------- | --------------------------- | ----- |
| **`response`** | <code>number[]</code> | Bytes received in response. | 0.3.0 |


#### TransceiveOptions

| Prop                       | Type                                                      | Description                                                                                                                                                                                                    | Since |
| -------------------------- | --------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ----- |
| **`techType`**             | <code><a href="#nfctagtechtype">NfcTagTechType</a></code> | The NFC tag technology to connect with. Only available on iOS.                                                                                                                                                 | 0.3.0 |
| **`data`**                 | <code>number[]</code>                                     | Bytes to send.                                                                                                                                                                                                 | 0.3.0 |
| **`iso15693RequestFlags`** | <code>Iso15693RequestFlag[]</code>                        | The request flags for the NFC tag technology type `NfcV` (ISO 15693-3). Only available on iOS.                                                                                                                 | 0.3.0 |
| **`iso15693CommandCode`**  | <code>number</code>                                       | The custom command code defined by the IC manufacturer for the NFC tag technology type `NfcV` (ISO 15693-3). Valid range is 0xA0 to 0xDF inclusively, 0x23 and 0x24 are also supported. Only available on iOS. | 0.3.0 |


#### WriteOptions

| Prop          | Type                                                | Description                | Since |
| ------------- | --------------------------------------------------- | -------------------------- | ----- |
| **`message`** | <code><a href="#ndefmessage">NdefMessage</a></code> | The NDEF message to write. | 0.0.1 |


#### NdefMessage

| Prop          | Type                      | Description                      | Since |
| ------------- | ------------------------- | -------------------------------- | ----- |
| **`records`** | <code>NdefRecord[]</code> | The records of the NDEF message. | 0.0.1 |


#### NdefRecord

| Prop          | Type                                                      | Description                                                                                                              | Since |
| ------------- | --------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------ | ----- |
| **`id`**      | <code>number[]</code>                                     | The record identifier as byte array.                                                                                     | 0.0.1 |
| **`payload`** | <code>number[]</code>                                     | The payload field data as byte array.                                                                                    | 0.0.1 |
| **`tnf`**     | <code><a href="#typenameformat">TypeNameFormat</a></code> | The record type name format which indicates the structure of the value of the `type` field.                              | 0.0.1 |
| **`type`**    | <code>number[]</code>                                     | The type of the record payload. This should be used in conjunction with the `tnf` field to determine the payload format. | 0.0.1 |


#### PermissionResult

| Prop      | Type                                                        | Description                                        | Since |
| --------- | ----------------------------------------------------------- | -------------------------------------------------- | ----- |
| **`nfc`** | <code><a href="#permissionstate">PermissionState</a></code> | Permission state for reading and writing NFC tags. | 0.0.1 |


#### PluginListenerHandle

| Prop         | Type                                      |
| ------------ | ----------------------------------------- |
| **`remove`** | <code>() =&gt; Promise&lt;void&gt;</code> |


#### CommandReceivedEvent

| Prop       | Type                  | Description                                  | Since |
| ---------- | --------------------- | -------------------------------------------- | ----- |
| **`data`** | <code>number[]</code> | The command received from the remote device. | 6.3.0 |


#### EmulationFailedEvent

| Prop          | Type                | Description        | Since |
| ------------- | ------------------- | ------------------ | ----- |
| **`message`** | <code>string</code> | The error message. | 9.0.0 |


#### NfcLinkDeactivatedEvent

| Prop         | Type                                                              | Description                               | Since |
| ------------ | ----------------------------------------------------------------- | ----------------------------------------- | ----- |
| **`reason`** | <code><a href="#deactivationreason">DeactivationReason</a></code> | The reason why the deactivation occurred. | 6.3.0 |


#### NfcTagScannedEvent

| Prop         | Type                                      | Description          | Since |
| ------------ | ----------------------------------------- | -------------------- | ----- |
| **`nfcTag`** | <code><a href="#nfctag">NfcTag</a></code> | The scanned NFC tag. | 0.0.1 |


#### NfcTag

| Prop                   | Type                                                | Description                                                                                        | Since |
| ---------------------- | --------------------------------------------------- | -------------------------------------------------------------------------------------------------- | ----- |
| **`atqa`**             | <code>number[]</code>                               | The ATQA/SENS_RES bytes of an NFC A tag. Only available on Android.                                | 0.0.1 |
| **`applicationData`**  | <code>number[]</code>                               | The Application Data bytes from ATQB/SENSB_RES of an NFC B tag. Only available on Android and iOS. | 0.0.1 |
| **`barcode`**          | <code>number[]</code>                               | The barcode bytes of an NfcBarcode tag. Only available on Android.                                 | 0.0.1 |
| **`canMakeReadOnly`**  | <code>boolean</code>                                | Whether the NDEF tag can be made read-only or not. Only available on Android.                      | 0.0.1 |
| **`dsfId`**            | <code>number[]</code>                               | The DSF ID bytes of an NFC V tag. Only available on Android.                                       | 0.0.1 |
| **`hiLayerResponse`**  | <code>number[]</code>                               | The higher layer response bytes of an ISO-DEP tag. Only available on Android.                      | 0.0.1 |
| **`historicalBytes`**  | <code>number[]</code>                               | The historical bytes of an ISO-DEP tag. Only available on Android and iOS.                         | 0.0.1 |
| **`id`**               | <code>number[]</code>                               | The tag identifier (low level serial number) which is used for anti-collision and identification.  | 0.0.1 |
| **`isWritable`**       | <code>boolean</code>                                | Whether the NDEF tag is writable or not. Only available on Android and iOS.                        | 0.0.1 |
| **`manufacturer`**     | <code>number[]</code>                               | The manufacturer bytes of an NFC F tag. Only available on Android and iOS.                         | 0.0.1 |
| **`manufacturerCode`** | <code>number</code>                                 | The Integrated Circuit (IC) manufacturer code of an NFC V tag. Only available on iOS.              | 6.3.0 |
| **`maxSize`**          | <code>number</code>                                 | The maximum NDEF message size in bytes. Only available on Android and iOS.                         | 0.0.1 |
| **`message`**          | <code><a href="#ndefmessage">NdefMessage</a></code> | The NDEF-formatted message.                                                                        | 0.0.1 |
| **`protocolInfo`**     | <code>number[]</code>                               | The Protocol Info bytes from ATQB/SENSB_RES of an NFC B tag. Only available on Android.            | 0.0.1 |
| **`responseFlags`**    | <code>number[]</code>                               | The Response Flag bytes of an NFC V tag. Only available on Android.                                | 0.0.1 |
| **`sak`**              | <code>number[]</code>                               | The SAK/SEL_RES bytes of an NFC A tag. Only available on Android.                                  | 0.0.1 |
| **`systemCode`**       | <code>number[]</code>                               | The System Code bytes of an NFC F tag. Only available on Android and iOS.                          | 0.0.1 |
| **`techTypes`**        | <code>NfcTagTechType[]</code>                       | The technologies available in this tag. Only available on Android and iOS.                         | 0.0.1 |
| **`type`**             | <code><a href="#nfctagtype">NfcTagType</a></code>   | The NDEF tag type. Only available on Android and iOS.                                              | 0.0.1 |


#### ScanSessionErrorEvent

| Prop          | Type                | Description        | Since |
| ------------- | ------------------- | ------------------ | ----- |
| **`message`** | <code>string</code> | The error message. | 0.0.1 |


### Type Aliases


#### PermissionState

<code>'prompt' | 'prompt-with-rationale' | 'granted' | 'denied'</code>


### Enums


#### NfcTagTechType

| Members                | Value                            | Description                                                                   | Since |
| ---------------------- | -------------------------------- | ----------------------------------------------------------------------------- | ----- |
| **`NfcA`**             | <code>'NFC_A'</code>             | The NFC-A (ISO 14443-3A) tag technology. Only available on Android.           | 0.0.1 |
| **`NfcB`**             | <code>'NFC_B'</code>             | The NFC-B (ISO 14443-3B) tag technology. Only available on Android.           | 0.0.1 |
| **`NfcF`**             | <code>'NFC_F'</code>             | The NFC-F (JIS 6319-4) tag technology. Only available on Android and iOS.     | 0.0.1 |
| **`NfcV`**             | <code>'NFC_V'</code>             | The NFC-V (ISO 15693) tag technology. Only available on Android and iOS.      | 0.0.1 |
| **`IsoDep`**           | <code>'ISO_DEP'</code>           | The ISO-DEP (ISO 14443-4) tag technology. Only available on Android.          | 0.0.1 |
| **`Iso7816`**          | <code>'ISO_7816'</code>          | The ISO 7816 tag technology. Only available on iOS.                           | 5.1.0 |
| **`Ndef`**             | <code>'NDEF'</code>              | The NDEF tag technology. Only available on Android.                           | 0.0.1 |
| **`MifareClassic`**    | <code>'MIFARE_CLASSIC'</code>    | The MIFARE Classic tag technology. Only available on Android.                 | 0.0.1 |
| **`MifareDesfire`**    | <code>'MIFARE_DESFIRE'</code>    | The MIFARE Desfire tag technology. Only available on iOS.                     | 5.1.0 |
| **`MifarePlus`**       | <code>'MIFARE_PLUS'</code>       | The MIFARE Plus tag technology. Only available on iOS.                        | 5.1.0 |
| **`MifareUltralight`** | <code>'MIFARE_ULTRALIGHT'</code> | The MIFARE Ultralight tag technology. Only available on Android and iOS.      | 0.0.1 |
| **`NfcBarcode`**       | <code>'NFC_BARCODE'</code>       | The technology of a tag containing just a barcode. Only available on Android. | 0.0.1 |
| **`NdefFormatable`**   | <code>'NDEF_FORMATABLE'</code>   | The NDEF formatable tag technology. Only available on Android.                | 0.0.1 |


#### PollingOption

| Members        | Value                   | Description                                                   | Since |
| -------------- | ----------------------- | ------------------------------------------------------------- | ----- |
| **`iso14443`** | <code>'iso14443'</code> | The option for detecting ISO 7816-compatible and MIFARE tags. | 0.2.0 |
| **`iso15693`** | <code>'iso15693'</code> | The option for detecting ISO 15693 tags.                      | 0.2.0 |
| **`iso18092`** | <code>'iso18092'</code> | The option for detecting FeliCa tags.                         | 0.2.0 |


#### EmulationStatus

| Members       | Value                  | Description                                          | Since |
| ------------- | ---------------------- | ---------------------------------------------------- | ----- |
| **`Success`** | <code>'SUCCESS'</code> | The system sheet shows that the emulation succeeded. | 9.0.0 |
| **`Failure`** | <code>'FAILURE'</code> | The system sheet shows that the emulation failed.    | 9.0.0 |


#### Iso15693RequestFlag

| Members                   | Value                              | Since |
| ------------------------- | ---------------------------------- | ----- |
| **`address`**             | <code>'address'</code>             | 0.3.0 |
| **`commandSpecificBit8`** | <code>'commandSpecificBit8'</code> | 0.3.0 |
| **`dualSubCarriers`**     | <code>'dualSubCarriers'</code>     | 0.3.0 |
| **`highDataRate`**        | <code>'highDataRate'</code>        | 0.3.0 |
| **`option`**              | <code>'option'</code>              | 0.3.0 |
| **`protocolExtension`**   | <code>'protocolExtension'</code>   | 0.3.0 |
| **`select`**              | <code>'select'</code>              | 0.3.0 |


#### TypeNameFormat

| Members           | Value          | Description                                                                                            | Since |
| ----------------- | -------------- | ------------------------------------------------------------------------------------------------------ | ----- |
| **`Empty`**       | <code>0</code> | An empty record with no type or payload.                                                               | 0.0.1 |
| **`WellKnown`**   | <code>1</code> | A predefined type defined in the RTD specification of the NFC Forum.                                   | 0.0.1 |
| **`MimeMedia`**   | <code>2</code> | An Internet media type as defined in RFC 2046.                                                         | 0.0.1 |
| **`AbsoluteUri`** | <code>3</code> | A URI as defined in RFC 3986.                                                                          | 0.0.1 |
| **`External`**    | <code>4</code> | A user-defined value that is based on the rules of the NFC Forum Record Type Definition specification. | 0.0.1 |
| **`Unknown`**     | <code>5</code> | Type is unknown.                                                                                       | 0.0.1 |
| **`Unchanged`**   | <code>6</code> | Indicates the payload is an intermediate or final chunk of a chunked NDEF Record.                      | 0.0.1 |


#### DeactivationReason

| Members          | Value          | Description                                                                                                                                    | Since |
| ---------------- | -------------- | ---------------------------------------------------------------------------------------------------------------------------------------------- | ----- |
| **`LinkLoss`**   | <code>0</code> | Indicates deactivation was due to the NFC link being lost. On **iOS**, this is used when the reader disconnects or the emulation session ends. | 6.3.0 |
| **`Deselected`** | <code>1</code> | Indicates deactivation was due to a different AID being selected. Only available on Android.                                                   | 6.3.0 |


#### NfcTagType

| Members                 | Value                              | Description                        | Since |
| ----------------------- | ---------------------------------- | ---------------------------------- | ----- |
| **`NfcForumType1`**     | <code>'NFC_FORUM_TYPE_1'</code>    | Only available on Android.         | 0.0.1 |
| **`NfcForumType2`**     | <code>'NFC_FORUM_TYPE_2'</code>    | Only available on Android.         | 0.0.1 |
| **`NfcForumType3`**     | <code>'NFC_FORUM_TYPE_3'</code>    | Only available on Android and iOS. | 0.0.1 |
| **`NfcForumType4`**     | <code>'NFC_FORUM_TYPE_4'</code>    | Only available on Android.         | 0.0.1 |
| **`MifareClassic`**     | <code>'MIFARE_CLASSIC'</code>      | Only available on Android.         | 0.0.1 |
| **`MifareDesfire`**     | <code>'MIFARE_DESFIRE'</code>      |                                    | 0.0.1 |
| **`MifarePlus`**        | <code>'MIFARE_PLUS'</code>         | Only available on Android.         | 0.0.1 |
| **`MifarePro`**         | <code>'MIFARE_PRO'</code>          | Only available on Android.         | 0.0.1 |
| **`MifareUltralight`**  | <code>'MIFARE_ULTRALIGHT'</code>   | Only available on Android.         | 0.0.1 |
| **`MifareUltralightC`** | <code>'MIFARE_ULTRALIGHT_C'</code> | Only available on Android.         | 0.0.1 |

</docgen-api>

## Utils

This plugin provides the `NfcUtils` object that can be used for various NFC-related operations, for example, creating NDEF records:

```ts
import { NfcUtils } from '@capawesome-team/capacitor-nfc';

const createNdefTextRecord = () => {
  const { record } = NfcUtils.createNdefTextRecord({ text: 'Capacitor NFC Plugin' });
  return record;
};
```

See [docs/utils/README.md](https://github.com/capawesome-team/capacitor-plugins/blob/main/packages/nfc/docs/utils/README.md) for more information.

## Troubleshooting

##### `The connection to service named com.apple.nfcd.service.corenfc was invalidated from this process`

This error occurs on iOS when the required NFC capability is not added to the app. To fix this, add the `Near Field Communication Tag Reading` capability in Xcode under the `Signing & Capabilities` tab. See [Add a capability to a target](https://help.apple.com/xcode/mac/current/#/dev88ff319e7) for more information.

## FAQ

### What do I need to configure before using the plugin on iOS?

You need to enable the `Near Field Communication Tag Reading` capability in Xcode, make sure the `App.entitlements` file contains the `com.apple.developer.nfc.readersession.formats` key, and add the `NFCReaderUsageDescription` key to the `Info.plist` file to tell the user why the app needs to use NFC. See the [Installation](#installation) section for details. If the capability is missing, the scan session fails with an error, as described in the [Troubleshooting](#troubleshooting) section.

### Is Host Card Emulation (HCE) available on all platforms?

No, card emulation is available on Android and iOS, but not on Web. On Android, you need to declare an HCE service in your `AndroidManifest.xml`. On iOS, card emulation is experimental, needs iOS 17.4 or later and an entitlement from Apple, and starts with `startEmulation(...)`. See the [Installation](#installation) section for details. On Android, you can check whether HCE is supported on the device using the `isSupported()` method. On iOS, the `hce` value is always `false`.

### Can I launch my app by scanning an NFC tag?

Yes. On Android, you need to add an intent filter to your `AndroidManifest.xml` as described in the [Android documentation](https://developer.android.com/guide/topics/connectivity/nfc/nfc#dispatching). On iOS, the tag requires a URI record containing either a universal link or a supported URL scheme, as described in the [Core NFC documentation](https://developer.apple.com/documentation/corenfc/adding_support_for_background_tag_reading#3032598). See the [Installation](#installation) section for details.

### What is the difference between `isSupported` and `isEnabled`?

The `isSupported()` method returns whether the device supports NFC and Host Card Emulation (HCE) at all, while the `isEnabled()` method returns whether NFC is currently enabled. On Android, you can open the NFC device settings with `openSettings()` so that the user can enable NFC. On iOS and Web, `isEnabled()` reflects whether NFC reading is available on the device, since iOS does not expose a global NFC on/off setting.

### Can making an NFC tag read-only be undone?

No, the `makeReadOnly()` method permanently write-protects the tag and cannot be undone. On Android, you can check the `canMakeReadOnly` property of the scanned tag to find out whether it can be made read-only at all.

### Can I use this plugin with Ionic, React, Vue or Angular?

Yes, the plugin is framework-agnostic. It works in any Capacitor app regardless of the web framework, including Ionic with Angular, React, or Vue, as well as plain JavaScript projects.

## Related Plugins

- [Bluetooth Low Energy](https://capawesome.io/docs/sdks/capacitor/bluetooth-low-energy/): Communicate with Bluetooth Low Energy (BLE) devices in the central and peripheral role.
- [ML Kit Barcode Scanning](https://capawesome.io/docs/sdks/capacitor/mlkit/barcode-scanning/): Scan barcodes and QR codes with ML Kit Barcode Scanning.
- [Network](https://capawesome.io/docs/sdks/capacitor/network/): Access network information such as connection status and type, and listen for network changes.
- [Wifi](https://capawesome.io/docs/sdks/capacitor/wifi/): Manage Wi-Fi connectivity, including adding, connecting, and disconnecting networks.

## Newsletter

Stay up to date with the latest news and updates about the Capawesome, Capacitor, and Ionic ecosystem by subscribing to our [Capawesome Newsletter](https://capawesome.io/newsletter/).

## Changelog

See [CHANGELOG.md](https://github.com/capawesome-team/capacitor-plugins/blob/main/packages/nfc/CHANGELOG.md).

## Breaking Changes

See [BREAKING.md](https://github.com/capawesome-team/capacitor-plugins/blob/main/packages/nfc/BREAKING.md).

## License

See [LICENSE](https://github.com/capawesome-team/capacitor-plugins/blob/main/packages/nfc/LICENSE).
