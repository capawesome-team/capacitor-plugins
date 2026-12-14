# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 0.4.x](#version-04x)
- [Version 0.3.x](#version-03x)
- [Version 0.2.x](#version-02x)

## Version 0.4.x

### Capacitor 9

This plugin now requires **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. See the [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) to update your app.

### Variables

- On Android, the `androidxWorkVersion` variable has been updated to `2.12.0`.

### Android Gradle variables

This plugin no longer reads the following variable from your app's `variables.gradle` file:

- `playServicesLocationVersion` (`com.google.android.gms:play-services-location`)

If you never set this variable, nothing changes for you. If you did, the plugin now ignores it and you can remove it, unless something else in your app still uses it.

If you need another version of the library, set it in your app's `android/app/build.gradle` file:

```groovy
dependencies {
    constraints {
        implementation('com.google.android.gms:play-services-location') {
            version {
                strictly '<version>'
            }
        }
    }
}
```

### `notifications` option

The `notification` option of the `Geofence` interface has been replaced by `notifications`, which holds one notification per transition type. This allows a different text for enter and exit and no notification at all for a transition type:

```typescript
// Before
await Geofences.addGeofences({
  geofences: [
    {
      latitude: 37.33182,
      longitude: -122.03118,
      radius: 200,
      notification: { title: 'Welcome', text: 'You have entered the area.' },
    },
  ],
});

// After
await Geofences.addGeofences({
  geofences: [
    {
      latitude: 37.33182,
      longitude: -122.03118,
      radius: 200,
      notifications: {
        enter: { title: 'Welcome', text: 'You have entered the area.' },
        exit: { title: 'Goodbye', text: 'You have left the area.' },
      },
    },
  ],
});
```

Geofences that were added with the old option keep displaying their notification for every transition type until they are added again.

### Notification replacement

A notification now replaces a displayed notification of the same geofence and transition type instead of being displayed next to it. Set the `id` of a notification to control which notifications replace each other.

### `transitionDetected` event

The `geofenceTransition` event has been renamed to `transitionDetected` and its payload interface from `GeofenceTransitionEvent` to `TransitionDetectedEvent`:

```typescript
// Before
await Geofences.addListener('geofenceTransition', event => {});

// After
await Geofences.addListener('transitionDetected', event => {});
```

### Initial enter transition on iOS

On iOS, an enter transition is now triggered immediately if the device is already inside a geofence that was just added, as has always been the case on Android. There is no option to skip only this first transition. `notifyOnEnter: false` turns off every enter transition of the geofence.

### Notifications in the foreground on iOS

On iOS, geofence notifications are now also displayed while the app is in the foreground, as on Android.

### Upload notification on Android 11 and older

On Android 11 and older, every upload now displays a system notification for its duration, because the operating system runs the upload as a foreground service.

## Version 0.3.x

### `androidExpirationDuration` option

The `androidExpirationDuration` option of the `Geofence` interface has been removed. Geofences never expire automatically anymore, so remove them yourself as soon as they are no longer needed, for example on app start or when a transition for them arrives:

```typescript
await Geofences.removeGeofences({ ids: ['ee2b1a2b'] });
```

Geofences that were added with an expiration duration are re-registered without one on the next app start and therefore no longer expire.

## Version 0.2.x

### Queued transitions instead of replayed transitions

Transitions that occurred while the app was in the background or terminated are no longer replayed via the `geofenceTransition` event once the first listener is registered. The event is now a **live feed** that only fires while your app is running.

Enable the queue and read it when your app becomes active instead:

```typescript
await Geofences.setConfig({ maxSize: 1000 });

let hasMore = true;
while (hasMore) {
  const result = await Geofences.getQueuedTransitions({ limit: 1000 });
  if (!result.transitions.length) break;
  await persist(result.transitions);
  await Geofences.deleteQueuedTransitions({
    upToId: result.transitions[result.transitions.length - 1].id,
  });
  hasMore = result.hasMore;
}
```

An app that only registers a listener keeps compiling and receives nothing after a cold start until it enables the queue and drains it.

### `GeofenceTransitionEvent` interface

The event payload is now nested under a `transition` property, the `id` property has been renamed to `geofenceId` and the `transitionType` property has been renamed to `type`.

### `configureSync(...)` and `disableSync()` methods

Both have been replaced by `setConfig(...)`, which configures the queue and the upload in one persisted, flat object that **replaces** the previous configuration entirely:

```typescript
await Geofences.setConfig({
  headers: { Authorization: 'Bearer eyJhbGciOi...' },
  maxSize: 1000,
  url: 'https://api.example.com/transitions',
});
```

Transitions are stored if `maxSize` or `url` is provided, and uploaded if `url` is provided. Call `resetConfig()` to stop storing and uploading transitions.

### `getConfig()` method

New method that returns the configuration that was last set. Only the properties that were provided are returned, so the result can be spread into `setConfig(...)` to change a single one:

```typescript
const config = await Geofences.getConfig();
await Geofences.setConfig({ ...config, maxSize: 5000 });
```

### `clearSyncQueue()` method

Renamed to `clearQueue()`.

### `getSyncStatus()` method

Renamed to `getQueueStatus()`. It returns `droppedCount`, `pendingCount` and `lastUploadedAt`, which was named `lastSyncedAt` before.

### `triggerSync()` method

Renamed to `triggerUpload()`.

### `syncFailed` event

Renamed to `uploadFailed`. The payload is unchanged. The plugin no longer uses the term "sync" anywhere, because the upload is a one-way delivery that ignores the response body:

```typescript
await Geofences.addListener('uploadFailed', event => {
  console.error('Upload failed: ', event.statusCode, event.message);
});
```

### Upload request body

Each uploaded transition now carries `id` instead of `uuid` as its deduplication key, and the geofence identifier is `geofenceId` instead of `id`. Existing servers need to be updated.

### Upload response handling

A `401` response no longer drops the transitions. They are retried, so an expired token can be replaced with `setConfig(...)` and the queued transitions are uploaded afterwards.

### Stored transitions

Transitions that were buffered by an earlier version are **not** carried over and can no longer be read.
