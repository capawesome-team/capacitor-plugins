# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 9.x.x](#version-9xx)
- [Version 8.x.x](#version-8xx)

## Version 9.x.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### Duration

The `duration` property of the `StopRecordingResult` and `RecordingStoppedEvent` interfaces has been renamed to `durationMs`. On iOS, the value is now in milliseconds instead of seconds, as on Android and Web. On Web, the value is now rounded to a whole number.

### Failed event

The `recordingError` event has been renamed to `recordingFailed` and the `RecordingErrorEvent` interface to `RecordingFailedEvent`. The event is emitted on Android, iOS and Web. It always means that the recording has been cancelled, so its status is `INACTIVE` and no audio is available.

On iOS, the event is no longer emitted when the recording cannot be resumed automatically after an interruption. The recording stays paused in this case.

### Auto resume

On iOS, the `autoResumeAfterInterruption` option of `startRecording(...)` is now `true` by default. The recording resumes automatically after an interruption ends, for example after a phone call, if the system indicates that resuming is appropriate. Set the option to `false` to keep the recording paused.

### Stopped event

On iOS, the `recordingStopped` event is no longer emitted when the recording is cancelled.

### Error code

On Web, `cancelRecording()`, `checkPermissions()`, `getRecordingStatus()`, `pauseRecording()`, `requestPermissions()`, `resumeRecording()`, `startRecording(...)` and `stopRecording()` now reject with `UNAVAILABLE` when the browser cannot record audio. Before, `checkPermissions()` resolved with the state of the permission query or with `denied`, `requestPermissions()` resolved with `denied`, `startRecording(...)` rejected with a browser error and the other methods resolved or rejected without a code. If your app handles these cases, check for `UNAVAILABLE` instead.

## Version 8.x.x

### Capacitor 8

This plugin now supports **Capacitor 8**. The minimum Android SDK version is **24** and the iOS deployment target is **15.0**. Ensure your project meets these requirements before upgrading.

### Error code

On Android, the `pauseRecording` and `resumeRecording` methods now return `UNAVAILABLE` instead of `UNIMPLEMENTED` when called on devices with API level below 24.

### Audio Session Mode

The default value of `audioSessionMode` in the `StartRecordingOptions` interface is now set to `AudioSessionMode.Default` instead of `AudioSessionMode.Measurement`. If your application relies on the previous default behavior, you will need to explicitly set `audioSessionMode` to `AudioSessionMode.Measurement` when starting a recording.
