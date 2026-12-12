import { BackgroundTask } from '@capawesome/capacitor-background-task';

let taskId;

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
  document.querySelector('#beforeExit').addEventListener('click', () => {
    showOutput(async () => {
      taskId = await BackgroundTask.beforeExit(() => {
        console.log('Background task is running.');
      });
      return { taskId };
    });
  });
  document.querySelector('#finish').addEventListener('click', () => {
    showOutput(() => BackgroundTask.finish({ taskId }));
  });
});
