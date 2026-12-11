import XCTest
@testable import LiveUpdatePlugin

/// Runs the shared JSON files of `protocol-test-cases/`. The test target reaches the folder through a symlink and copies it into the
/// test bundle, because a Swift package cannot take resources from outside its target folder and macOS does not let the simulator
/// read protected folders of the host such as `~/Documents`.
class ProtocolTestCasesTests: XCTestCase {
    private static let testCasesDirectory = Bundle.module.bundleURL
        .appendingPathComponent("protocol-test-cases")

    func testCheckRequest() throws {
        for testCase in try loadCases("check-request.json") as [[String: Any]] {
            let input = try XCTUnwrap(testCase["input"] as? [String: Any])
            let body = try JSONSerialization.jsonObject(with: JSONEncoder().encode(buildCreateCheckRequest(input)))
            XCTAssertEqual(body as? NSDictionary, testCase["expectedBody"] as? NSDictionary, name(of: testCase))
        }
    }

    func testCheckResponse() throws {
        for testCase in try loadCases("check-response.json") as [[String: Any]] {
            let statusCode = try XCTUnwrap(testCase["statusCode"] as? Int)
            let retryAfter = testCase["retryAfter"] as? String
            let body = try readBody(testCase)
            let parse = { try CreateCheckResponse.parse(statusCode: statusCode, retryAfter: retryAfter, body: body) }
            if let expectedError = testCase["expectedError"] as? String {
                XCTAssertThrowsError(try parse(), name(of: testCase)) { error in
                    XCTAssertEqual((error as? CustomError)?.code, expectedError, name(of: testCase))
                }
            } else {
                let response = try parse()
                let expected = try XCTUnwrap(testCase["expected"] as? [String: Any])
                XCTAssertEqual(serialize(response) as NSDictionary, expected as NSDictionary, name(of: testCase))
            }
        }
    }

    func testCheckResponseDownloadUrl() throws {
        for testCase in try loadCases("check-response.json") as [[String: Any]] {
            guard let expected = testCase["expected"] as? [String: Any], let expectedBundle = expected["bundle"] as? [String: Any] else {
                continue
            }
            let statusCode = try XCTUnwrap(testCase["statusCode"] as? Int)
            let response = try CreateCheckResponse.parse(statusCode: statusCode, retryAfter: testCase["retryAfter"] as? String,
                                                         body: try readBody(testCase))
            let bundle = try XCTUnwrap(response.bundle, name(of: testCase))

            let options = DownloadBundleOptions(bundle: bundle, appId: "test-app")

            let expectedUrl = expectedBundle["url"] as? String ?? expectedBundle["legacyUrl"] as? String
            XCTAssertEqual(options.getUrl(), expectedUrl, name(of: testCase))
        }
    }

    func testUrlTemplate() throws {
        for testCase in try loadCases("url-template.json") as [[String: Any]] {
            let template = UrlTemplate(value: try XCTUnwrap(testCase["urlTemplate"] as? String))
            let fileUrl = template.buildFileUrl(checksum: try XCTUnwrap(testCase["checksum"] as? String))
            XCTAssertEqual(fileUrl, testCase["expectedUrl"] as? String, name(of: testCase))
        }
    }

    func testManifestParse() throws {
        let cases = try loadCases("manifest.json") as [String: Any]
        for testCase in try XCTUnwrap(cases["parse"] as? [[String: Any]]) {
            let text = try XCTUnwrap(testCase["text"] as? String)
            let manifest = Manifest.parse(Data(text.utf8))
            let items = manifest.map { $0.items.map(serialize) as NSArray }
            XCTAssertEqual(items, testCase["expectedItems"] as? NSArray, name(of: testCase))
        }
    }

