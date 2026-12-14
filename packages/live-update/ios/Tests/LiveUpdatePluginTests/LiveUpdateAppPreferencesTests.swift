import XCTest
@testable import LiveUpdatePlugin

class LiveUpdateAppPreferencesTests: XCTestCase {
    private let appId = "00000000-0000-0000-0000-000000000001"
    private let suiteName = "LiveUpdateAppPreferencesTests"
    private var userDefaults: UserDefaults!
    private var preferences: LiveUpdateAppPreferences!

    override func setUp() {
        super.setUp()
        UserDefaults().removePersistentDomain(forName: suiteName)
        userDefaults = UserDefaults(suiteName: suiteName)
        preferences = LiveUpdateAppPreferences(userDefaults: userDefaults, name: appId)
    }

    override func tearDown() {
        UserDefaults().removePersistentDomain(forName: suiteName)
        super.tearDown()
    }

    func testGetBundleIdReturnsNilForUnreadableRecord() {
        let key = "capawesome_capacitor_live_update_apps_\(appId)"

        userDefaults.set(Data("not a record".utf8), forKey: key)
        XCTAssertNil(preferences.getBundleId())

        userDefaults.set(Data(#"{"version":2,"bundleId":"bundle-1"}"#.utf8), forKey: key)
        XCTAssertNil(preferences.getBundleId())
    }

    func testResetBundleIdIfNativeVersionChangedRemovesBundleOnlyIfVersionChanged() {
        preferences.resetBundleIdIfNativeVersionChanged(nativeVersion: "1.0.0 (1)")
        preferences.setBundleId("bundle-1")
        preferences.trySetPendingFailure(UpdateFailure(appId: appId, bundleId: "bundle-2", reason: .readinessTimedOut))
        XCTAssertEqual(preferences.getBundleId(), "bundle-1")

        preferences.resetBundleIdIfNativeVersionChanged(nativeVersion: "1.0.0 (1)")
        XCTAssertEqual(preferences.getBundleId(), "bundle-1")

        preferences.resetBundleIdIfNativeVersionChanged(nativeVersion: "1.0.1 (2)")
        XCTAssertNil(preferences.getBundleId())
    }

    func testTrySetSignatureVerificationFailureReplacesFailureAndKeepsOtherFieldsOfRecordWithoutIt() {
        let key = "capawesome_capacitor_live_update_apps_\(appId)"
        let recordOfVersion900 = #"{"version":1,"blockedBundleIds":["bundle-0"],"bundleId":"bundle-1","pendingFailure":{"appId":"\#(appId)","bundleId":"bundle-2","reason":"readiness_timed_out"},"previousBundleId":"bundle-2"}"#
        userDefaults.set(Data(recordOfVersion900.utf8), forKey: key)
        XCTAssertNil(preferences.getSignatureVerificationFailure())

        preferences.trySetSignatureVerificationFailure(SignatureVerificationFailure(bundleId: "bundle-3", publicKey: "key-1"))
        preferences.trySetSignatureVerificationFailure(SignatureVerificationFailure(bundleId: "bundle-4", publicKey: "key-2"))
        XCTAssertEqual(preferences.getSignatureVerificationFailure(), SignatureVerificationFailure(bundleId: "bundle-4", publicKey: "key-2"))
        XCTAssertEqual(preferences.getBlockedBundleIds(), ["bundle-0"])
        XCTAssertEqual(preferences.getBundleId(), "bundle-1")
        XCTAssertEqual(preferences.getPendingFailure(), UpdateFailure(appId: appId, bundleId: "bundle-2", reason: .readinessTimedOut))
        XCTAssertEqual(preferences.getPreviousBundleId(), "bundle-2")
    }
}
