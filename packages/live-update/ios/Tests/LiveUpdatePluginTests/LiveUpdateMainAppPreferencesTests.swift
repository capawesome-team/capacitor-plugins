import XCTest
import Capacitor
@testable import LiveUpdatePlugin

class LiveUpdateMainAppPreferencesTests: XCTestCase {
    private let blockedBundleIdsKey = LiveUpdatePlugin.userDefaultsPrefix + ".blockedBundleIds"
    private let bundlesDirectoryUrl = URL(fileURLWithPath: "/bundles")
    private let pendingFailureKey = LiveUpdatePlugin.userDefaultsPrefix + ".pendingFailure"
    private let previousBundleIdKey = LiveUpdatePlugin.userDefaultsPrefix + ".previousBundleIdKey"
    private let serverBasePathKey = "serverBasePath"

    override func setUp() {
        super.setUp()
        removeStoredValues()
    }

    override func tearDown() {
        removeStoredValues()
        super.tearDown()
    }

    func testBundleIdIsCapacitorServerBasePath() {
        let preferences = LiveUpdateMainAppPreferences(userDefaults: .standard, bundlesDirectoryUrl: bundlesDirectoryUrl)

        preferences.setBundleId("bundle-1")
        XCTAssertEqual(KeyValueStore.standard[serverBasePathKey, as: String.self], "/bundles/bundle-1")
        XCTAssertEqual(preferences.getBundleId(), "bundle-1")

        preferences.setBundleId(nil)
        XCTAssertEqual(KeyValueStore.standard[serverBasePathKey, as: String.self], "")
        XCTAssertNil(preferences.getBundleId())
    }

    func testPreviousBundleBlockedBundlesAndPendingFailureAreOldKeys() throws {
        let preferences = LiveUpdateMainAppPreferences(userDefaults: .standard, bundlesDirectoryUrl: bundlesDirectoryUrl)
        let failure = UpdateFailure(appId: "00000000-0000-0000-0000-000000000001", bundleId: "bundle-1", reason: .readinessTimedOut)

        UserDefaults.standard.set("bundle-1", forKey: previousBundleIdKey)
        UserDefaults.standard.set("bundle-2,bundle-3", forKey: blockedBundleIdsKey)
        UserDefaults.standard.set(try JSONEncoder().encode(failure), forKey: pendingFailureKey)
        XCTAssertEqual(preferences.getPreviousBundleId(), "bundle-1")
        XCTAssertEqual(preferences.getBlockedBundleIds(), ["bundle-2", "bundle-3"])
        XCTAssertEqual(preferences.getPendingFailure(), failure)

        preferences.setPreviousBundleId("bundle-4")
        preferences.addBlockedBundleId("bundle-4")
        preferences.removeReportedFailure(failure)
        XCTAssertEqual(UserDefaults.standard.string(forKey: previousBundleIdKey), "bundle-4")
        XCTAssertEqual(UserDefaults.standard.string(forKey: blockedBundleIdsKey), "bundle-2,bundle-3,bundle-4")
        XCTAssertNil(UserDefaults.standard.data(forKey: pendingFailureKey))

        preferences.trySetPendingFailure(failure)
        XCTAssertNotNil(UserDefaults.standard.data(forKey: pendingFailureKey))

        preferences.clearBlockedBundleIds()
        XCTAssertNil(UserDefaults.standard.string(forKey: blockedBundleIdsKey))
    }

    private func removeStoredValues() {
        for key in [blockedBundleIdsKey, pendingFailureKey, previousBundleIdKey] {
            UserDefaults.standard.removeObject(forKey: key)
        }
        try? KeyValueStore.standard.delete(serverBasePathKey)
    }
}
