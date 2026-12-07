const base = require('@ionic/swiftlint-config');

module.exports = {
  ...base,
  disabled_rules: ['file_length', 'type_body_length'],
  excluded: [
    ...(base.excluded || []).map(p => p.replace('${PWD}', process.cwd())),
    `${process.cwd()}/.build`,
    `${process.cwd()}/example*`,
  ],
};
