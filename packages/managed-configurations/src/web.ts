import { WebPlugin } from '@capacitor/core';

import type {
  GetOptions,
  GetResult,
  ManagedConfigurationsPlugin,
} from './definitions';

export class ManagedConfigurationsWeb
  extends WebPlugin
  implements ManagedConfigurationsPlugin
{
  async getString(_options: GetOptions): Promise<GetResult<string>> {
    throw this.unimplemented('Not implemented on web.');
  }

  async getNumber(_options: GetOptions): Promise<GetResult<number>> {
    throw this.unimplemented('Not implemented on web.');
  }

  async getBoolean(_options: GetOptions): Promise<GetResult<boolean>> {
    throw this.unimplemented('Not implemented on web.');
  }
}
