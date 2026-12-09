# Capacitor Home Indicator Plugin

Capacitor plugin to hide and show the iOS [home indicator](https://developer.apple.com/documentation/uikit/uiviewcontroller/prefershomeindicatorautohidden).

<div class="capawesome-z29o10a">
  <a href="https://capawesome.io/" target="_blank">
    <img alt="Try Capawesome Cloud free for 14 days — iOS builds without a Mac" src="https://capawesome.io/assets/banners/cloud-free-trial-capacitor-apps.png" />
  </a>
</div>

## Features

- 🫥 **Hide & show**: Hide and show the home indicator at runtime.
- 🔍 **State**: Read the current plugin-managed state.
- 🧩 **Zero-config**: No changes to your native project required.
- 🤝 **Compatibility**: Need to control the Android navigation bar? Use the [Navigation Bar](https://capawesome.io/docs/sdks/capacitor/navigation-bar/) plugin.
- 📦 **CocoaPods & SPM**: Supports CocoaPods and Swift Package Manager for iOS.
- 🔁 **Up-to-date**: Always supports the latest Capacitor version.

Missing a feature? Just [open an issue](https://github.com/capawesome-team/capacitor-plugins/issues) and we'll take a look!

## Use Cases

The Home Indicator plugin is typically used to reduce visual distraction in fullscreen experiences on iOS, for example:

- **Video players**: Hide the home indicator while a video is playing so it fades out when the screen is idle.
- **Games**: Keep the focus on the gameplay by letting the home indicator auto-hide.
- **Reading modes**: Provide a distraction-free reading experience for articles, books, or documents.
- **Kiosk-style apps**: Minimize on-screen system UI for apps running in a presentation or kiosk context.

## Compatibility

| Plugin Version | Capacitor Version | Status         |
| -------------- | ----------------- | -------------- |
| 0.2.x          | >=9.x.x           | Active support |
| 0.1.x          | 8.x.x             | Deprecated     |

## Installation

You can use our **AI-Assisted Setup** to install the plugin.
Paste the following prompt into your AI tool:

```
Install the `@capawesome/capacitor-home-indicator` plugin in this project, following https://capawesome.io/docs/sdks/capacitor/home-indicator.md. Use the plugin version that fits my Capacitor version. If you cannot run commands, read that page and give me the steps to do it myself.
```

If you prefer **Manual Setup**, install the plugin by running the following commands and follow the platform-specific instructions below:

```bash
npm install @capawesome/capacitor-home-indicator
npx cap sync
```

This plugin is only available on **iOS**. On Android and Web, all methods reject as unimplemented. To control the navigation bar on Android, use the [Navigation Bar](https://capawesome.io/docs/sdks/capacitor/navigation-bar/) plugin instead.

### iOS

No additional setup is required. The plugin injects the home indicator override into the Capacitor bridge view controller automatically, so you do not need to subclass `CAPBridgeViewController` or edit your `AppDelegate`.

## Configuration

No configuration required for this plugin.

## Usage

The following examples show how to hide and show the home indicator and check its current state.

### Hide and show the home indicator

Hide and show the home indicator at runtime. Note that calling `hide()` sets the home indicator to auto-hide: it only fades out while the screen is idle and reappears as soon as the user touches the screen. Only available on iOS:

```typescript
import { HomeIndicator } from '@capawesome/capacitor-home-indicator';

const hide = async () => {
  await HomeIndicator.hide();
};

const show = async () => {
  await HomeIndicator.show();
};
```

### Check the current state

Check whether the home indicator is currently set to be hidden. This reflects the plugin-managed state, not the actual visibility on screen. Only available on iOS:

```typescript
import { HomeIndicator } from '@capawesome/capacitor-home-indicator';

const isHidden = async () => {
  const { hidden } = await HomeIndicator.isHidden();
  return hidden;
};
```

## API

<docgen-index>

* [`hide()`](#hide)
* [`isHidden()`](#ishidden)
* [`show()`](#show)
* [Interfaces](#interfaces)

</docgen-index>

<docgen-api>
<!--Update the source file JSDoc comments and rerun docgen to update the docs below-->

### hide()

```typescript
hide() => Promise<void>
```

Hide the home indicator.

The home indicator auto-hides while the screen is idle and reappears
when the user touches the screen. The system does not allow permanently
removing the home indicator.

On a device without a home indicator, such as an iPhone with a Home
button, this method resolves without effect.

Only available on iOS.

**Since:** 0.1.0

--------------------


### isHidden()

```typescript
isHidden() => Promise<IsHiddenResult>
```

Check whether the home indicator is currently set to be hidden.

This reflects the plugin-managed state, not the actual visibility of the
home indicator on screen (which the system controls). The state is kept
in memory only and resets when the app is restarted.

Only available on iOS.

**Returns:** <code>Promise&lt;<a href="#ishiddenresult">IsHiddenResult</a>&gt;</code>

**Since:** 0.1.0

--------------------


### show()

```typescript
show() => Promise<void>
```

Show the home indicator.

On a device without a home indicator, such as an iPhone with a Home
button, this method resolves without effect.

Only available on iOS.

**Since:** 0.1.0

--------------------


### Interfaces


#### IsHiddenResult

| Prop         | Type                 | Description                                               | Since |
| ------------ | -------------------- | --------------------------------------------------------- | ----- |
| **`hidden`** | <code>boolean</code> | Whether the home indicator is currently set to be hidden. | 0.1.0 |

</docgen-api>

## Home Indicator Behavior

It is important to understand how the iOS home indicator behaves, as the operating system does not allow it to be permanently removed:

- **Auto-hide only**: Calling `hide()` sets the home indicator to auto-hide. The indicator only fades out while the screen is idle.
- **Reappears on touch**: As soon as the user touches the screen, the home indicator reappears. It fades out again once the screen becomes idle. This is a system behavior enforced by iOS and cannot be changed.
- **In-memory state**: The state managed by this plugin is kept in memory only. It resets to shown when the app is restarted, so call `hide()` again after your app relaunches if needed.

## FAQ

### How is this plugin different from other similar plugins?

It focuses on doing one thing well: hiding and showing the iOS home indicator at runtime with zero native setup, injecting the override into the Capacitor bridge view controller automatically so you never subclass `CAPBridgeViewController` or edit your `AppDelegate`. The API is fully typed, ships for both CocoaPods and Swift Package Manager, and is kept current with the latest Capacitor and iOS releases. If all you need is to toggle the home indicator, this is a focused, drop-in solution.

### Why is the home indicator still visible after calling the hide method?

Calling `hide()` only sets the home indicator to auto-hide. The indicator fades out while the screen is idle and reappears as soon as the user touches the screen. This is a system behavior enforced by iOS and cannot be changed, since the operating system does not allow the home indicator to be permanently removed.

### Does this plugin work on Android or the Web?

No, the plugin is only available on iOS. On Android and Web, all methods reject as unimplemented. If you want to control the navigation bar on Android, use the [Navigation Bar](https://capawesome.io/docs/sdks/capacitor/navigation-bar/) plugin instead.

### Do I need to modify my native iOS project?

No, the plugin injects the home indicator override into the Capacitor bridge view controller automatically. You do not need to subclass `CAPBridgeViewController` or edit your `AppDelegate`.

### Is the hidden state persisted across app restarts?

No, the state managed by the plugin is kept in memory only and resets to shown when the app is restarted. If your app should always hide the home indicator, call `hide()` again after your app relaunches.

### Can I use this plugin with Ionic, React, Vue or Angular?

Yes, the plugin is framework-agnostic. It works in any Capacitor app regardless of the web framework, including Ionic with Angular, React, or Vue, as well as plain JavaScript projects.

## Related Plugins

- [Android Edge-to-Edge Support](https://capawesome.io/docs/sdks/capacitor/android-edge-to-edge-support/): Support edge-to-edge display on Android with features like setting the status bar and navigation bar color.
- [Navigation Bar](https://capawesome.io/docs/sdks/capacitor/navigation-bar/): Set the background color and button style of the Android navigation bar.
- [Screen Orientation](https://capawesome.io/docs/sdks/capacitor/screen-orientation/): Lock and unlock the screen orientation.

## Newsletter

Stay up to date with the latest news and updates about the Capawesome, Capacitor, and Ionic ecosystem by subscribing to our [Capawesome Newsletter](https://cloud.capawesome.io/newsletter/).

## Changelog

See [CHANGELOG.md](https://github.com/capawesome-team/capacitor-plugins/blob/main/packages/home-indicator/CHANGELOG.md).

## License

See [LICENSE](https://github.com/capawesome-team/capacitor-plugins/blob/main/packages/home-indicator/LICENSE).
