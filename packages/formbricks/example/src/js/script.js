import { Formbricks } from '@capawesome/capacitor-formbricks';

window.testSetup = async () => {
  await Formbricks.setup({
    appUrl: 'https://app.formbricks.com',
    workspaceId: document.getElementById('workspaceIdInput').value,
  });
};

window.testTrack = async () => {
  await Formbricks.track({
    action: document.getElementById('actionInput').value,
  });
};