    func testManifestFirstHrefsByChecksum() throws {
        let cases = try loadCases("manifest.json") as [String: Any]
        for testCase in try XCTUnwrap(cases["plan"] as? [[String: Any]]) {
            let currentManifest = try (testCase["currentItems"] as? [Any]).map(buildManifest)
            let latestManifest = try buildManifest(XCTUnwrap(testCase["latestItems"] as? [Any]))
            let checksumsByHref = Dictionary(uniqueKeysWithValues: latestManifest.items.map { ($0.href, $0.checksum) })
            let hrefsByChecksum = currentManifest?.mapFirstHrefsByChecksum() ?? [:]
            let expected = try XCTUnwrap(testCase["expected"] as? [String: Any])
            for copy in try XCTUnwrap(expected["copy"] as? [[String: String]]) {
                let checksum = try XCTUnwrap(checksumsByHref[XCTUnwrap(copy["to"])], name(of: testCase))
                XCTAssertEqual(hrefsByChecksum[checksum], copy["from"], name(of: testCase))
            }
        }
    }

    private func buildCreateCheckRequest(_ input: [String: Any]) throws -> CreateCheckRequest {
        let failure = try (input["failure"] as? [String: Any]).map { failure in
            CreateCheckRequest.Failure(
                bundleId: try XCTUnwrap(failure["bundleId"] as? String),
                reason: try XCTUnwrap(FailureReason(rawValue: XCTUnwrap(failure["reason"] as? String)))
            )
        }
        return CreateCheckRequest(
            appVersionCode: try XCTUnwrap(input["appVersionCode"] as? String),
            appVersionName: try XCTUnwrap(input["appVersionName"] as? String),
            bundleId: input["bundleId"] as? String,
            channelName: input["channelName"] as? String,
            customId: input["customId"] as? String,
            deviceId: try XCTUnwrap(input["deviceId"] as? String),
            failure: failure,
            osVersion: try XCTUnwrap(input["osVersion"] as? String),
            platform: try XCTUnwrap(input["platform"] as? String),
            pluginVersion: try XCTUnwrap(input["pluginVersion"] as? String),
            runtime: try XCTUnwrap(input["runtime"] as? String)
        )
    }

    private func buildManifest(_ items: [Any]) throws -> Manifest {
        return try XCTUnwrap(Manifest.parse(JSONSerialization.data(withJSONObject: items)))
    }

    private func loadCases<T>(_ fileName: String) throws -> T {
        let data = try Data(contentsOf: Self.testCasesDirectory.appendingPathComponent(fileName))
        return try XCTUnwrap(JSONSerialization.jsonObject(with: data) as? T, fileName)
    }

    private func name(of testCase: [String: Any]) -> String {
        return testCase["name"] as? String ?? "unnamed case"
    }

    private func readBody(_ testCase: [String: Any]) throws -> String? {
        if let rawBody = testCase["rawBody"] as? String {
            return rawBody
        }
        guard let body = testCase["body"] else {
            return nil
        }
        return String(bytes: try JSONSerialization.data(withJSONObject: body), encoding: .utf8)
    }

    private func serialize(_ item: ManifestItem) -> [String: Any] {
        return ["href": item.href, "checksum": item.checksum, "sizeInBytes": item.sizeInBytes]
    }

    private func serialize(_ response: CreateCheckResponse) -> [String: Any] {
        return [
            "result": response.result?.rawValue ?? NSNull(),
            "reason": response.reason ?? NSNull(),
            "channelName": response.channelName ?? NSNull(),
            "bundle": response.bundle.map(serialize) ?? NSNull(),
            "retryAfterMs": response.retryAfterMs ?? NSNull()
        ]
    }

    private func serialize(_ bundle: CreateCheckResponse.Bundle) -> [String: Any] {
        return [
            "id": bundle.id,
            "artifactType": bundle.artifactType.rawValue,
            "url": bundle.url ?? NSNull(),
            "legacyUrl": bundle.legacyUrl ?? NSNull(),
            "urlTemplate": bundle.urlTemplate?.value ?? NSNull(),
            "checksum": bundle.checksum ?? NSNull(),
            "signature": bundle.signature ?? NSNull(),
            "customProperties": bundle.customProperties ?? NSNull()
        ]
    }
}
