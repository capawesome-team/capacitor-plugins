import XCTest
@testable import LiveUpdatePlugin

class LiveUpdateAppTests: XCTestCase {
    func testRequireValidAppIdRejectsEveryValueThatIsNoUuid() {
        XCTAssertNoThrow(try LiveUpdateApp.requireValidAppId("00000000-0000-0000-0000-000000000001"))

        XCTAssertThrowsError(try LiveUpdateApp.requireValidAppId(".."))
        XCTAssertThrowsError(try LiveUpdateApp.requireValidAppId("a/b"))
        XCTAssertThrowsError(try LiveUpdateApp.requireValidAppId("00000000-0000-0000-0000-000000000001/.."))
    }
}
