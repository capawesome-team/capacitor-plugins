import { BatteryOptimization } from '@capawesome-team/capacitor-android-battery-optimization';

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
  document
    .querySelector('#isBatteryOptimizationEnabled')
    .addEventListener('click', () => {
      showOutput(() => BatteryOptimization.isBatteryOptimizationEnabled());
    });
  document
    .querySelector('#openBatteryOptimizationSettings')
    .addEventListener('click', () => {
      showOutput(() => BatteryOptimization.openBatteryOptimizationSettings());
    });
  document
    .querySelector('#requestIgnoreBatteryOptimization')
    .addEventListener('click', () => {
      showOutput(() => BatteryOptimization.requestIgnoreBatteryOptimization());
    });
});
