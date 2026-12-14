# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 9.x.x](#version-9xx)
- [Version 8.x.x](#version-8xx)

## Version 9.x.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### Canceled picker

The `pickContact(...)` and `pickContacts(...)` methods now reject with the `USER_CANCELED` error code when the user cancels the picker. Before, they resolved with an empty list. On the Web, an empty selection counts as canceled. The `displayCreateContact(...)` and `displayUpdateContactById(...)` methods reject with the same error code and the message `The user canceled the operation.` when the user cancels the modal. Before, the messages were `displayCreateContact canceled.` and `displayUpdateContactById canceled.`.

```ts
import { Contacts, ErrorCode } from '@capawesome-team/capacitor-contacts';

try {
  const { contacts } = await Contacts.pickContacts();
} catch (error) {
  if (error.code === ErrorCode.UserCanceled) {
    // The user closed the picker.
  }
}
```

## Version 8.x.x

### Capacitor 8

This plugin now supports **Capacitor 8**. The minimum Android SDK version is **24** and the iOS deployment target is **15.0**. Ensure your project meets these requirements before upgrading.

### `GetContactsOptions` interface

The `limit` property is now by default set to `20`.

### `UpdateContactByIdOptions` interface

The `updateContactById` method now supports **partial updates**. Missing properties are preserved, while properties set to `null` or `[]` are deleted.

**Migration:** If you relied on missing properties being deleted, explicitly set them to `null` instead.
