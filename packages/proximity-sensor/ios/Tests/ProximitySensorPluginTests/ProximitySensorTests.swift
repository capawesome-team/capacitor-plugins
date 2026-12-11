import XCTest
@testable import ProximitySensorPlugin

class ProximitySensorTests: XCTestCase {

    func testIsAvailableResult() {
        let result = IsAvailableResult(available: true)
        let jsObject = result.toJSObject() as? [String: Any]

        XCTAssertEqual(true, jsObject?["isAvailable"] as? Bool)
        XCTAssertEqual(true, jsObject?["available"] as? Bool)
    }
}
