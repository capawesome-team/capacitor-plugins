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
}
