# Changelog

## 9.0.0

### Major Changes

- [`21e82da450a64b426110af245429fa2a4489fce0`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/21e82da450a64b426110af245429fa2a4489fce0) ([#815](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/815)): fix!: start advertising in `startAdvertising(...)` after the services are added and reject if a service is refused (see `BREAKING.md`)

- [`587440bb5296c1f85cb6db8d11251d8ace02f04f`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/587440bb5296c1f85cb6db8d11251d8ace02f04f) ([#745](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/745)): refactor!: emit the `deviceScanned` event for every advertisement packet and remove the `allowDuplicates` option (see `BREAKING.md`)

- [`fe88e5d8ff1d36fd94a062649e0eeb6c2c7c04be`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/fe88e5d8ff1d36fd94a062649e0eeb6c2c7c04be) ([#811](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/811)): fix!: resolve `setCharacteristicValue(...)` when the system has taken the value and add the `timeout` option (see `BREAKING.md`)

- [`414b492d83653d3fd614f9f66735f610b866edf5`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/414b492d83653d3fd614f9f66735f610b866edf5) ([#738](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/738)): feat!: update to Capacitor 9 (see `BREAKING.md`)

- [`a22d5c28598b5b0c1473e14e9cce7d2044b965a1`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/a22d5c28598b5b0c1473e14e9cce7d2044b965a1) ([#781](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/781)): fix!: use the right error code for unavailable and unimplemented methods (see `BREAKING.md`)

### Minor Changes

- [`e97733b552e652e7ad6f1ed69c58bdcc09ef669c`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/e97733b552e652e7ad6f1ed69c58bdcc09ef669c) ([#810](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/810)): feat: add the `deviceId` property to the `characteristicWriteRequest` event

### Patch Changes

- [`37b42747cf80919b4c0aaf38a3909cd079aeb63e`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/37b42747cf80919b4c0aaf38a3909cd079aeb63e) ([#813](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/813)): fix(android): add the services of `startAdvertising(...)` one after the other

- [`b2ee3de43c4a9438eaa73b9ea4b6d762f512a86c`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/b2ee3de43c4a9438eaa73b9ea4b6d762f512a86c) ([#812](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/812)): fix(android): notify only the devices that subscribed to the characteristic, also those that subscribed to indications

- [`109a2d2948eddf567d01472bf8cb84e83c16eff7`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/109a2d2948eddf567d01472bf8cb84e83c16eff7) ([#730](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/730)): refactor(android): ship the ProGuard rules with the plugin

- [`ea281259bd43a670060cf871510dec394526f834`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/ea281259bd43a670060cf871510dec394526f834) ([#774](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/774)): docs: correct the platforms in the method descriptions

- [`109a2d2948eddf567d01472bf8cb84e83c16eff7`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/109a2d2948eddf567d01472bf8cb84e83c16eff7) ([#730](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/730)): chore: update the `LICENSE` file

## 8.3.2

### Patch Changes

- [`1ee39058f7192569420eb67020840942cea91500`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/1ee39058f7192569420eb67020840942cea91500) ([#602](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/602)): fix(android): reject `startAdvertising(...)` while Bluetooth is off instead of caching an advertiser without a GATT server

- [`1ee39058f7192569420eb67020840942cea91500`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/1ee39058f7192569420eb67020840942cea91500) ([#602](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/602)): fix(android): close the previous GATT client when `connect(...)` is called again for the same device

- [`1ee39058f7192569420eb67020840942cea91500`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/1ee39058f7192569420eb67020840942cea91500) ([#602](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/602)): fix(android): keep the existing connection when `connect(...)` is called for a connected device

- [`1ee39058f7192569420eb67020840942cea91500`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/1ee39058f7192569420eb67020840942cea91500) ([#602](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/602)): fix: export `BluetoothLowEnergyUtils` from the package

- [`1ee39058f7192569420eb67020840942cea91500`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/1ee39058f7192569420eb67020840942cea91500) ([#602](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/602)): fix(ios): normalize 32-bit UUIDs without truncating them

- [`8cabf0a524e2853b0d3032f03d537baaf188061e`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/8cabf0a524e2853b0d3032f03d537baaf188061e) ([#608](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/608)): fix(ios): invoke the saved `initialize(...)` callback only once instead of on every Bluetooth state change

- [`8cabf0a524e2853b0d3032f03d537baaf188061e`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/8cabf0a524e2853b0d3032f03d537baaf188061e) ([#608](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/608)): fix(ios): keep emitting `characteristicChanged` after `readCharacteristic(...)` and settle each pending call only once

- [`8cabf0a524e2853b0d3032f03d537baaf188061e`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/8cabf0a524e2853b0d3032f03d537baaf188061e) ([#608](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/608)): fix(ios): respond to characteristic read requests from the requested offset

- [`8cabf0a524e2853b0d3032f03d537baaf188061e`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/8cabf0a524e2853b0d3032f03d537baaf188061e) ([#608](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/608)): fix(ios): return the same normalized UUID format from `getServices(...)` and the `characteristicWriteRequest` event as from all other events, which now return lowercase 128-bit UUIDs instead of the short uppercase form

## 8.3.1

### Patch Changes

- [`d31e7c2b33eeabfaf0635b84b39d069c549bf50c`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/d31e7c2b33eeabfaf0635b84b39d069c549bf50c) ([#555](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/555)): fix(ios): remove the SPM test target that made the published package unresolvable by SwiftPM

## 8.3.0

### Minor Changes

- [`04d3494196c9bf6fde39e930220a00b681b8809f`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/04d3494196c9bf6fde39e930220a00b681b8809f) ([#379](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/379)): feat(android): add BLE 5 extended advertising support

## 8.2.0

### Minor Changes

- [`34dfe7e39c90fff8eb6d3d5cdb7bf0f2ec6eb84f`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/34dfe7e39c90fff8eb6d3d5cdb7bf0f2ec6eb84f) ([#436](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/436)): feat: expose advertisement data in `deviceScanned` event and add `allowDuplicates` option to `startScan(...)`

### Patch Changes

- [`b278d98c18cc8d6e9508657a4a76ce2795ece746`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/b278d98c18cc8d6e9508657a4a76ce2795ece746) ([#520](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/520)): fix(android): create the CCCD descriptor manually if the peripheral does not expose it

- [`b278d98c18cc8d6e9508657a4a76ce2795ece746`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/b278d98c18cc8d6e9508657a4a76ce2795ece746) ([#520](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/520)): fix(android): enable indications for indication-only characteristics when starting characteristic notifications

## 8.1.0

### Minor Changes

- [`528b7babaf862b2b66665f0df1c357e3e33eb127`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/528b7babaf862b2b66665f0df1c357e3e33eb127) ([#465](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/465)): feat(ios): support `showPowerAlert` option on `initialize`

- [`2ebcdbb02a4f6729f61c72cd4a43a5d8495a899e`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/2ebcdbb02a4f6729f61c72cd4a43a5d8495a899e) ([#430](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/430)): feat(android): support device name option for advertising

### Patch Changes

- [`2ebcdbb02a4f6729f61c72cd4a43a5d8495a899e`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/2ebcdbb02a4f6729f61c72cd4a43a5d8495a899e) ([#430](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/430)): fix(ios): use the device name as default when no `name` is provided for advertising

## 8.0.6

### Patch Changes

- [`ae6d88433783c1fdabce08a841078bd4420ea906`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/ae6d88433783c1fdabce08a841078bd4420ea906) ([#434](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/434)): chore: declare package license

- [`cc425a124a9ae2967f9e7a564f1fbfd450dd6464`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/cc425a124a9ae2967f9e7a564f1fbfd450dd6464) ([#455](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/455)): chore: replace LICENSE with the new End User License Agreement (EULA). See https://capawesome.io/legal/eula/ for the current version.

## 8.0.5

### Patch Changes

- [`dba12979fd3d107182b3b5e0c5480a8bf605d91f`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/dba12979fd3d107182b3b5e0c5480a8bf605d91f): fix(android): add null check for CCCD descriptor

## 8.0.4

### Patch Changes

- [`ae03cf50eb66ad15f91d922443cfb4e9c071ed8f`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/ae03cf50eb66ad15f91d922443cfb4e9c071ed8f) ([#406](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/406)): fix(android): AGP 9.0 no longer supports `proguard-android.txt`

## 8.0.3

### Patch Changes

- [`4f5b2b70f2b3407f1b6488a3f246219d24428a6f`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/4f5b2b70f2b3407f1b6488a3f246219d24428a6f) ([#393](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/393)): fix(ios): call completion callback in `stopAdvertising`

## 8.0.2

### Patch Changes

- [`188711410525c88de41b37c12000ae319e0c524a`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/188711410525c88de41b37c12000ae319e0c524a) ([#364](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/364)): fix(android): improve error handling for BLE advertising

## 8.0.1

### Patch Changes

- [`e89a9356329ce131ac99c9e02639c322398d1123`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/e89a9356329ce131ac99c9e02639c322398d1123) ([#360](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/360)): fix(android): add scan response data to advertising

## 8.0.0

### Major Changes

- [`9b4b5a5f34bc17e87543f3ee24ec38c1a6df344d`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/9b4b5a5f34bc17e87543f3ee24ec38c1a6df344d) ([#353](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/353)): feat!: update to Capacitor 8 (see `BREAKING.md`)

- [`c29868d4e168de35773a0ce3186061879549eafd`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/c29868d4e168de35773a0ce3186061879549eafd) ([#359](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/359)): feat(android)!: handle foreground service start failure with detailed error message

- [`d1c3bd063a4a41ee9b8a3b236da4cae128215650`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/d1c3bd063a4a41ee9b8a3b236da4cae128215650): fix!: throw correct error code (see `BREAKING.md`)

## 7.8.0

### Minor Changes

- [`b8a6aca6bb7865ca94febda252abb62564c0b563`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/b8a6aca6bb7865ca94febda252abb62564c0b563) ([#347](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/347)): feat(ios): support `isEnabled` method in peripheral mode

## 7.7.1

### Patch Changes

- [`a6497fd275daa215db8c16816678008958d15635`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/a6497fd275daa215db8c16816678008958d15635) ([#321](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/321)): fix(android): null pointer exception in `stopScan()` method

## 7.7.0

### Minor Changes

- [`6a09c180cc20d34b1d41c7d07816cb5c2869def7`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/6a09c180cc20d34b1d41c7d07816cb5c2869def7) ([#316](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/316)): feat(android): add `isLocationEnabled()` method

## 7.6.0

### Minor Changes

- [`5928660c975ada503e1db633378cf6da1ebd1e29`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/5928660c975ada503e1db633378cf6da1ebd1e29) ([#306](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/306)): feat: add default values for `StartForegroundServiceOptions`

- [`09ed4a9cd4dd0586e618df767c3729fd52994bfd`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/09ed4a9cd4dd0586e618df767c3729fd52994bfd) ([#302](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/302)): feat(android): add more headless task methods

- [`673f6c52d92aba22500fb034df4a2e73c3469c05`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/673f6c52d92aba22500fb034df4a2e73c3469c05) ([#304](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/304)): feat(ios): add `autoReconnect` option

## 7.5.0

### Minor Changes

- [`7b9593769844335769ccddcbf3205677facd33b0`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/7b9593769844335769ccddcbf3205677facd33b0) ([#275](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/275)): feat: automatically initialize the plugin on first call

- [`1de0c493350fa179cf2e37cfc19a062d6aca852a`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/1de0c493350fa179cf2e37cfc19a062d6aca852a) ([#256](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/256)): feat(android): add `manufacturerData` option

## 7.4.0

### Minor Changes

- [`ea415660204bc01eea67b502c1584886223bb948`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/ea415660204bc01eea67b502c1584886223bb948) ([#171](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/171)): feat(android): add `onConnectionStateChange` method to headless task

## 7.3.0

### Minor Changes

- [`4972c2f85d305836804eea23f2342e7bbd287aa5`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/4972c2f85d305836804eea23f2342e7bbd287aa5) ([#194](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/194)): feat(android): automatically apply certain permission elements in app manifest

- [`f65a481aeed8d8235f75cc381aea5ef65d5b8da3`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/f65a481aeed8d8235f75cc381aea5ef65d5b8da3) ([#193](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/193)): feat: implement `isAvailable` method

### Patch Changes

- [`e304408abd4dba89d111475794483bea2ab68c62`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/e304408abd4dba89d111475794483bea2ab68c62) ([#167](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/167)): fix(ios): reject plugin call if privacy descriptions are missing

## 7.2.1

### Patch Changes

- [`d827b67678b042f551b39a820bfd4d785f8f49bb`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/d827b67678b042f551b39a820bfd4d785f8f49bb) ([#155](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/155)): fix(android): `Context.startForegroundService() did not then call Service.startForeground()` error

- [`8ccb9d8429aded24b5df83cc1b9cc52c89106bab`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/8ccb9d8429aded24b5df83cc1b9cc52c89106bab) ([#162](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/162)): fix(android): create the notification channel if it does not exist

## 7.2.0

### Minor Changes

- [`ed5409bb636bd5fde9cd601546202a2c79385596`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/ed5409bb636bd5fde9cd601546202a2c79385596) ([#109](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/109)): feat: support peripheral role

## 7.1.0

### Minor Changes

- [`cb22e50c95adfedbd5b5891b58c3ca40c03a0560`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/cb22e50c95adfedbd5b5891b58c3ca40c03a0560) ([#85](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/85)): feat(android): add `autoConnect` option

### Patch Changes

- [`cb22e50c95adfedbd5b5891b58c3ca40c03a0560`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/cb22e50c95adfedbd5b5891b58c3ca40c03a0560) ([#85](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/85)): fix: `deviceId` in `deviceDisconnected` event was undefined

## 7.0.6

### Patch Changes

- [`002e1a739e77ad166bf7b35e0a1d75d0bc470bd0`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/002e1a739e77ad166bf7b35e0a1d75d0bc470bd0) ([#80](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/80)): fix(android): `startCharacteristicNotifications(...)` and `stopCharacteristicNotifications(...)` calls were resolved too early

- [`dde8eeae462ed32aa4577738b5919209ce873386`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/dde8eeae462ed32aa4577738b5919209ce873386): fix(android): add missing null check

- [`9992144e3596121b63467087261d5f973225e0c3`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/9992144e3596121b63467087261d5f973225e0c3): fix(android): `writeCharacteristic(...)` and `writeDescriptor(...)` calls were not resolved

- [`b931617713c99a4b1e580ed7d551af6e998a1055`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/b931617713c99a4b1e580ed7d551af6e998a1055) ([#81](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/81)): fix(ios): handle invalid UUIDs

## 7.0.5

### Patch Changes

- [`a6a52740acfbf438e965429772386ace6ceda714`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/a6a52740acfbf438e965429772386ace6ceda714): fix(android): `type` in `WriteCharacteristicOptions` was ignored

## 7.0.4

### Patch Changes

- [`7f16adf59c9d34b57b63cd9d87fa646796bc7794`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/7f16adf59c9d34b57b63cd9d87fa646796bc7794) ([#72](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/72)): fix(android): support older Android devices

## 7.0.3

### Patch Changes

- [`937c8628923097ceee3808790142d1e5b255f3d0`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/937c8628923097ceee3808790142d1e5b255f3d0): fix(android): remove error logs for non-configured headless task

- [`3bfb4cb48d98d7e07c8561cd9e591000df09830b`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/3bfb4cb48d98d7e07c8561cd9e591000df09830b): fix: request permissions options were ignored

## 7.0.2

### Patch Changes

- [`adc86aadec4661aef43a1a2dfed41690c6ad8d98`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/adc86aadec4661aef43a1a2dfed41690c6ad8d98): fix(android): create default notification channel if necessary

## 7.0.1

### Patch Changes

- [`9c89d10bccaf946a1a19e859e642c6c1d2eb09bf`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/9c89d10bccaf946a1a19e859e642c6c1d2eb09bf) ([#56](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/56)): fix: set correct target paths for SPM support

## 7.0.0

### Major Changes

- [`41f632a3dd08dd520724b0266971b63928f034f0`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/41f632a3dd08dd520724b0266971b63928f034f0) ([#53](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/53)): feat: update to Capacitor 7

### Minor Changes

- [`071c0357b8e944aa6487b963eea7ab325db88b95`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/071c0357b8e944aa6487b963eea7ab325db88b95) ([#49](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/49)): feat: add SPM support

## 6.2.0

### Minor Changes

- [`196eb92`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/196eb92e6a34cddc7b4d83f42a00f01d37c3a473): docs: update `LICENSE`

## 6.1.0

### Minor Changes

- [`d6d8397`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/d6d83973e0c177a87fb21f11a95be1b2b5b77c68) ([#6](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/6)): feat: add `type` property to `WriteCharacteristicOptions`

## 6.0.1

### Patch Changes

- [`d0bec32`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/d0bec32eb6f4df79b19937103aca7be2118cc657) ([#8](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/8)): fix(android): updat Gradle plugin to 8.2.1

* [`eb05515`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/eb055152cfe1d035bf4803092542dc6330bebb94) ([#7](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/7)): fix(android): update `compileSdkVersion` and `targetSdkVersion` to 34

All notable changes to this project will be documented in this file. See [commit-and-tag-version](https://github.com/absolute-version/commit-and-tag-version) for commit guidelines.
