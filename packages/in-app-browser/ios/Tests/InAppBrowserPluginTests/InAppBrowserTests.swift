import XCTest
@testable import InAppBrowserPlugin

class InAppBrowserTests: XCTestCase {

    func testParseColor() {
        XCTAssertNotNil(InAppBrowserHelper.parseColor("#008080"))
        XCTAssertNil(InAppBrowserHelper.parseColor("teal"))
    }
}
