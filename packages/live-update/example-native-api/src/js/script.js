import { registerPlugin } from '@capacitor/core';

// Custom Capacitor plugin defined in the native code of this app
// (`LiveUpdateAppTestPlugin.java` on Android, `LiveUpdateAppTestPlugin.swift`
// on iOS). It calls the native API of the live update plugin.
const LiveUpdateAppTest = registerPlugin('LiveUpdateAppTest');

const methodsByButtonId = {
  'fetch-latest-bundle-button': 'fetchLatestBundle',
  'sync-button': 'sync',
  'rollback-button': 'rollback',
  'get-bundle-directory-button': 'getBundleDirectory',
  'get-bundle-id-button': 'getBundleId',
};

const logOutput = () => document.querySelector('#log-output');

const log = (label, value) => {
  const out = logOutput();
  const stamp = new Date().toLocaleTimeString();
  const formatted =
    typeof value === 'string' ? value : JSON.stringify(value, null, 2);
  out.textContent = `[${stamp}] ${label}\n${formatted}\n\n` + out.textContent;
};

const readConfig = () => {
  const appId = document.querySelector('#app-id-input').value?.trim();
  const channel = document.querySelector('#channel-input').value?.trim();
  const versionName = document
    .querySelector('#version-name-input')
    .value?.trim();
  const versionCode = document
    .querySelector('#version-code-input')
    .value?.trim();
  return {
    ...(appId ? { appId } : {}),
    ...(channel ? { channel } : {}),
    ...(versionName ? { versionName } : {}),
    ...(versionCode ? { versionCode } : {}),
  };
};

const safeCall = async (label, fn) => {
  try {
    const result = await fn();
    log(`${label} → ok`, result);
  } catch (error) {
    log(`${label} → error`, error?.message ?? String(error));
  }
};

const callMethod = method => {
  const config = readConfig();
  log(`${method} →`, config);
  void safeCall(method, () => LiveUpdateAppTest[method](config));
};

document.addEventListener('DOMContentLoaded', () => {
  for (const [buttonId, method] of Object.entries(methodsByButtonId)) {
    document
      .querySelector(`#${buttonId}`)
      .addEventListener('click', () => callMethod(method));
  }

  document.querySelector('#clear-log-button').addEventListener('click', () => {
    logOutput().textContent = '';
  });
});
