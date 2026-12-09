import type { ExceptionCode } from '@capacitor/core';
import { CapacitorException, WebPlugin } from '@capacitor/core';

import { ErrorCode } from './definitions';
import type { FileOpenerPlugin, OpenFileOptions } from './definitions';

export class FileOpenerWeb extends WebPlugin implements FileOpenerPlugin {
  public static readonly ERROR_BLOB_MISSING = 'blob must be provided.';
  public static readonly ERROR_OPEN_FAILED = 'File cannot be opened.';

  public async openFile(options: OpenFileOptions): Promise<void> {
    if (!options.blob) {
      throw new Error(FileOpenerWeb.ERROR_BLOB_MISSING);
    }
    const objectUrl = URL.createObjectURL(options.blob);
    const openedWindow = window.open(objectUrl, '_blank');
    if (!openedWindow) {
      throw new CapacitorException(
        FileOpenerWeb.ERROR_OPEN_FAILED,
        ErrorCode.OpenFailed as unknown as ExceptionCode,
      );
    }
  }
}
