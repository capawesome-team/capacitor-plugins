import { AndroidRestoreCredentials } from '@capawesome/capacitor-android-restore-credentials';

// Note: In a real app, the request JSON must be created by your WebAuthn
// server and the response JSON must be verified by it.
const RP_ID = 'example.com';
const RP_NAME = 'Capawesome';
const USER_NAME = 'jane.doe@example.com';

const createChallenge = () => {
  const bytes = new Uint8Array(32);
  crypto.getRandomValues(bytes);
  return toBase64Url(bytes);
};

const createCreationRequestJson = () => {
  return JSON.stringify({
    attestation: 'none',
    authenticatorSelection: {
      requireResidentKey: true,
      residentKey: 'required',
      userVerification: 'required',
    },
    challenge: createChallenge(),
    excludeCredentials: [],
    pubKeyCredParams: [{ alg: -7, type: 'public-key' }],
    rp: { id: RP_ID, name: RP_NAME },
    user: {
      displayName: 'Jane Doe',
      id: toBase64Url(new TextEncoder().encode(USER_NAME)),
      name: USER_NAME,
    },
  });
};

const createAuthenticationRequestJson = () => {
  return JSON.stringify({
    allowCredentials: [],
    challenge: createChallenge(),
    rpId: RP_ID,
  });
};

const showOutput = async createOutput => {
  const output = document.querySelector('#output');
  try {
    const result = await createOutput();
    output.textContent = JSON.stringify(result ?? 'Done', null, 2);
  } catch (error) {
    output.textContent = `${error.code ?? 'Error'}: ${error.message}`;
  }
};

const toBase64Url = bytes => {
  let binary = '';
  for (const byte of bytes) {
    binary += String.fromCharCode(byte);
  }
  return btoa(binary)
    .replace(/\+/g, '-')
    .replace(/\//g, '_')
    .replace(/=+$/, '');
};

document.addEventListener('DOMContentLoaded', () => {
  document.querySelector('#isAvailable').addEventListener('click', () => {
    showOutput(() => AndroidRestoreCredentials.isAvailable());
  });
  document
    .querySelector('#createRestoreCredential')
    .addEventListener('click', () => {
      showOutput(() =>
        AndroidRestoreCredentials.createRestoreCredential({
          requestJson: createCreationRequestJson(),
        }),
      );
    });
  document
    .querySelector('#createRestoreCredentialOnDevice')
    .addEventListener('click', () => {
      showOutput(() =>
        AndroidRestoreCredentials.createRestoreCredential({
          requestJson: createCreationRequestJson(),
          skipCloudBackup: true,
        }),
      );
    });
  document
    .querySelector('#getRestoreCredential')
    .addEventListener('click', () => {
      showOutput(() =>
        AndroidRestoreCredentials.getRestoreCredential({
          requestJson: createAuthenticationRequestJson(),
        }),
      );
    });
  document
    .querySelector('#clearRestoreCredential')
    .addEventListener('click', () => {
      showOutput(() => AndroidRestoreCredentials.clearRestoreCredential());
    });
});
