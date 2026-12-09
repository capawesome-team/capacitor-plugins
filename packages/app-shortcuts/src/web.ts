import { WebPlugin } from '@capacitor/core';

import type { AppShortcutsPlugin, GetResult } from './definitions';

export class AppShortcutsWeb extends WebPlugin implements AppShortcutsPlugin {
  public async get(): Promise<GetResult> {
    throw this.unimplemented('Not implemented on web.');
  }

  public async set(): Promise<void> {
    throw this.unimplemented('Not implemented on web.');
  }

  public async clear(): Promise<void> {
    throw this.unimplemented('Not implemented on web.');
  }
}
