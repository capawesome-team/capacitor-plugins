import { Directory, Filesystem } from '@capacitor/filesystem';
import { Cloudinary, ResourceType } from '@capawesome/capacitor-cloudinary';

const blobToBase64 = blob =>
  new Promise((resolve, reject) => {
    const reader = new FileReader();
    reader.onload = () => resolve(reader.result.split(',')[1]);
    reader.onerror = reject;
    reader.readAsDataURL(blob);
  });

const getSampleFilePath = async () => {
  const response = await fetch('assets/sample.jpeg');
  const blob = await response.blob();
  const { uri } = await Filesystem.writeFile({
    path: 'sample.jpeg',
    data: await blobToBase64(blob),
    directory: Directory.Cache,
  });
  return uri;
};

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
  document.querySelector('#initialize').addEventListener('click', () => {
    const cloudName = document.querySelector('#cloudName').value;
    showOutput(() => Cloudinary.initialize({ cloudName }));
  });
  document.querySelector('#uploadResource').addEventListener('click', () => {
    const uploadPreset = document.querySelector('#uploadPreset').value;
    showOutput(async () => {
      const result = await Cloudinary.uploadResource({
        path: await getSampleFilePath(),
        resourceType: ResourceType.Image,
        uploadPreset,
      });
      document.querySelector('#url').value = result.secureUrl;
      return result;
    });
  });
  document.querySelector('#downloadResource').addEventListener('click', () => {
    const url = document.querySelector('#url').value;
    showOutput(() => Cloudinary.downloadResource({ url }));
  });
});
