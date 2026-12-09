import { WebPlugin } from '@capacitor/core';

import type { EditPhotoOptions, PhotoEditorPlugin } from './definitions';

export class PhotoEditorWeb extends WebPlugin implements PhotoEditorPlugin {
  async editPhoto(_options: EditPhotoOptions): Promise<void> {
    throw this.unimplemented('Not implemented on web.');
  }
}
