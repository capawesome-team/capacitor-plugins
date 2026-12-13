import XCTest
@testable import LiveUpdatePlugin

class LiveUpdateIonicPreferencesTests: XCTestCase {
    private let appId = "00000000-0000-0000-0000-000000000001"
    private let otherAppId = "00000000-0000-0000-0000-000000000002"
    private let suiteName = "LiveUpdateIonicPreferencesTests"
    private var userDefaults: UserDefaults!
    private var preferences: LiveUpdateIonicPreferences!

    override func setUp() {
        super.setUp()
        UserDefaults().removePersistentDomain(forName: suiteName)
        userDefaults = UserDefaults(suiteName: suiteName)
        preferences = LiveUpdateIonicPreferences(userDefaults: userDefaults, appId: appId)
    }

    override func tearDown() {
        UserDefaults().removePersistentDomain(forName: suiteName)
        super.tearDown()
    }

    func testGetLegacyBundleIdsReturnsBundlesOfOwnAppIdOnly() {
        userDefaults.set("bundle-1", forKey: "CapawesomeLiveUpdateIonicProvider.lastSyncedBundleId.\(appId)")
        userDefaults.set(["bundle-2"], forKey: "CapawesomeLiveUpdateIonicProvider.supersededBundleIds.\(appId)")
        userDefaults.set("bundle-3", forKey: "CapawesomeLiveUpdateIonicProvider.lastSyncedBundleId.\(appId).production")
        userDefaults.set(["bundle-4"], forKey: "CapawesomeLiveUpdateIonicProvider.supersededBundleIds.\(appId).production")
        userDefaults.set("bundle-5", forKey: "CapawesomeLiveUpdateIonicProvider.lastSyncedBundleId.\(otherAppId)")
        userDefaults.set(["bundle-6"], forKey: "CapawesomeLiveUpdateIonicProvider.supersededBundleIds.\(otherAppId).production")

        XCTAssertEqual(preferences.getLegacyBundleIds(), ["bundle-1", "bundle-2", "bundle-3", "bundle-4"])
    }
}
