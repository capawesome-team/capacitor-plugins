import { registerPlugin } from '@capacitor/core';

import type { GooglePlayServicesPlugin } from './definitions';

const GooglePlayServices = registerPlugin<GooglePlayServicesPlugin>(
  'GooglePlayServices',
  {
    ios: () => import('./web').then(m => new m.GooglePlayServicesWeb()),
    web: () => import('./web').then(m => new m.GooglePlayServicesWeb()),
  },
);

export * from './definitions';
export { GooglePlayServices };
