import { WebPlugin } from '@capacitor/core';

import type {
  BadgePlugin,
  GetBadgeResult,
  IsAvailableResult,
  IsSupportedResult,
  PermissionStatus,
  SetBadgeOptions,
} from './definitions';

export class BadgeWeb extends WebPlugin implements BadgePlugin {
  private static STORAGE_KEY = 'capacitor.badge';
  private static errorUnavailable =
    'This method is not available on this device.';

  constructor() {
    super();
    void this.tryRestore();
  }

  public async checkPermissions(): Promise<PermissionStatus> {
    if (!this.isBadgingApiSupported()) {
      throw this.unavailable(BadgeWeb.errorUnavailable);
    }
    return { display: 'granted' };
  }

  public async requestPermissions(): Promise<PermissionStatus> {
    if (!this.isBadgingApiSupported()) {
      throw this.unavailable(BadgeWeb.errorUnavailable);
    }
    return { display: 'granted' };
  }

  public async get(): Promise<GetBadgeResult> {
    if (!this.isBadgingApiSupported()) {
      throw this.unavailable(BadgeWeb.errorUnavailable);
    }
    const value = localStorage.getItem(BadgeWeb.STORAGE_KEY);
    const count = value ? parseInt(value, 10) : 0;
    return { count };
  }

  public async set(options: SetBadgeOptions): Promise<void> {
    if (!this.isBadgingApiSupported()) {
      throw this.unavailable(BadgeWeb.errorUnavailable);
    }
    const count = options.count;
    if (count === 0) {
      await navigator.clearAppBadge();
    } else {
      await navigator.setAppBadge(count);
    }
    const value = count.toString();
    localStorage.setItem(BadgeWeb.STORAGE_KEY, value);
  }

  public async increase(): Promise<void> {
    const { count } = await this.get();
    await this.set({ count: count + 1 });
  }

  public async decrease(): Promise<void> {
    const { count } = await this.get();
    if (count < 1) {
      return;
    }
    await this.set({ count: count - 1 });
  }

  public async clear(): Promise<void> {
    await this.set({ count: 0 });
  }

  public async isAvailable(): Promise<IsAvailableResult> {
    return { isAvailable: this.isBadgingApiSupported() };
  }

  public async isSupported(): Promise<IsSupportedResult> {
    const result = {
      isSupported: this.isBadgingApiSupported(),
    };
    return result;
  }

  private isBadgingApiSupported(): boolean {
    return 'setAppBadge' in navigator;
  }

  private async restore(): Promise<void> {
    const value = localStorage.getItem(BadgeWeb.STORAGE_KEY);
    if (!value) {
      return;
    }
    const count = parseInt(value, 10);
    await navigator.setAppBadge(count);
  }

  private async tryRestore(): Promise<void> {
    try {
      await this.restore();
    } catch (error) {
      console.warn('Failed to restore the badge count.', error);
    }
  }
}

declare global {
  interface Navigator {
    setAppBadge: (count: number) => Promise<void>;
    clearAppBadge: () => Promise<void>;
  }
}
