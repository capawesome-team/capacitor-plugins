/**
 * @since 0.1.0
 */
export interface AndroidRestoreCredentialsPlugin {
  /**
   * Delete the restore credential of the app from the device.
   *
   * Call this method when the user signs out, so that the user
   * is not signed in again on a new device.
   *
   * Only available on Android.
   *
   * @since 0.1.0
   */
  clearRestoreCredential(): Promise<void>;
  /**
   * Create a restore credential for the signed-in user.
   *
   * Call this method after the user has signed in. The restore credential
   * is created without any user interaction and is transferred to a new
   * device when the user restores their data.
   *
   * Only available on Android.
   *
   * @since 0.1.0
   */
  createRestoreCredential(
    options: CreateRestoreCredentialOptions,
  ): Promise<CreateRestoreCredentialResult>;
  /**
   * Get the restore credential to sign the user in on a new device.
   *
   * Call this method when the app starts and the user is not signed in.
   * The call rejects with the `RESTORE_CREDENTIAL_NOT_FOUND` error code
   * if the device has no restore credential.
   *
   * Only available on Android.
   *
   * @since 0.1.0
   */
  getRestoreCredential(
    options: GetRestoreCredentialOptions,
  ): Promise<GetRestoreCredentialResult>;
  /**
   * Check if restore credentials are available on this device.
   *
   * On Android, this resolves to `true` if the device runs Android 9 (API level 28) or higher
   * and has Google Play services 24.22 or higher.
   * On iOS and Web, this always resolves to `false`.
   *
   * @since 0.1.0
   */
  isAvailable(): Promise<IsAvailableResult>;
}

/**
 * @since 0.1.0
 */
export interface CreateRestoreCredentialOptions {
  /**
   * The WebAuthn creation options (`PublicKeyCredentialCreationOptions`)
   * from your server as a JSON string.
   *
   * @since 0.1.0
   * @example '{"challenge":"dGhpc2lzYWNoYWxsZW5nZQ","rp":{"id":"example.com","name":"Example Inc."},"user":{"id":"anVzdGFyYW5kb21pZA","name":"jane.doe@example.com","displayName":"Jane Doe"},"pubKeyCredParams":[{"type":"public-key","alg":-7}]}'
   */
  requestJson: string;
  /**
   * Whether to keep the restore credential on this device only.
   *
   * By default, the restore credential is also backed up to the cloud
   * with end-to-end encryption if the device supports it. A restore
   * credential that is kept on the device only is transferred by a
   * device-to-device transfer, but not by a restore from a cloud backup.
   *
   * @since 0.1.0
   * @default false
   */
  skipCloudBackup?: boolean;
}

/**
 * @since 0.1.0
 */
export interface CreateRestoreCredentialResult {
  /**
   * The WebAuthn registration response as a JSON string.
   *
   * Send it to your server, which verifies it and stores the public key.
   *
   * @since 0.1.0
   */
  responseJson: string;
}

/**
 * @since 0.1.0
 */
export interface GetRestoreCredentialOptions {
  /**
   * The WebAuthn request options (`PublicKeyCredentialRequestOptions`)
   * from your server as a JSON string.
   *
   * @since 0.1.0
   * @example '{"challenge":"dGhpc2lzYWNoYWxsZW5nZQ","rpId":"example.com"}'
   */
  requestJson: string;
}

/**
 * @since 0.1.0
 */
export interface GetRestoreCredentialResult {
  /**
   * The WebAuthn authentication response as a JSON string.
   *
   * Send it to your server, which verifies it and signs the user in.
   *
   * @since 0.1.0
   */
  responseJson: string;
}

/**
 * @since 0.1.0
 */
export interface IsAvailableResult {
  /**
   * Whether restore credentials are available on this device.
   *
   * @since 0.1.0
   * @example true
   */
  isAvailable: boolean;
}

/**
 * @since 0.1.0
 */
export enum ErrorCode {
  /**
   * The device has no restore credential for this app.
   *
   * @since 0.1.0
   */
  RestoreCredentialNotFound = 'RESTORE_CREDENTIAL_NOT_FOUND',
}
