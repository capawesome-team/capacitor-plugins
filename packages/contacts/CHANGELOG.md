# Changelog

## 9.0.0

### Major Changes

- [`414b492d83653d3fd614f9f66735f610b866edf5`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/414b492d83653d3fd614f9f66735f610b866edf5) ([#738](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/738)): feat!: update to Capacitor 9 (see `BREAKING.md`)

- [`8f3ce4941739700c984a941308a3ee8a710b95d4`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/8f3ce4941739700c984a941308a3ee8a710b95d4) ([#746](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/746)): refactor!: reject with `USER_CANCELED` when the user cancels the contact picker or a contact form (see `BREAKING.md`)

### Patch Changes

- [`109a2d2948eddf567d01472bf8cb84e83c16eff7`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/109a2d2948eddf567d01472bf8cb84e83c16eff7) ([#730](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/730)): refactor(android): ship the ProGuard rules with the plugin

- [`e185a3411b85a72f5aa1d3dbaf1804c8e5e44718`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/e185a3411b85a72f5aa1d3dbaf1804c8e5e44718) ([#756](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/756)): fix(ios): apply `groupIds` in `updateContactById(...)`

- [`13be6e91a27145d495ac1ac3284570e279bdc246`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/13be6e91a27145d495ac1ac3284570e279bdc246) ([#780](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/780)): refactor: use one message for each of the `UNAVAILABLE` and `UNIMPLEMENTED` errors

- [`109a2d2948eddf567d01472bf8cb84e83c16eff7`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/109a2d2948eddf567d01472bf8cb84e83c16eff7) ([#730](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/730)): chore: update the `LICENSE` file

## 8.2.1

### Patch Changes

- [`c5b010d971df920f7e8fdb9e4d94d3b2652c537c`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/c5b010d971df920f7e8fdb9e4d94d3b2652c537c) ([#640](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/640)): fix(android): return the contacts from `getContacts(...)` when `fields` does not include `id`

- [`4e388843eadc2c78cfe2e61bd4e26d3f775bc0da`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/4e388843eadc2c78cfe2e61bd4e26d3f775bc0da) ([#580](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/580)): fix(android): always filter by contact id in `getContactById(...)`

- [`75d03e25c54828f40afa7a70cb9863dcee4f8072`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/75d03e25c54828f40afa7a70cb9863dcee4f8072) ([#581](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/581)): fix(ios): persist the `type` and `label` of url addresses in `updateContactById(...)`

- [`75d03e25c54828f40afa7a70cb9863dcee4f8072`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/75d03e25c54828f40afa7a70cb9863dcee4f8072) ([#581](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/581)): fix(android): reject a malformed `emailAddresses`, `phoneNumbers`, `postalAddresses` or `urlAddresses` value instead of clearing the list

- [`4e388843eadc2c78cfe2e61bd4e26d3f775bc0da`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/4e388843eadc2c78cfe2e61bd4e26d3f775bc0da) ([#580](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/580)): fix(ios): resolve `pickContacts(...)` when the contact picker is cancelled and present the picker directly instead of inside a navigation controller

- [`75d03e25c54828f40afa7a70cb9863dcee4f8072`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/75d03e25c54828f40afa7a70cb9863dcee4f8072) ([#581](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/581)): fix(android): write the data rows in `updateContactById(...)` to a raw contact of the given contact instead of the raw contact with the same id

- [`75d03e25c54828f40afa7a70cb9863dcee4f8072`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/75d03e25c54828f40afa7a70cb9863dcee4f8072) ([#581](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/581)): fix(android): persist the `type` and `label` of url addresses in `updateContactById(...)`

- [`4e388843eadc2c78cfe2e61bd4e26d3f775bc0da`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/4e388843eadc2c78cfe2e61bd4e26d3f775bc0da) ([#580](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/580)): fix(android): add the missing website columns to the `urlAddresses` projection

## 8.2.0

### Minor Changes

- [`94431e9cb29206056b4e153a5163acee682cc28a`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/94431e9cb29206056b4e153a5163acee682cc28a) ([#606](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/606)): feat(android,ios): support the `multiple` option in `pickContacts(...)`

- [`94431e9cb29206056b4e153a5163acee682cc28a`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/94431e9cb29206056b4e153a5163acee682cc28a) ([#606](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/606)): feat(android): use the system contacts picker in `pickContacts(...)` on Android 17 and newer, which never requires the `READ_CONTACTS` permission

### Patch Changes

- [`94431e9cb29206056b4e153a5163acee682cc28a`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/94431e9cb29206056b4e153a5163acee682cc28a) ([#606](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/606)): fix(ios): resolve `pickContacts(...)` with an empty list when the picker is canceled

## 8.1.1

### Patch Changes

- [`d31e7c2b33eeabfaf0635b84b39d069c549bf50c`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/d31e7c2b33eeabfaf0635b84b39d069c549bf50c) ([#555](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/555)): fix(ios): remove the SPM test target that made the published package unresolvable by SwiftPM

## 8.1.0

### Minor Changes

- [`29b43a85ee59bde85ac3e06fa8eb886b86aa5ad3`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/29b43a85ee59bde85ac3e06fa8eb886b86aa5ad3) ([#523](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/523)): feat: add `property` option to `pickContacts(...)`

## 8.0.3

### Patch Changes

- [`ae6d88433783c1fdabce08a841078bd4420ea906`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/ae6d88433783c1fdabce08a841078bd4420ea906) ([#434](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/434)): chore: declare package license

- [`cc425a124a9ae2967f9e7a564f1fbfd450dd6464`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/cc425a124a9ae2967f9e7a564f1fbfd450dd6464) ([#455](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/455)): chore: replace LICENSE with the new End User License Agreement (EULA). See https://capawesome.io/legal/eula/ for the current version.

## 8.0.2

### Patch Changes

- [`16ccfce33a8b06f4181dcf863cf57f48eb018292`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/16ccfce33a8b06f4181dcf863cf57f48eb018292): fix(ios): set correct SPM product name in `Package.swift`

## 8.0.1

### Patch Changes

- [`ae03cf50eb66ad15f91d922443cfb4e9c071ed8f`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/ae03cf50eb66ad15f91d922443cfb4e9c071ed8f) ([#406](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/406)): fix(android): AGP 9.0 no longer supports `proguard-android.txt`

## 8.0.0

### Major Changes

- [`9b4b5a5f34bc17e87543f3ee24ec38c1a6df344d`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/9b4b5a5f34bc17e87543f3ee24ec38c1a6df344d) ([#353](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/353)): feat!: update to Capacitor 8 (see `BREAKING.md`)

- [`24f72ad12dcce983a1eaa3af3287bbf0d4c8c688`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/24f72ad12dcce983a1eaa3af3287bbf0d4c8c688) ([#323](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/323)): refactor!: set default value of `limit` in `GetContactsOptions` to 20

## 7.7.0

### Minor Changes

- [`73eb0bffde285e903b10f5f81b325071aaa5c688`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/73eb0bffde285e903b10f5f81b325071aaa5c688) ([#289](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/289)): feat: add `openSettings()` method

## 7.6.1

### Patch Changes

- [`e882655143d6eb07fb7b574622c448c0c51d2eda`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/e882655143d6eb07fb7b574622c448c0c51d2eda): fix(ios): do not allow editing when calling the `displayContactById` method

## 7.6.0

### Minor Changes

- [`d8c8c4cdca6b177615563d770feded3df762083a`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/d8c8c4cdca6b177615563d770feded3df762083a) ([#201](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/201)): feat: add `isAvailable()` method

### Patch Changes

- [`02c56dc5274498d028ab5e8340c4d990f4da026d`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/02c56dc5274498d028ab5e8340c4d990f4da026d) ([#199](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/199)): fix(android): some contact information was ignored on various devices when using the `displayCreateContact(...)` method

## 7.5.0

### Minor Changes

- [`4972c2f85d305836804eea23f2342e7bbd287aa5`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/4972c2f85d305836804eea23f2342e7bbd287aa5) ([#194](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/194)): feat(android): automatically apply certain permission elements in app manifest

- [`d936294b79e89cae942444794d96481a237db6c3`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/d936294b79e89cae942444794d96481a237db6c3) ([#179](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/179)): feat: add `label` and `type` properties to `UrlAddress`

### Patch Changes

- [`e304408abd4dba89d111475794483bea2ab68c62`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/e304408abd4dba89d111475794483bea2ab68c62) ([#167](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/167)): fix(ios): reject plugin call if privacy descriptions are missing

## 7.4.0

### Minor Changes

- [`eafaaf003a35bb7e8f603849f318448943172c6a`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/eafaaf003a35bb7e8f603849f318448943172c6a) ([#154](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/154)): feat: add `displayContactById` method

- [`9ccf024b344ad86309df69a8f144853de85bb7ca`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/9ccf024b344ad86309df69a8f144853de85bb7ca) ([#157](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/157)): feat: add `updateContactById` method

- [`66b1fec8b9ac85dfad1abfa0cbd98d77f5a089b5`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/66b1fec8b9ac85dfad1abfa0cbd98d77f5a089b5) ([#153](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/153)): feat: return contact id in `displayCreateContact`

- [`97cdca6999b56ff155a3ecbb183590559d7076a9`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/97cdca6999b56ff155a3ecbb183590559d7076a9) ([#147](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/147)): feat: support `pickContacts(...)` method on Android and iOS

- [`0b85186e3e3eeef98bb9858234729b66db220690`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/0b85186e3e3eeef98bb9858234729b66db220690) ([#146](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/146)): feat(android): add support for accounts

- [`c2c670bfe147087b3e61e03cae4be116023839c5`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/c2c670bfe147087b3e61e03cae4be116023839c5) ([#160](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/160)): feat: add `displayUpdateContactById` method

- [`628d4e7aeabf966f7d3fecfece7b878b0bebfb8d`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/628d4e7aeabf966f7d3fecfece7b878b0bebfb8d) ([#149](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/149)): feat: implement `countContacts` method

- [`d6256d790c5a78c5da486557380cf8e67051ba1c`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/d6256d790c5a78c5da486557380cf8e67051ba1c) ([#145](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/145)): feat(ios): support groups

- [`d9ceac9f52181a7a2102d662916bb0ae7283c4b7`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/d9ceac9f52181a7a2102d662916bb0ae7283c4b7) ([#152](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/152)): feat: add `limit` and `offset` options to `getContacts(...)`

## 7.3.0

### Minor Changes

- [`edfb205e04f57f5a76959e6ce46a515aa5ea8404`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/edfb205e04f57f5a76959e6ce46a515aa5ea8404) ([#121](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/121)): feat: add `birthday` property to `Contact`

## 7.2.1

### Patch Changes

- [`92f34d2b5db51571544f8c3a8b20169f98dfe90a`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/92f34d2b5db51571544f8c3a8b20169f98dfe90a): fix: throw error if `displayCreateContact(...)` is canceled

## 7.2.0

### Minor Changes

- [`d03690c844b942225bf4e8472c9f774ae3e50a63`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/d03690c844b942225bf4e8472c9f774ae3e50a63) ([#110](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/110)): feat: add `displayCreateContact(...)` method

## 7.1.0

### Minor Changes

- [`50c2176a1489736dd04776aa78ce57ec067d6398`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/50c2176a1489736dd04776aa78ce57ec067d6398) ([#99](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/99)): feat: add `fields` option

## 7.0.1

### Patch Changes

- [`d0f9edc89803f71635a113cfa306db99834b3410`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/d0f9edc89803f71635a113cfa306db99834b3410): fix(android): calls to the `createContact(...)` method were never resolved if no permission was granted

## 7.0.0

### Major Changes

- [`6bf9649f63280bb1a842f73f3e8c82b694443393`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/6bf9649f63280bb1a842f73f3e8c82b694443393) ([#68](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/68)): Initial release 🎉
