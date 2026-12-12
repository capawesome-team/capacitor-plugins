/// <reference types="@capawesome/capacitor-posthog" />
import type { CapacitorConfig } from '@capacitor/cli';

const config: CapacitorConfig = {
  appId: 'com.example.plugin',
  appName: 'example',
  webDir: 'dist',
  plugins: {
    Posthog: {
      apiKey: 'YOUR_API_KEY',
      host: 'https://us.i.posthog.com',
    },
  },
};

export default config;
