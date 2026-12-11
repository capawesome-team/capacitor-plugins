import Foundation
import Capacitor

@objc public class FetchLatestBundleResult: NSObject, Result {
    private let artifactType: ArtifactType?
    private let bundleId: String?
    private let channel: String?
    private let checksum: String?
    private let customProperties: [String: Any]?
    private let downloadUrl: String?
    private let signature: String?

    init(_ response: CreateCheckResponse) {
        let bundle = response.bundle
        let selfHostedBundle = bundle?.url == nil ? nil : bundle
        self.artifactType = selfHostedBundle?.artifactType
        self.bundleId = bundle?.id
        self.channel = response.channelName
        self.checksum = selfHostedBundle?.checksum
        self.customProperties = bundle?.customProperties
        self.downloadUrl = selfHostedBundle?.url
        self.signature = selfHostedBundle?.signature
    }

    public func toJSObject() -> AnyObject {
        var result = JSObject()
        if artifactType == .manifest {
            result["artifactType"] = "manifest"
        } else if artifactType == .zip {
            result["artifactType"] = "zip"
        }
        result["bundleId"] = bundleId == nil ? NSNull() : bundleId
        if let channel = channel {
            result["channel"] = channel
        }
        if let checksum = checksum {
            result["checksum"] = checksum
        }
        if let customProperties = JSTypes.coerceDictionaryToJSObject(customProperties) {
            result["customProperties"] = customProperties
        }
        if let downloadUrl = downloadUrl {
            result["downloadUrl"] = downloadUrl
        }
        if let signature = signature {
            result["signature"] = signature
        }
        return result as AnyObject
    }
}
