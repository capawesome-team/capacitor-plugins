import XCTest
@testable import LiveUpdatePlugin

class LiveUpdateDeviceIdTests: XCTestCase {

    private let deviceIdKey = LiveUpdatePlugin.userDefaultsPrefix + ".deviceId"
    private let preferences = LiveUpdatePreferences()

    override func setUp() {
        super.setUp()
        UserDefaults.standard.removeObject(forKey: deviceIdKey)
    }

    func testGetDeviceIdKeepsIdentifierForVendorOfKnownInstallation() throws {
        let identifierForVendor = try XCTUnwrap(UIDevice.current.identifierForVendor?.uuidString.lowercased())
        preferences.setLastVersionCode("1")

        XCTAssertEqual(try getDeviceIdOfNewInstance(), identifierForVendor)
    }

    func testGetDeviceIdCreatesAndKeepsRandomIdOfNewInstallation() throws {
        let identifierForVendor = try XCTUnwrap(UIDevice.current.identifierForVendor?.uuidString.lowercased())
        preferences.setLastVersionCode(nil)

        let deviceId = try getDeviceIdOfNewInstance()

        XCTAssertNotNil(UUID(uuidString: deviceId))
        XCTAssertEqual(deviceId, deviceId.lowercased())
        XCTAssertNotEqual(deviceId, identifierForVendor)
        XCTAssertEqual(try getDeviceIdOfNewInstance(), deviceId)
    }

    private func getDeviceIdOfNewInstance() throws -> String {
        var deviceId: String?
        LiveUpdate(config: LiveUpdateConfig(), plugin: LiveUpdatePlugin()).getDeviceId { result, _ in
            deviceId = (result as? GetDeviceIdResult)?.deviceId
        }
        return try XCTUnwrap(deviceId)
    }
}
