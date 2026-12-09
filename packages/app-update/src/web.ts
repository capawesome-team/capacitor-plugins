import { WebPlugin } from '@capacitor/core';

import type {
  AppUpdateInfo,
  AppUpdatePlugin,
  AppUpdateResult,
} from './definitions';

export class AppUpdateWeb extends WebPlugin implements AppUpdatePlugin {
  async getAppUpdateInfo(): Promise<AppUpdateInfo> {
    throw this.unimplemented('Not implemented on web.');
  }

  async openAppStore(): Promise<void> {
    throw this.unimplemented('Not implemented on web.');
  }

  async performImmediateUpdate(): Promise<AppUpdateResult> {
    throw this.unimplemented('Not implemented on web.');
  }

  async startFlexibleUpdate(): Promise<AppUpdateResult> {
    throw this.unimplemented('Not implemented on web.');
  }

  async completeFlexibleUpdate(): Promise<void> {
    throw this.unimplemented('Not implemented on web.');
  }
}
