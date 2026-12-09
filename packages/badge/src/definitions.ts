/// <reference types="@capacitor/cli" />

import type { PermissionState } from '@capacitor/core';

declare module '@capacitor/cli' {
  export interface PluginsConfig {
    /**
     * These configuration values are available:
     */
    Badge?: {
      /**
       * Configure whether the plugin should restore the counter after a reboot or app restart.
       *
       * Only available on Android and iOS.
       *
       * @default true
       * @example true
       */
      persist?: boolean;
      /**
       * Configure whether the plugin should reset the counter after resuming the application.
       *
       * On **iOS**, this will also clear all notifications.
       *
       * Only available on Android and iOS.
       *
       * @default false
       * @example false
       */
      autoClear?: boolean;
    };
  }
}

export interface BadgePlugin {
  /**
   * Get the badge count.
   * The badge count won't be lost after a reboot or app restart.
   *
   * On **Android**, this method rejects with `UNAVAILABLE` if the launcher does
   * not accept the badge. On **Web**, it rejects with `UNAVAILABLE` if the
   * browser has no Badging API. Use `isAvailable()` to check this.
   */
  get(): Promise<GetBadgeResult>;
  /**
   * Set the badge count.
   *
   * On **Android**, this method rejects with `UNAVAILABLE` if the launcher does
   * not accept the badge. On **Web**, it rejects with `UNAVAILABLE` if the
   * browser has no Badging API. In the usual case, `isAvailable()` tells this
   * in advance.
   */
  set(options: SetBadgeOptions): Promise<void>;
  /**
   * Increase the badge count.
   *
   * On **Android**, this method rejects with `UNAVAILABLE` if the launcher does
   * not accept the badge. On **Web**, it rejects with `UNAVAILABLE` if the
   * browser has no Badging API. In the usual case, `isAvailable()` tells this
   * in advance.
   */
  increase(): Promise<void>;
  /**
   * Decrease the badge count.
   *
   * On **Android**, this method rejects with `UNAVAILABLE` if the launcher does
   * not accept the badge. On **Web**, it rejects with `UNAVAILABLE` if the
   * browser has no Badging API. In the usual case, `isAvailable()` tells this
   * in advance.
   */
  decrease(): Promise<void>;
  /**
   * Clear the badge count.
   *
   * On **iOS**, this will remove the badge and also clear all notifications.
   *
   * On **Android**, this method rejects with `UNAVAILABLE` if the launcher does
   * not accept the badge. On **Web**, it rejects with `UNAVAILABLE` if the
   * browser has no Badging API. In the usual case, `isAvailable()` tells this
   * in advance.
   */
  clear(): Promise<void>;
  /**
   * Check if the badge count is available on this device.
   *
   * On **Android**, the result is `false` if the launcher does not accept
   * the badge. On **Web**, it is `false` if the browser has no Badging API.
   */
  isAvailable(): Promise<IsAvailableResult>;
  /**
   * Check if the badge count is supported.
   *
   * On **Android**, this method also sends the stored badge count to the
   * launcher again. `isAvailable()` does not do that.
   *
   * @deprecated Use `isAvailable()` instead.
   */
  isSupported(): Promise<IsSupportedResult>;
  /**
   * Check permission to display badge.
   *
   * On **Android**, this method rejects with `UNAVAILABLE` if the launcher does
   * not accept the badge. On **Web**, it rejects with `UNAVAILABLE` if the
   * browser has no Badging API. Use `isAvailable()` to check this.
   */
  checkPermissions(): Promise<PermissionStatus>;
  /**
   * Request permission to display badge.
   *
   * On **Android**, this method rejects with `UNAVAILABLE` if the launcher does
   * not accept the badge. On **Web**, it rejects with `UNAVAILABLE` if the
   * browser has no Badging API. Use `isAvailable()` to check this.
   */
  requestPermissions(): Promise<PermissionStatus>;
}

export interface GetBadgeResult {
  /**
   * The badge count.
   *
   * @default 0
   */
  count: number;
}

export interface SetBadgeOptions {
  /**
   * The badge count to set.
   *
   * On **iOS**, setting the count to `0` will remove the badge and also clear all notifications.
   */
  count: number;
}

export interface IsAvailableResult {
  /**
   * Whether the badge count is available on this device.
   */
  isAvailable: boolean;
}

export interface IsSupportedResult {
  isSupported: boolean;
}

export interface PermissionStatus {
  /**
   * Permission state of displaying the badge.
   */
  display: PermissionState;
}
