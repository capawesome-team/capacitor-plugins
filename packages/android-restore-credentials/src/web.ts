import type {
  AndroidRestoreCredentialsPlugin,
  IsAvailableResult,
} from './definitions';

/**
 * Also registered for iOS, since the plugin has no native iOS code.
 */
export class AndroidRestoreCredentialsWeb
  implements Pick<AndroidRestoreCredentialsPlugin, 'isAvailable'>
{
  async isAvailable(): Promise<IsAvailableResult> {
    return { isAvailable: false };
  }
}
