# Changelog

## 0.5.0

### Minor Changes

- [`b4eed20062cea5c719f907cc3da60f69b30c3fc8`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/b4eed20062cea5c719f907cc3da60f69b30c3fc8) ([#758](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/758)): refactor(android)!: no longer read the Gradle version variables of the native SDKs (see `BREAKING.md`)

- [`414b492d83653d3fd614f9f66735f610b866edf5`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/414b492d83653d3fd614f9f66735f610b866edf5) ([#738](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/738)): feat!: update to Capacitor 9 (see `BREAKING.md`)

- [`343f40809430287662be4dbfa6c0a5fce0214e0d`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/343f40809430287662be4dbfa6c0a5fce0214e0d) ([#761](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/761)): feat(android)!: update the Google Play Billing Library to `9.1.0` (see `BREAKING.md`)

### Patch Changes

- [`13be6e91a27145d495ac1ac3284570e279bdc246`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/13be6e91a27145d495ac1ac3284570e279bdc246) ([#780](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/780)): refactor: use one message for each of the `UNAVAILABLE` and `UNIMPLEMENTED` errors

- [`ca18560f2eef00febb0d2fcadf5542e0df4d8988`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/ca18560f2eef00febb0d2fcadf5542e0df4d8988) ([#777](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/777)): refactor: change the message of the `UNIMPLEMENTED` error to "This method is not implemented on this platform."

- [`109a2d2948eddf567d01472bf8cb84e83c16eff7`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/109a2d2948eddf567d01472bf8cb84e83c16eff7) ([#730](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/730)): chore: update the `LICENSE` file

## 0.4.3

### Patch Changes

- [`9475516d597a25ac5d83dce25250d4e811a1a897`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/9475516d597a25ac5d83dce25250d4e811a1a897) ([#720](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/720)): feat(android): add the `oldProductId` and `replacementMode` options to `purchaseProduct(...)`

## 0.4.2

### Patch Changes

- [`16e89c020813c45b8bcb9b80f2e621276591290e`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/16e89c020813c45b8bcb9b80f2e621276591290e) ([#652](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/652)): feat: add the `obfuscatedAccountId` and `obfuscatedProfileId` (Android) and `appAccountToken` (iOS) options to `purchaseProduct(...)`

## 0.4.1

### Patch Changes

- [`ba70d4867168d4e1c81d57ce0b887de82e6daaa1`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/ba70d4867168d4e1c81d57ce0b887de82e6daaa1) ([#636](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/636)): fix(android): share one billing connection between concurrent calls

- [`ba70d4867168d4e1c81d57ce0b887de82e6daaa1`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/ba70d4867168d4e1c81d57ce0b887de82e6daaa1) ([#636](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/636)): fix(android): report Google Play billing errors with their response code and debug message, and add the `PRODUCT_ALREADY_OWNED` and `PRODUCT_UNAVAILABLE` error codes

- [`b4e078f8310a42a93ab28ba6f7954b64ee1cd9a9`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/b4e078f8310a42a93ab28ba6f7954b64ee1cd9a9) ([#635](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/635)): fix(android): keep purchases delivered while no `purchaseProduct(...)` call is pending

- [`b4e078f8310a42a93ab28ba6f7954b64ee1cd9a9`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/b4e078f8310a42a93ab28ba6f7954b64ee1cd9a9) ([#635](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/635)): fix(android): look up the purchase again before `finishTransaction(...)` rejects with `TRANSACTION_NOT_FOUND` or `PENDING`

- [`ba70d4867168d4e1c81d57ce0b887de82e6daaa1`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/ba70d4867168d4e1c81d57ce0b887de82e6daaa1) ([#636](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/636)): fix(android): forget a purchase after `finishTransaction(...)` so a repeated call re-checks it with Google Play

- [`ba70d4867168d4e1c81d57ce0b887de82e6daaa1`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/ba70d4867168d4e1c81d57ce0b887de82e6daaa1) ([#636](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/636)): fix(android): reject `getProductsByIds(...)` when every product query fails instead of resolving with an empty list

- [`ba70d4867168d4e1c81d57ce0b887de82e6daaa1`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/ba70d4867168d4e1c81d57ce0b887de82e6daaa1) ([#636](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/636)): fix(android): reject a pending `purchaseProduct(...)` call when the billing connection is lost instead of blocking later purchases

- [`b4e078f8310a42a93ab28ba6f7954b64ee1cd9a9`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/b4e078f8310a42a93ab28ba6f7954b64ee1cd9a9) ([#635](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/635)): fix(android): reject `purchaseProduct(...)` with `PENDING` for a pending purchase instead of resolving with it

- [`b4e078f8310a42a93ab28ba6f7954b64ee1cd9a9`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/b4e078f8310a42a93ab28ba6f7954b64ee1cd9a9) ([#635](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/635)): fix(android): reject `purchaseProduct(...)` while another purchase is in progress instead of leaving the first call pending

- [`ba70d4867168d4e1c81d57ce0b887de82e6daaa1`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/ba70d4867168d4e1c81d57ce0b887de82e6daaa1) ([#636](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/636)): docs: state that `isConsumable` must not be set for subscriptions

- [`ba70d4867168d4e1c81d57ce0b887de82e6daaa1`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/ba70d4867168d4e1c81d57ce0b887de82e6daaa1) ([#636](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/636)): docs: correct the description of the `UNAVAILABLE` error code

## 0.4.0

### Minor Changes

- [`90ade7da6544c47384c0e3b7f5b121695bd4c79d`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/90ade7da6544c47384c0e3b7f5b121695bd4c79d) ([#584](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/584)): fix(android)!: acknowledge one-time purchases in `finishTransaction(...)` instead of consuming them and add the `isConsumable` option for consumables

### Patch Changes

- [`90ade7da6544c47384c0e3b7f5b121695bd4c79d`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/90ade7da6544c47384c0e3b7f5b121695bd4c79d) ([#584](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/584)): fix(android): reject `finishTransaction(...)` with `PENDING` for a purchase that is still pending

- [`90ade7da6544c47384c0e3b7f5b121695bd4c79d`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/90ade7da6544c47384c0e3b7f5b121695bd4c79d) ([#584](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/584)): fix(android): fall back to the purchase token as `Transaction.id` when Google Play assigns no order ID and accept the purchase token in `finishTransaction(...)`

## 0.3.12

### Patch Changes

- [`fb867cc328d7e6287a87a05f62c207141cbb4b5c`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/fb867cc328d7e6287a87a05f62c207141cbb4b5c) ([#559](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/559)): fix(ios): omit `verificationResult` for unverified transactions, exclude them from `getCurrentTransactions()` and reject `purchaseProduct(...)` with `VERIFICATION_FAILED`

## 0.3.11

### Patch Changes

- [`d31e7c2b33eeabfaf0635b84b39d069c549bf50c`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/d31e7c2b33eeabfaf0635b84b39d069c549bf50c) ([#555](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/555)): fix(ios): remove the SPM test target that made the published package unresolvable by SwiftPM

## 0.3.10

### Patch Changes

- [`7a0038d8bdfa0d87e89d2f0db578dffa47164a6b`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/7a0038d8bdfa0d87e89d2f0db578dffa47164a6b) ([#499](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/499)): feat: add `subscriptionOffers` and `subscriptionGroupId` to `Product`

## 0.3.9

### Patch Changes

- [`ae6d88433783c1fdabce08a841078bd4420ea906`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/ae6d88433783c1fdabce08a841078bd4420ea906) ([#434](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/434)): chore: declare package license

- [`cc425a124a9ae2967f9e7a564f1fbfd450dd6464`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/cc425a124a9ae2967f9e7a564f1fbfd450dd6464) ([#455](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/455)): chore: replace LICENSE with the new End User License Agreement (EULA). See https://capawesome.io/legal/eula/ for the current version.

## 0.3.8

### Patch Changes

- [`ed048350d3dd6652dc861248252310a38a29ffab`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/ed048350d3dd6652dc861248252310a38a29ffab) ([#452](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/452)): feat(ios): support monthly-with-12-month-commitment billing plans (iOS 26.4+)

## 0.3.7

### Patch Changes

- [`ae03cf50eb66ad15f91d922443cfb4e9c071ed8f`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/ae03cf50eb66ad15f91d922443cfb4e9c071ed8f) ([#406](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/406)): fix(android): AGP 9.0 no longer supports `proguard-android.txt`

## 0.3.6

### Patch Changes

- [`256f6a14d93d124e6f64ddb6e7a6baf8757baaf6`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/256f6a14d93d124e6f64ddb6e7a6baf8757baaf6) ([#404](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/404)): fix(android): fix NPE race condition in `onPurchasesUpdated`

## 0.3.5

### Patch Changes

- [`36fc667fc45657c5b2cd0339bc8df1cd34d1685c`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/36fc667fc45657c5b2cd0339bc8df1cd34d1685c) ([#401](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/401)): feat: add `basePlanId` and `offerId` to PurchaseProductOptions

## 0.3.4

### Patch Changes

- [`2e17c45db794e771ceaf53bc63772f1cf29699df`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/2e17c45db794e771ceaf53bc63772f1cf29699df) ([#388](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/388)): fix(android): return regular price instead of intro offer price

## 0.3.3

### Patch Changes

- [`4d5e8e9ebc9852f6a5f20420e4bc58d00855f0a8`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/4d5e8e9ebc9852f6a5f20420e4bc58d00855f0a8) ([#384](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/384)): feat: add `productCategory` option to filter products

- [`2f7890be70b88695ae3f7cfac6b0e7283f06acec`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/2f7890be70b88695ae3f7cfac6b0e7283f06acec) ([#382](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/382)): feat: add `getProductsByIds(...)` method

## 0.3.2

### Patch Changes

- [`1c5ccb7e2bd15ad991e92308fb69a8d5a96f5844`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/1c5ccb7e2bd15ad991e92308fb69a8d5a96f5844) ([#378](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/378)): feat: add transaction properties for IAP validation

- [`a63b313b65304738bc3fcd2aefdf12b7596c7b08`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/a63b313b65304738bc3fcd2aefdf12b7596c7b08) ([#381](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/381)): fix(android): ensure billing client is connected before checking availability

- [`cf5d58a3200afbdf0c359f787c6ff6417413fb35`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/cf5d58a3200afbdf0c359f787c6ff6417413fb35) ([#377](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/377)): feat(ios): add intro offer availability check for subscriptions

## 0.3.1

### Patch Changes

- [`39862f15e37714041bb82b2ca8346c3687bafe58`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/39862f15e37714041bb82b2ca8346c3687bafe58) ([#363](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/363)): feat: add `getProductById` method

## 0.3.0

### Minor Changes

- [`9b4b5a5f34bc17e87543f3ee24ec38c1a6df344d`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/9b4b5a5f34bc17e87543f3ee24ec38c1a6df344d) ([#353](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/353)): feat!: update to Capacitor 8 (see `BREAKING.md`)

- [`c0659be66863400d370b54d99c64e1ae4de484e6`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/c0659be66863400d370b54d99c64e1ae4de484e6) ([#355](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/355)): feat!: update dependencies to the latest versions (see `README.md`)

## 0.2.1

### Patch Changes

- [`ccd7ba0adc4dfb7e848f511c6a2920fcd635b3b3`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/ccd7ba0adc4dfb7e848f511c6a2920fcd635b3b3) ([#328](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/328)): feat: add Android support

## 0.2.0

### Minor Changes

- [`1cbf82f1fc4a77762d5329dc49a38b037bb1c74e`](https://github.com/capawesome-team/capacitor-plugins-sponsorware/commit/1cbf82f1fc4a77762d5329dc49a38b037bb1c74e) ([#191](https://github.com/capawesome-team/capacitor-plugins-sponsorware/pull/191)): Initial release 🎉
