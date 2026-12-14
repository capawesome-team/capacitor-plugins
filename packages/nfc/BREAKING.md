# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 9.x.x](#version-9xx)
- [Version 8.x.x](#version-8xx)
- [Version 7.x.x](#version-7xx)
- [Version 6.x.x](#version-6xx)

## Version 9.x.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### `NfcUtils`

`NfcUtils` is now exported as a ready-made object and no longer as a class. Remove `new NfcUtils()` and call the methods on `NfcUtils` directly:

```diff
- const utils = new NfcUtils();
- const { record } = utils.createNdefTextRecord({ text: 'Hello' });
+ const { record } = NfcUtils.createNdefTextRecord({ text: 'Hello' });
```

If you used `NfcUtils` as a type, use the `INfcUtils` interface instead.

### NFC not available

Methods that need the NFC hardware now reject with the error code `UNAVAILABLE` if the device has no NFC. This includes the methods that stop a session, such as `stopScanSession()`, and `isEnabled()`, `checkPermissions()` and `requestPermissions()`. Before, some of them resolved without doing anything, `isEnabled()` returned `false`, `checkPermissions()` and `requestPermissions()` returned `granted` on Android and iOS, and the others rejected with an error message and no error code. On iOS, `startScanSession()` no longer fires the `scanSessionError` event in this case. Use `isAvailable()` to check before you call them: the `nfc` property for all methods, and the `hce` property for `respond(...)` on Android and for the card emulation methods on iOS.

On Android, `getAntennaInfo()` also rejects with `UNAVAILABLE` below Android 14. `isAvailable()` does not show this case. Your app can check the Android version itself. Before, it rejected with an error message and no error code.

### `scanSessionCanceled` event

On iOS, the `scanSessionCanceled` event is now only fired when the user cancels the scan session. Before, it was also fired a moment after your app stopped the session with `stopScanSession(...)`. If your app did work in the listener after its own stop, do that work after `stopScanSession(...)` resolves.

If the plugin cannot connect to a tag, it ends the session and now fires the `scanSessionError` event with the message "Could not connect to tag.". Before, it fired `scanSessionCanceled` in this case.

## Version 8.x.x

### Capacitor 8

This plugin now supports **Capacitor 8**. The minimum Android SDK version is **24** and the iOS deployment target is **15.0**. Ensure your project meets these requirements before upgrading.

### Error code

On Web, the following methods now return `UNIMPLEMENTED` instead of `UNAVAILABLE`: `format`, `respond`, `transceive`, `connect`, `close`, `isEnabled`, `openSettings`, `getAntennaInfo`, and `setAlertMessage`.

## Version 7.x.x

### `NfcTag.id` property

On **iOS**, the `id` property of the `NfcTag` interface was returned reversed for ISO 15693 tags. This issue has been fixed in this version. The `id` property is now returned correctly and behaves the same way as on Android. More information can be found in the discussion [#200](https://github.com/capawesome-team/capacitor-plugins/discussions/200).

## Version 6.x.x

### Capacitor 6

This plugin now only supports Capacitor 6.

### `transceive(...)` method

The `techType` property of the `TransceiveOptions` interface is now only available for iOS. On Android, the `connect(...)` method must first be called to establish the connection to an NFC tag. The `transceive(...)` method can then be used to send and receive data. Finally, the `close(...)` method must be called to terminate the connection.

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
        resolve(response);
      } else {
        // 1. Send one or more commands to the tag and receive the response.
        const result = await Nfc.transceive({ techType: NfcTagTechType.NfcA, data: [60, 0] });
        await Nfc.stopScanSession();
        resolve(response);
      }
    });

    Nfc.startScanSession();
  });
};
```
