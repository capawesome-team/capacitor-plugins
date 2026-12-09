import { WebPlugin } from '@capacitor/core';

import type { RealtimeKitPlugin, StartMeetingOptions } from './definitions';

export class RealtimeKitWeb extends WebPlugin implements RealtimeKitPlugin {
  public async initialize(): Promise<void> {
    throw this.unimplemented('Not implemented on web.');
  }

  public async startMeeting(_options: StartMeetingOptions): Promise<void> {
    throw this.unimplemented('Not implemented on web.');
  }
}
