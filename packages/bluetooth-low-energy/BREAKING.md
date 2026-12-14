# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 9.x.x](#version-9xx)
- [Version 8.x.x](#version-8xx)

## Version 9.x.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### Scan results

The `deviceScanned` event is now emitted for every advertisement packet and no longer only once per device. On iOS, the system still reports each device only once per scan while the app is in the background. The `allowDuplicates` option of `startScan(...)` has been removed. If your app needs one entry per device, keep the last event of each device:

```ts
const devices = new Map<string, DeviceScannedEvent>();
await BluetoothLowEnergy.addListener('deviceScanned', (event) => {
  devices.set(event.id, event);
});
```

### Bluetooth LE not available

On Android, all methods except `isAvailable()` and `isExtendedAdvertisingAvailable()` now reject with the error code `UNAVAILABLE` if the device has no Bluetooth LE. Before, they rejected with an error message and no error code, or resolved. Use `isAvailable()` to check before you call them.

On Android, `startScan(...)` now rejects with an error message and no error code if Bluetooth is turned off. Before, it resolved without starting a scan.

### Characteristic value updates

`setCharacteristicValue(...)` now resolves when the system has taken the value for the subscribed devices. Before, it resolved right away. Several calls are sent one after the other in the order of the calls. If the system does not take a value within 5 seconds, the call rejects with the message "Operation timed out". Use the new `timeout` option to change this time. The value of a call that timed out can still reach a device.

### Advertising start

`startAdvertising(...)` now adds the services first and starts advertising when the system has confirmed all of them. Before, advertising started while the services were still being added. If the system refuses a service, the call now rejects with an error message and no error code, and advertising does not start. Before, the call resolved and the service was missing. The call also rejects while an earlier `startAdvertising(...)` call has not finished, and when `stopAdvertising()` is called before it has finished.

## Version 8.x.x

### Capacitor 8

This plugin now supports **Capacitor 8**. The minimum Android SDK version is **24** and the iOS deployment target is **15.0**. Ensure your project meets these requirements before upgrading.

### Error code

On Web, all methods now return `UNIMPLEMENTED` instead of `UNAVAILABLE`.

### Error message for `startForegroundService`

On Android, the error message when starting a foreground service without the required permissions has changed to provide clearer guidance. The new error message explicitly mentions the need for the `FOREGROUND_SERVICE_CONNECTED_DEVICE` permission in the AndroidManifest.xml and that Bluetooth permissions must be granted. The original system error is now logged using the Capacitor Logger for debugging purposes.
