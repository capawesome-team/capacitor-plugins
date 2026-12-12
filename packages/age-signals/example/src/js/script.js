import {
  AgeRangeSource,
  AgeRangeStatus,
  AgeSignals,
  ErrorCode,
  RegulatoryFeature,
} from '@capawesome/capacitor-age-signals';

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
  document.querySelector('#isAvailable').addEventListener('click', () => {
    showOutput(() => AgeSignals.isAvailable());
  });
  document.querySelector('#requestAgeRange').addEventListener('click', () => {
    showOutput(() => AgeSignals.requestAgeRange({ ageGates: [13, 16, 18] }));
  });
  document.querySelector('#getAgeRange').addEventListener('click', () => {
    showOutput(() => AgeSignals.getAgeRange());
  });
  document
    .querySelector('#getRegulatoryRequirements')
    .addEventListener('click', () => {
      showOutput(() => AgeSignals.getRegulatoryRequirements());
    });
  document
    .querySelector('#showSignificantUpdateAcknowledgment')
    .addEventListener('click', () => {
      showOutput(() =>
        AgeSignals.showSignificantUpdateAcknowledgment({
          updateDescription:
            'This app now supports direct messages between users.',
        }),
      );
    });
  document.querySelector('#setUseFakeManager').addEventListener('click', () => {
    const useFake = document.querySelector('#useFake').checked;
    showOutput(() => AgeSignals.setUseFakeManager({ useFake }));
  });
  document
    .querySelector('#setNextAgeSignalsAccessResult')
    .addEventListener('click', () => {
      showOutput(() =>
        AgeSignals.setNextAgeSignalsAccessResult({
          status: AgeRangeStatus.Shared,
        }),
      );
    });
  document
    .querySelector('#setNextAgeSignalsException')
    .addEventListener('click', () => {
      showOutput(() =>
        AgeSignals.setNextAgeSignalsException({
          errorCode: ErrorCode.NetworkError,
        }),
      );
    });
  document
    .querySelector('#setNextAgeSignalsResult')
    .addEventListener('click', () => {
      showOutput(() =>
        AgeSignals.setNextAgeSignalsResult({
          ageLower: 13,
          ageRangeSource: AgeRangeSource.TierA,
          ageUpper: 15,
          installId: 'fake_install_id',
        }),
      );
    });
  document
    .querySelector('#setNextApplicableAgeFeaturesException')
    .addEventListener('click', () => {
      showOutput(() =>
        AgeSignals.setNextApplicableAgeFeaturesException({
          errorCode: ErrorCode.PlayStoreVersionOutdated,
        }),
      );
    });
  document
    .querySelector('#setNextApplicableAgeFeaturesResult')
    .addEventListener('click', () => {
      showOutput(() =>
        AgeSignals.setNextApplicableAgeFeaturesResult({
          regulatoryFeatures: [RegulatoryFeature.DeclaredAgeRangeRequired],
        }),
      );
    });
  document
    .querySelector('#setNextRequestAgeSignalsAccessException')
    .addEventListener('click', () => {
      showOutput(() =>
        AgeSignals.setNextRequestAgeSignalsAccessException({
          errorCode: ErrorCode.NetworkError,
        }),
      );
    });
});
