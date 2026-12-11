import XCTest
import Capacitor
@testable import LiveUpdatePlugin

class FetchLatestBundleResultTests: XCTestCase {
    private static let downloadFields = ["artifactType", "checksum", "downloadUrl", "signature"]

    func testToJSObjectCarriesDownloadFieldsOnlyForSelfHostedBundle() throws {
        let selfHostedBundle: [String: Any] = [
            "id": "bundle-1",
            "artifactType": "zip",
            "url": "https://downloads.example.org/bundles/1.0.0.zip",
            "checksum": "abc123",
            "signature": "c2lnbmF0dXJl"
        ]
        let cloudBundle: [String: Any] = [
            "id": "bundle-2",
            "artifactType": "zip",
            "legacyUrl": "https://legacy.example.com/bundles/bundle-2.zip",
            "urlTemplate": "https://files.example.com/artifacts/{checksum}",
            "checksum": "def456",
            "signature": "c2lnbmF0dXJl"
        ]

        let selfHostedResult = try XCTUnwrap(FetchLatestBundleResult(try parseAvailableResponse(selfHostedBundle)).toJSObject() as? JSObject)
        let cloudResult = try XCTUnwrap(FetchLatestBundleResult(try parseAvailableResponse(cloudBundle)).toJSObject() as? JSObject)

        XCTAssertEqual(selfHostedResult["artifactType"] as? String, "zip")
        XCTAssertEqual(selfHostedResult["checksum"] as? String, "abc123")
        XCTAssertEqual(selfHostedResult["downloadUrl"] as? String, "https://downloads.example.org/bundles/1.0.0.zip")
        XCTAssertEqual(selfHostedResult["signature"] as? String, "c2lnbmF0dXJl")
        XCTAssertEqual(cloudResult["bundleId"] as? String, "bundle-2")
        for field in Self.downloadFields {
            XCTAssertNil(cloudResult[field], field)
        }
    }

    private func parseAvailableResponse(_ bundle: [String: Any]) throws -> CreateCheckResponse {
        let body = try JSONSerialization.data(withJSONObject: ["result": "available", "bundle": bundle])
        return try CreateCheckResponse.parse(statusCode: 200, retryAfter: nil, body: String(bytes: body, encoding: .utf8))
    }
}
