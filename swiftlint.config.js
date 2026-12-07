const base = require('@ionic/swiftlint-config');

module.exports = {
  ...base,
  disabled_rules: ['file_length', 'type_body_length'],
  // ALWAYS the same list for every package and for the repo root: SwiftLint runs with one shared config.
  excluded: [
    `${__dirname}/node_modules`,
    `${__dirname}/packages/*/.build`,
    `${__dirname}/packages/*/example*`,
    `${__dirname}/packages/*/ios/Pods`,
    `${__dirname}/packages/*/node_modules`,
    `${__dirname}/packages/intune/ios/IntuneAppSDK`,
  ],
};
