# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the different releases.

## Versions

- [Version 0.3.x](#version-03x)
- [Version 0.2.x](#version-02x)

## Version 0.3.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

## Version 0.2.x

### `showActions(...)` method

The `canceled` property has been removed from the result. If the user selects a button with the `ActionSheetButtonStyle.Cancel` style or dismisses the action sheet, the promise is now rejected with the `CANCELED` error code instead:

```typescript
// Before
const { index, canceled } = await ActionSheet.showActions({ options });
if (canceled) {
  console.log('The user canceled the action sheet.');
}

// After
try {
  const { index } = await ActionSheet.showActions({ options });
} catch (error) {
  if (error.code === ErrorCode.Canceled) {
    console.log('The user canceled the action sheet.');
  }
}
```
