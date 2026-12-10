# Capacitor Haptics Plugin

Capacitor plugin to provide haptic feedback such as impacts, notifications, vibrations and custom haptic patterns.

<div class="capawesome-z29o10a">
  <a href="https://capawesome.io/" target="_blank">
    <img alt="Ship a fix in one command with Capawesome Cloud Live Updates, no store review" src="https://capawesome.io/assets/banners/cloud-ship-a-fix-in-one-command.png" />
  </a>
</div>

## Features

- 💥 **Impact**: Trigger impact haptic feedback with five different styles, including the modern `Rigid` and `Soft` styles.
- 🔔 **Notification**: Trigger notification haptic feedback for success, warning and error events.
- 🎯 **Selection**: Trigger selection haptic feedback for picker-style interactions.
- 🎼 **Custom patterns**: Play custom haptic patterns with per-event intensity and sharpness (Core Haptics on iOS, vibration effects on Android).
- 🤖 **Android haptics**: Perform semantic Android haptic feedback effects that respect the user's haptic feedback settings.
- 📳 **Vibrate**: Vibrate the device with a custom duration.
- 🔎 **Availability check**: Check if haptic feedback is available on the device.
- 🌐 **Web support**: Best-effort support for the Web using the Vibration API.
- 🤝 **Compatibility**: Works alongside the [Shake](https://capawesome.io/docs/sdks/capacitor/shake/), [Silent Mode](https://capawesome.io/docs/sdks/capacitor/silent-mode/) and [Volume](https://capawesome.io/docs/sdks/capacitor/volume/) plugins.
- 📦 **CocoaPods & SPM**: Supports CocoaPods and Swift Package Manager for iOS.
- 🔁 **Up-to-date**: Always supports the latest Capacitor version.

Missing a feature? Just [open an issue](https://github.com/capawesome-team/capacitor-plugins/issues) and we'll take a look!

## Use Cases

The Haptics plugin is typically used to make an app feel more responsive and tactile, for example:

- **Button and gesture feedback**: Trigger impact feedback when user interface elements collide or a drag operation snaps into place.
- **Success and error feedback**: Use notification haptics to communicate that a task has succeeded, failed, or produced a warning.
- **Pickers and selection controls**: Give subtle selection feedback while the user scrolls through a picker.
- **Games and rich interactions**: Play custom haptic patterns with per-event intensity and sharpness for immersive experiences.
- **Alerts**: Vibrate the device with a custom duration to get the user's attention.

## Compatibility

| Plugin Version | Capacitor Version | Status         |
| -------------- | ----------------- | -------------- |
| 0.3.x          | >=9.x.x           | Active support |
| 0.2.x          | 8.x.x             | Deprecated     |
| 0.1.x          | 8.x.x             | Deprecated     |

## Installation

You can use our **AI-Assisted Setup** to install the plugin.
Paste the following prompt into your AI tool:

```
Install the `@capawesome/capacitor-haptics` plugin in this project, following https://capawesome.io/docs/sdks/capacitor/haptics.md. Use the plugin version that fits my Capacitor version. If you cannot run commands, read that page and give me the steps to do it myself.
```

If you prefer **Manual Setup**, install the plugin by running the following commands and follow the platform-specific instructions below:

```bash
npm install @capawesome/capacitor-haptics
npx cap sync
```

### Android

This plugin already declares the `android.permission.VIBRATE` permission in its manifest, so no additional configuration is required.

### iOS

No additional configuration is required for this plugin.

## Configuration

No configuration required for this plugin.

## Usage

The following examples show how to check if haptic feedback is available, trigger impact and notification feedback, give selection feedback, play a custom haptic pattern, perform an Android haptic effect, and vibrate the device.

### Check if haptic feedback is available

Check whether the device supports haptic feedback before using the other methods. On a device without haptic feedback, they reject with `UNAVAILABLE`:

```typescript
import { Haptics, ImpactStyle } from '@capawesome/capacitor-haptics';

const impactIfAvailable = async () => {
  const { isAvailable } = await Haptics.isAvailable();
  if (!isAvailable) {
    return;
  }
  await Haptics.impact({ style: ImpactStyle.Medium });
};
```

The following examples leave out this check to keep them short.

### Trigger impact feedback

Simulate a physical impact, for example when user interface elements collide or a drag operation snaps into place. Five different styles are available, including the modern `Rigid` and `Soft` styles:

```typescript
import { Haptics, ImpactStyle } from '@capawesome/capacitor-haptics';

const impact = async () => {
  await Haptics.impact({ style: ImpactStyle.Medium });
};
```

### Trigger notification feedback

Communicate that a task or action has succeeded, failed, or produced a warning:

```typescript
import { Haptics, NotificationType } from '@capawesome/capacitor-haptics';

const notification = async () => {
  await Haptics.notification({ type: NotificationType.Success });
};
```

### Give selection feedback

Give subtle feedback during picker-style interactions. Call `selectionStart()` when the interaction begins, `selectionChanged()` whenever the selection changes, and `selectionEnd()` when the interaction finishes:

```typescript
import { Haptics } from '@capawesome/capacitor-haptics';

const selection = async () => {
  await Haptics.selectionStart();
  await Haptics.selectionChanged();
  await Haptics.selectionEnd();
};
```

### Play a custom haptic pattern

Play a custom pattern composed of individual haptic events with per-event intensity and sharpness. On iOS, the pattern is played using Core Haptics; on Android, it is approximated using vibration effects:

```typescript
import { Haptics } from '@capawesome/capacitor-haptics';

const playPattern = async () => {
  await Haptics.playPattern({
    events: [
      { time: 0, intensity: 1, sharpness: 0.8 },
      { time: 200, intensity: 0.6, sharpness: 0.4 },
      { time: 400, intensity: 0.8, duration: 500 },
    ],
  });
};
```

On iOS, parameter curves change the intensity or sharpness of the whole pattern over time, for example to ramp up a continuous event before a final tap:

```typescript
import { HapticParameter, Haptics } from '@capawesome/capacitor-haptics';

const playRampUp = async () => {
  await Haptics.playPattern({
    events: [
      { time: 0, intensity: 1, sharpness: 0.3, duration: 1000 },
      { time: 1000, intensity: 1, sharpness: 0.9 },
    ],
    parameterCurves: [
      {
        parameter: HapticParameter.Intensity,
        controlPoints: [
          { time: 0, value: 0.1 },
          { time: 1000, value: 1 },
        ],
      },
    ],
  });
};
```

### Play an Android composition

Play a composition of haptic primitives, for example the double click that Android uses for toggles. Only available on Android 12+:

```typescript
import {
  AndroidHapticPrimitiveType,
  Haptics,
} from '@capawesome/capacitor-haptics';

const playToggleOn = async () => {
  await Haptics.playAndroidComposition({
    primitives: [
      { type: AndroidHapticPrimitiveType.Tick, scale: 0.5 },
      { type: AndroidHapticPrimitiveType.Click, delay: 50 },
    ],
  });
};
```

### Perform an Android haptic effect

Perform a semantic Android haptic feedback effect that respects the user's haptic feedback settings. Only available on Android:

```typescript
import { AndroidHapticFeedbackType, Haptics } from '@capawesome/capacitor-haptics';

const performAndroidHapticFeedback = async () => {
  await Haptics.performAndroidHapticFeedback({ type: AndroidHapticFeedbackType.Confirm });
};
```

### Vibrate the device

Vibrate the device. The `duration` option is only available on Android and Web:

```typescript
import { Haptics } from '@capawesome/capacitor-haptics';

const vibrate = async () => {
  await Haptics.vibrate({ duration: 500 });
};
```

## API

<docgen-index>

* [`impact(...)`](#impact)
* [`isAvailable()`](#isavailable)
* [`notification(...)`](#notification)
* [`performAndroidHapticFeedback(...)`](#performandroidhapticfeedback)
* [`playAndroidComposition(...)`](#playandroidcomposition)
* [`playPattern(...)`](#playpattern)
* [`selectionChanged()`](#selectionchanged)
* [`selectionEnd()`](#selectionend)
* [`selectionStart()`](#selectionstart)
* [`vibrate(...)`](#vibrate)
* [Interfaces](#interfaces)
* [Enums](#enums)

</docgen-index>

<docgen-api>
<!--Update the source file JSDoc comments and rerun docgen to update the docs below-->

### impact(...)

```typescript
impact(options?: ImpactOptions | undefined) => Promise<void>
```

Trigger an impact haptic feedback.

Use this to simulate a physical impact, for example when user
interface elements collide or a drag operation snaps into place.

On Android, the impact style is mapped to a best-effort vibration effect.

On a device without haptic feedback, this method rejects with
`UNAVAILABLE`. Use `isAvailable()` to check for it.

| Param         | Type                                                    |
| ------------- | ------------------------------------------------------- |
| **`options`** | <code><a href="#impactoptions">ImpactOptions</a></code> |

**Since:** 0.1.0

--------------------


### isAvailable()

```typescript
isAvailable() => Promise<IsAvailableResult>
```

Check if haptic feedback is available on the device.

On Android, this checks whether the device has a vibrator.
On iOS, this checks whether the device supports haptic event playback.
On the web, this checks whether the Vibration API is supported.

**Returns:** <code>Promise&lt;<a href="#isavailableresult">IsAvailableResult</a>&gt;</code>

**Since:** 0.1.0

--------------------


### notification(...)

```typescript
notification(options?: NotificationOptions | undefined) => Promise<void>
```

Trigger a notification haptic feedback.

Use this to communicate that a task or action has succeeded, failed,
or produced a warning.

On Android, the notification type is mapped to a best-effort vibration
effect.

On a device without haptic feedback, this method rejects with
`UNAVAILABLE`. Use `isAvailable()` to check for it.

| Param         | Type                                                                |
| ------------- | ------------------------------------------------------------------- |
| **`options`** | <code><a href="#notificationoptions">NotificationOptions</a></code> |

**Since:** 0.1.0

--------------------


### performAndroidHapticFeedback(...)

```typescript
performAndroidHapticFeedback(options: PerformAndroidHapticFeedbackOptions) => Promise<void>
```

Perform a predefined Android haptic feedback effect.

In contrast to the other methods, this method does not use the vibrator
but the semantic haptic feedback constants of the Android view system.
This respects the user's haptic feedback settings.

On a device without haptic feedback, this method rejects with
`UNAVAILABLE`. Use `isAvailable()` to check for it.

Only available on Android.

| Param         | Type                                                                                                |
| ------------- | --------------------------------------------------------------------------------------------------- |
| **`options`** | <code><a href="#performandroidhapticfeedbackoptions">PerformAndroidHapticFeedbackOptions</a></code> |

**Since:** 0.1.0

--------------------


### playAndroidComposition(...)

```typescript
playAndroidComposition(options: PlayAndroidCompositionOptions) => Promise<void>
```

Play a composition of haptic primitives.

In contrast to `playPattern(...)`, this method maps directly to the
composition primitives of the Android vibrator system, for example to
build the direction-aware double click that Android uses for toggles.
The composition respects the system touch feedback setting on
Android 13+.

A primitive the device does not support is played as `Click`.

On a device without haptic feedback, this method rejects with
`UNAVAILABLE`. Use `isAvailable()` to check for it.

Only available on Android 12+. This requires a device with haptic
primitive support. Otherwise, the call rejects as unavailable.

| Param         | Type                                                                                    |
| ------------- | --------------------------------------------------------------------------------------- |
| **`options`** | <code><a href="#playandroidcompositionoptions">PlayAndroidCompositionOptions</a></code> |

**Since:** 0.2.0

--------------------


### playPattern(...)

```typescript
playPattern(options: PlayPatternOptions) => Promise<void>
```

Play a custom haptic pattern composed of individual haptic events.

On iOS, the pattern is played using Core Haptics with full support for
intensity and sharpness.

On Android, the pattern is played using vibration effects. Intensity is
only respected on devices with amplitude control. On Android 12+, a
pattern of transient events only is played as a composition of click
primitives. On Android 13+, the pattern respects the system touch
feedback setting.

On the web, the pattern is approximated using the Vibration API.

On a device without haptic feedback, this method rejects with
`UNAVAILABLE`. Use `isAvailable()` to check for it.

| Param         | Type                                                              |
| ------------- | ----------------------------------------------------------------- |
| **`options`** | <code><a href="#playpatternoptions">PlayPatternOptions</a></code> |

**Since:** 0.1.0

--------------------


### selectionChanged()

```typescript
selectionChanged() => Promise<void>
```

Trigger a selection changed haptic feedback.

Call this method after `selectionStart()` whenever the selection changes.

On the web, this method does nothing.

On a device without haptic feedback, this method rejects with
`UNAVAILABLE`. Use `isAvailable()` to check for it.

**Since:** 0.1.0

--------------------


### selectionEnd()

```typescript
selectionEnd() => Promise<void>
```

End a selection session.

Call this method when the user finishes a selection interaction.

On Android and the web, this method does nothing.

On a device without haptic feedback, this method rejects with
`UNAVAILABLE`. Use `isAvailable()` to check for it.

**Since:** 0.1.0

--------------------


### selectionStart()

```typescript
selectionStart() => Promise<void>
```

Start a selection session.

Call this method when the user starts a selection interaction, for
example when a picker starts scrolling. It prepares the haptic hardware
to reduce the latency of subsequent `selectionChanged()` calls.

On Android and the web, this method does nothing.

On a device without haptic feedback, this method rejects with
`UNAVAILABLE`. Use `isAvailable()` to check for it.

**Since:** 0.1.0

--------------------


### vibrate(...)

```typescript
vibrate(options?: VibrateOptions | undefined) => Promise<void>
```

Vibrate the device.

On a device without haptic feedback, this method rejects with
`UNAVAILABLE`. Use `isAvailable()` to check for it.

| Param         | Type                                                      |
| ------------- | --------------------------------------------------------- |
| **`options`** | <code><a href="#vibrateoptions">VibrateOptions</a></code> |

**Since:** 0.1.0

--------------------


### Interfaces


#### ImpactOptions

| Prop        | Type                                                | Description              | Default                         | Since |
| ----------- | --------------------------------------------------- | ------------------------ | ------------------------------- | ----- |
| **`style`** | <code><a href="#impactstyle">ImpactStyle</a></code> | The style of the impact. | <code>ImpactStyle.Medium</code> | 0.1.0 |


#### IsAvailableResult

| Prop              | Type                 | Description                                                | Since |
| ----------------- | -------------------- | ---------------------------------------------------------- | ----- |
| **`isAvailable`** | <code>boolean</code> | Whether or not haptic feedback is available on the device. | 0.3.0 |
| **`available`**   | <code>boolean</code> | Deprecated alias for `isAvailable`.                        | 0.1.0 |


#### NotificationOptions

| Prop       | Type                                                          | Description                   | Default                               | Since |
| ---------- | ------------------------------------------------------------- | ----------------------------- | ------------------------------------- | ----- |
| **`type`** | <code><a href="#notificationtype">NotificationType</a></code> | The type of the notification. | <code>NotificationType.Success</code> | 0.1.0 |


#### PerformAndroidHapticFeedbackOptions

| Prop       | Type                                                                            | Description                                    | Since |
| ---------- | ------------------------------------------------------------------------------- | ---------------------------------------------- | ----- |
| **`type`** | <code><a href="#androidhapticfeedbacktype">AndroidHapticFeedbackType</a></code> | The Android haptic feedback effect to perform. | 0.1.0 |


#### PlayAndroidCompositionOptions

| Prop             | Type                                  | Description                                                     | Since |
| ---------------- | ------------------------------------- | --------------------------------------------------------------- | ----- |
| **`primitives`** | <code>AndroidHapticPrimitive[]</code> | The primitives that make up the composition, in playback order. | 0.2.0 |


#### AndroidHapticPrimitive

| Prop        | Type                                                                              | Description                                                                                                                                    | Default        | Since |
| ----------- | --------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------- | -------------- | ----- |
| **`delay`** | <code>number</code>                                                               | The time to wait before playing this primitive, in milliseconds. The delay starts when the previous primitive of the composition has finished. | <code>0</code> | 0.2.0 |
| **`scale`** | <code>number</code>                                                               | The scale of the primitive as a value between `0` and `1`.                                                                                     | <code>1</code> | 0.2.0 |
| **`type`**  | <code><a href="#androidhapticprimitivetype">AndroidHapticPrimitiveType</a></code> | The type of the primitive.                                                                                                                     |                | 0.2.0 |


#### PlayPatternOptions

| Prop                  | Type                                | Description                                                                                                                       | Since |
| --------------------- | ----------------------------------- | --------------------------------------------------------------------------------------------------------------------------------- | ----- |
| **`events`**          | <code>HapticEvent[]</code>          | The haptic events that make up the pattern.                                                                                       | 0.1.0 |
| **`parameterCurves`** | <code>HapticParameterCurve[]</code> | The curves that change a parameter of the whole pattern over time, for example an intensity that ramps up. Only available on iOS. | 0.2.0 |


#### HapticEvent

| Prop            | Type                | Description                                                                                                                                                                                             | Default          | Since |
| --------------- | ------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ---------------- | ----- |
| **`duration`**  | <code>number</code> | The duration of the event in milliseconds. If omitted, the event is a transient tap.                                                                                                                    |                  | 0.1.0 |
| **`intensity`** | <code>number</code> | The intensity of the event as a value between `0` and `1`. On Android, the intensity is only respected on devices with amplitude control.                                                               |                  | 0.1.0 |
| **`sharpness`** | <code>number</code> | The sharpness of the event as a value between `0` and `1`. A lower value results in a rounder, softer feedback while a higher value results in a crisper, more precise feedback. Only available on iOS. | <code>0.5</code> | 0.1.0 |
| **`time`**      | <code>number</code> | The relative time at which the event occurs, in milliseconds.                                                                                                                                           |                  | 0.1.0 |


#### HapticParameterCurve

| Prop                | Type                                                        | Description                                                                                                         | Since |
| ------------------- | ----------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------- | ----- |
| **`controlPoints`** | <code>HapticParameterCurveControlPoint[]</code>             | The control points of the curve, at most 16. The value is interpolated linearly between consecutive control points. | 0.2.0 |
| **`parameter`**     | <code><a href="#hapticparameter">HapticParameter</a></code> | The parameter the curve controls.                                                                                   | 0.2.0 |


#### HapticParameterCurveControlPoint

| Prop        | Type                | Description                                                                          | Since |
| ----------- | ------------------- | ------------------------------------------------------------------------------------ | ----- |
| **`time`**  | <code>number</code> | The time of the control point relative to the start of the pattern, in milliseconds. | 0.2.0 |
| **`value`** | <code>number</code> | The value of the parameter at this control point.                                    | 0.2.0 |


#### VibrateOptions

| Prop           | Type                | Description                                                                       | Default          | Since |
| -------------- | ------------------- | --------------------------------------------------------------------------------- | ---------------- | ----- |
| **`duration`** | <code>number</code> | The duration of the vibration in milliseconds. Only available on Android and Web. | <code>300</code> | 0.1.0 |


### Enums


#### ImpactStyle

| Members      | Value                 | Description                                                     | Since |
| ------------ | --------------------- | --------------------------------------------------------------- | ----- |
| **`Heavy`**  | <code>'HEAVY'</code>  | A collision between large, heavy user interface elements.       | 0.1.0 |
| **`Light`**  | <code>'LIGHT'</code>  | A collision between small, light user interface elements.       | 0.1.0 |
| **`Medium`** | <code>'MEDIUM'</code> | A collision between moderately sized user interface elements.   | 0.1.0 |
| **`Rigid`**  | <code>'RIGID'</code>  | A collision between hard or inflexible user interface elements. | 0.1.0 |
| **`Soft`**   | <code>'SOFT'</code>   | A collision between soft or flexible user interface elements.   | 0.1.0 |


#### NotificationType

| Members       | Value                  | Description                                  | Since |
| ------------- | ---------------------- | -------------------------------------------- | ----- |
| **`Error`**   | <code>'ERROR'</code>   | A task or action has failed.                 | 0.1.0 |
| **`Success`** | <code>'SUCCESS'</code> | A task or action has completed successfully. | 0.1.0 |
| **`Warning`** | <code>'WARNING'</code> | A task or action has produced a warning.     | 0.1.0 |


#### AndroidHapticFeedbackType

| Members            | Value                        | Description                                                                                                               | Since |
| ------------------ | ---------------------------- | ------------------------------------------------------------------------------------------------------------------------- | ----- |
| **`ClockTick`**    | <code>'CLOCK_TICK'</code>    | The user has pressed either an hour or minute tick of a clock.                                                            | 0.1.0 |
| **`Confirm`**      | <code>'CONFIRM'</code>       | The confirmation of a user's action. On Android 10 and older, `ContextClick` is performed instead.                        | 0.1.0 |
| **`ContextClick`** | <code>'CONTEXT_CLICK'</code> | The user has performed a context click on an object.                                                                      | 0.1.0 |
| **`KeyboardTap`**  | <code>'KEYBOARD_TAP'</code>  | The user has pressed a virtual or software keyboard key.                                                                  | 0.1.0 |
| **`LongPress`**    | <code>'LONG_PRESS'</code>    | The user has performed a long press on an object.                                                                         | 0.1.0 |
| **`Reject`**       | <code>'REJECT'</code>        | The rejection or failure of a user's action. On Android 10 and older, `LongPress` is performed instead.                   | 0.1.0 |
| **`ToggleOff`**    | <code>'TOGGLE_OFF'</code>    | The user has toggled a switch or button into the off position. On Android 13 and older, `ClockTick` is performed instead. | 0.1.0 |
| **`ToggleOn`**     | <code>'TOGGLE_ON'</code>     | The user has toggled a switch or button into the on position. On Android 13 and older, `ClockTick` is performed instead.  | 0.1.0 |
| **`VirtualKey`**   | <code>'VIRTUAL_KEY'</code>   | The user has pressed on a virtual on-screen key.                                                                          | 0.1.0 |


#### AndroidHapticPrimitiveType

| Members         | Value                     | Description                                               | Since |
| --------------- | ------------------------- | --------------------------------------------------------- | ----- |
| **`Click`**     | <code>'CLICK'</code>      | A sharp, crisp click.                                     | 0.2.0 |
| **`LowTick`**   | <code>'LOW_TICK'</code>   | A very short, low frequency tick.                         | 0.2.0 |
| **`QuickFall`** | <code>'QUICK_FALL'</code> | A quick downwards movement with gravity.                  | 0.2.0 |
| **`QuickRise`** | <code>'QUICK_RISE'</code> | A quick upwards movement against gravity.                 | 0.2.0 |
| **`SlowRise`**  | <code>'SLOW_RISE'</code>  | A slow upwards movement against gravity.                  | 0.2.0 |
| **`Spin`**      | <code>'SPIN'</code>       | A spinning momentum.                                      | 0.2.0 |
| **`Thud`**      | <code>'THUD'</code>       | A downwards movement with gravity, ending in a collision. | 0.2.0 |
| **`Tick`**      | <code>'TICK'</code>       | A very short, light and crisp tick.                       | 0.2.0 |


#### HapticParameter

| Members         | Value                    | Description                                                                          | Since |
| --------------- | ------------------------ | ------------------------------------------------------------------------------------ | ----- |
| **`Intensity`** | <code>'INTENSITY'</code> | Multiplies the intensity of every event. Control point values range from `0` to `1`. | 0.2.0 |
| **`Sharpness`** | <code>'SHARPNESS'</code> | Offsets the sharpness of every event. Control point values range from `-1` to `1`.   | 0.2.0 |

</docgen-api>

## Migrating from `@capacitor/haptics`

This plugin is a drop-in replacement for the official `@capacitor/haptics` plugin with a few differences:

| `@capacitor/haptics`                             | Haptics                                                       |
| ------------------------------------------------ | ------------------------------------------------------------- |
| `impact()` (defaults to `ImpactStyle.Heavy`)     | `impact()` (defaults to `ImpactStyle.Medium`)                 |
| `impact({ style })` (`Heavy`, `Medium`, `Light`) | `impact({ style })` (plus the new `Rigid` and `Soft` styles)  |
| `notification({ type })`                         | `notification({ type })`                                      |
| `vibrate({ duration })`                          | `vibrate({ duration })`                                       |
| `selectionStart()`                               | `selectionStart()`                                            |
| `selectionChanged()`                             | `selectionChanged()`                                          |
| `selectionEnd()`                                 | `selectionEnd()`                                              |
| —                                                | `isAvailable()`                                               |
| —                                                | `performAndroidHapticFeedback({ type })`                              |
| —                                                | `playPattern({ events })`                                     |
| Resolves on an Android or iOS device without haptic feedback | Rejects with `UNAVAILABLE` on a device without haptic feedback |

**Attention**: The default impact style changed from `ImpactStyle.Heavy` to `ImpactStyle.Medium`. If you rely on the old default, pass `ImpactStyle.Heavy` explicitly.

**Attention**: On a device without haptic feedback, the methods reject with `UNAVAILABLE` instead of resolving. Call `isAvailable()` first or catch the error.

## Platform behavior

The haptic capabilities of the platforms differ. This plugin maps every method to the best available platform API:

| Method                   | Android                                     | iOS                                        | Web                       |
| ------------------------ | ------------------------------------------- | ------------------------------------------ | ------------------------- |
| `impact(...)`            | Predefined or tuned vibration effects       | `UIImpactFeedbackGenerator` (all 5 styles) | Vibration API             |
| `notification(...)`      | Tuned vibration waveforms                   | `UINotificationFeedbackGenerator`          | Vibration API             |
| `selection*()`           | Tick vibration effect                       | `UISelectionFeedbackGenerator`             | No effect (rejects without the Vibration API) |
| `vibrate(...)`           | Vibrator with custom duration               | System vibration (fixed duration)          | Vibration API             |
| `performAndroidHapticFeedback(...)` | Haptic feedback constants (no vibrator)  | Not available                              | Not available             |
| `playAndroidComposition(...)` | Composition of haptic primitives | Not available | Not available |
| `playPattern(...)`       | Vibration effects (composition or waveform) | Core Haptics (intensity, sharpness and parameter curves) | Vibration API |

Custom haptic patterns are strongest on iOS, where Core Haptics supports per-event intensity and sharpness. On Android, patterns are approximated using vibration effect primitives (Android 12+ with supported hardware) or amplitude-controlled waveforms. On the web, patterns are approximated using the Vibration API, which only supports on/off timings.

## FAQ

### How is this plugin different from other similar plugins?

It covers the full range of haptic feedback through one fully typed API: impacts with five styles including the modern Rigid and Soft, notification and selection feedback, custom patterns with per-event intensity and sharpness via Core Haptics on iOS, semantic Android effects that respect the user's system settings, and an availability check — consistently across Android, iOS, and best-effort Web. It is actively maintained against the latest Capacitor and OS versions. If you only need a simple vibration, a minimal setup is fine; if you want rich, platform-aware haptics, this plugin is designed for exactly that.

### How is this plugin different from the official Capacitor Haptics plugin?

This plugin is a drop-in replacement for the official `@capacitor/haptics` plugin with additional features: an `isAvailable()` method, semantic Android haptic effects via `performAndroidHapticFeedback(...)`, custom haptic patterns via `playPattern(...)`, and the modern `Rigid` and `Soft` impact styles. Note that the default impact style is `ImpactStyle.Medium` instead of `ImpactStyle.Heavy`, see [Migrating from `@capacitor/haptics`](#migrating-from-capacitorhaptics).

### Do I need to configure any permissions?

No, the plugin already declares the `android.permission.VIBRATE` permission in its own manifest, so no additional configuration is required on Android. On iOS and Web, no configuration is required either.

### Why don't I feel any haptic feedback on my device?

First, use the `isAvailable()` method to check whether haptic feedback is available: on Android it checks whether the device has a vibrator, on iOS whether the device supports haptic event playback, and on the web whether the Vibration API is supported. Also keep in mind that on Android, the intensity of haptic events is only respected on devices with amplitude control, and that `performAndroidHapticFeedback(...)` respects the user's haptic feedback settings.

### Are custom haptic patterns supported on all platforms?

Custom patterns are strongest on iOS, where Core Haptics supports per-event intensity and sharpness. Like every method, `playPattern(...)` rejects with `UNAVAILABLE` on a device without haptic feedback. On Android, patterns are approximated using vibration effect primitives or amplitude-controlled waveforms. On the web, patterns are approximated using the Vibration API, which only supports on/off timings.

### What is the difference between `vibrate` and `playPattern`?

The `vibrate(...)` method triggers a single vibration with a custom duration, whereby the duration is only respected on Android and Web (on iOS, a system vibration with a fixed duration is played). The `playPattern(...)` method plays a sequence of individual haptic events, each with its own time, intensity, sharpness, and duration.

### Can I use this plugin with Ionic, React, Vue or Angular?

Yes, the plugin is framework-agnostic. It works in any Capacitor app regardless of the web framework, including Ionic with Angular, React, or Vue, as well as plain JavaScript projects.

## Related Plugins

- [Shake](https://capawesome.io/docs/sdks/capacitor/shake/): Detect shake gestures, for example to respond with haptic feedback.
- [Silent Mode](https://capawesome.io/docs/sdks/capacitor/silent-mode/): Detect whether the device is in silent mode.
- [Volume](https://capawesome.io/docs/sdks/capacitor/volume/): Control the volume and observe hardware volume button presses.

## Newsletter

Stay up to date with the latest news and updates about the Capawesome, Capacitor, and Ionic ecosystem by subscribing to our [Capawesome Newsletter](https://cloud.capawesome.io/newsletter/).

## Changelog

See [CHANGELOG.md](https://github.com/capawesome-team/capacitor-plugins/blob/main/packages/haptics/CHANGELOG.md).

## License

See [LICENSE](https://github.com/capawesome-team/capacitor-plugins/blob/main/packages/haptics/LICENSE).
