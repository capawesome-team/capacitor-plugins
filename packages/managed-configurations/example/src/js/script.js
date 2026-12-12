import { ManagedConfigurations } from '@capawesome/capacitor-managed-configurations';

const showOutput = async createOutput => {
  const output = document.querySelector('#output');
  try {
    const result = await createOutput();
    console.log('result:', result);
    output.textContent = JSON.stringify(result ?? 'Done', null, 2);
  } catch (error) {
    console.log('error:', error);
    output.textContent = `${error.code ?? 'Error'}: ${error.message}`;
  }
};

document.addEventListener('DOMContentLoaded', () => {
  document.querySelector('#getString').addEventListener('click', () => {
    showOutput(() => ManagedConfigurations.getString({ key: 'server_url' }));
  });
  document.querySelector('#getNumber').addEventListener('click', () => {
    showOutput(() => ManagedConfigurations.getNumber({ key: 'server_port' }));
  });
  document.querySelector('#getBoolean').addEventListener('click', () => {
    showOutput(() =>
      ManagedConfigurations.getBoolean({ key: 'download_on_cellular' }),
    );
  });
});
