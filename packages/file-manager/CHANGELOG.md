# Changelog

## 0.2.0

### Minor Changes

- [`414b492d83653d3fd614f9f66735f610b866edf5`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/414b492d83653d3fd614f9f66735f610b866edf5) ([#738](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/738)): feat!: update to Capacitor 9 (see `BREAKING.md`)

- [`43839a0e950ce1a1c46ef4da2e28bd5594a26d63`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/43839a0e950ce1a1c46ef4da2e28bd5594a26d63) ([#741](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/741)): refactor!: no longer repeat the error code in `error.data` (see `BREAKING.md`)

- [`13be6e91a27145d495ac1ac3284570e279bdc246`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/13be6e91a27145d495ac1ac3284570e279bdc246) ([#780](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/780)): fix!: use the right error code for unavailable and unimplemented methods (see `BREAKING.md`)

- [`ea281259bd43a670060cf871510dec394526f834`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/ea281259bd43a670060cf871510dec394526f834) ([#774](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/774)): fix!: use the right error code for unavailable and unimplemented methods (see `BREAKING.md`)

### Patch Changes

- [`109a2d2948eddf567d01472bf8cb84e83c16eff7`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/109a2d2948eddf567d01472bf8cb84e83c16eff7) ([#730](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/730)): refactor(android): ship the ProGuard rules with the plugin

- [`076a08906cb5f8f08ac02c63fd0e394c8f5dbc5f`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/076a08906cb5f8f08ac02c63fd0e394c8f5dbc5f) ([#819](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/819)): fix(ios): add a privacy manifest

- [`109a2d2948eddf567d01472bf8cb84e83c16eff7`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/109a2d2948eddf567d01472bf8cb84e83c16eff7) ([#730](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/730)): chore: update the `LICENSE` file

## 0.1.3

### Patch Changes

- [`94763e9aaf1121abc16770780fc8693da0b77327`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/94763e9aaf1121abc16770780fc8693da0b77327) ([#717](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/717)): fix: set the error code on `error.code`, not only on `error.data.code`

## 0.1.2

### Patch Changes

- [`f5bde2a4fbedf1e8f0983d8a560fa66ff4a0cb74`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/f5bde2a4fbedf1e8f0983d8a560fa66ff4a0cb74) ([#564](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/564)): fix(android): register operation ids atomically

- [`f5bde2a4fbedf1e8f0983d8a560fa66ff4a0cb74`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/f5bde2a4fbedf1e8f0983d8a560fa66ff4a0cb74) ([#564](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/564)): fix(android): clamp negative `limit` and `offset` in `ReadDirectoryOptions` to match the iOS behavior

- [`6e8977e21b0485e7e874c417bae6436c2048bcc8`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/6e8977e21b0485e7e874c417bae6436c2048bcc8) ([#561](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/561)): fix(android): reject invalid document provider entry names in `copyDirectory(...)` and `moveDirectory(...)`

- [`ed8b4d52a2d141ff51b68f7af650ae385f58ebcc`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/ed8b4d52a2d141ff51b68f7af650ae385f58ebcc) ([#565](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/565)): fix(android): release a persisted directory grant only when the document no longer exists

- [`f5bde2a4fbedf1e8f0983d8a560fa66ff4a0cb74`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/f5bde2a4fbedf1e8f0983d8a560fa66ff4a0cb74) ([#564](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/564)): fix: reject `copyFile(...)` when `toUri` is the same as `uri` instead of truncating the file

- [`f5bde2a4fbedf1e8f0983d8a560fa66ff4a0cb74`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/f5bde2a4fbedf1e8f0983d8a560fa66ff4a0cb74) ([#564](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/564)): fix(android): settle the call with `OPERATION_FAILED` when an `Error` escapes an operation

- [`f5bde2a4fbedf1e8f0983d8a560fa66ff4a0cb74`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/f5bde2a4fbedf1e8f0983d8a560fa66ff4a0cb74) ([#564](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/564)): fix(android): skip document provider rows without a display name in `listChildren(...)`

## 0.1.1

### Patch Changes

- [`d31e7c2b33eeabfaf0635b84b39d069c549bf50c`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/d31e7c2b33eeabfaf0635b84b39d069c549bf50c) ([#555](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/555)): fix(ios): remove the SPM test target that made the published package unresolvable by SwiftPM

## 0.1.0

### Minor Changes

- [`d730357dccdf6363e58ec478e4ed98bcdbc2565a`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/d730357dccdf6363e58ec478e4ed98bcdbc2565a) ([#491](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/491)): Initial release 🎉
