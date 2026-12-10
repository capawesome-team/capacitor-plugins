import type {
  GooglePlayServicesPlugin,
  IsAvailableResult,
} from './definitions';

/**
 * Also registered for iOS, since the plugin has no native iOS code.
 */
export class GooglePlayServicesWeb
  implements Pick<GooglePlayServicesPlugin, 'isAvailable'>
{
  async isAvailable(): Promise<IsAvailableResult> {
    return { isAvailable: false, available: false };
  }
}
