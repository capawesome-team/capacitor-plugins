import Foundation
import Capacitor

@objc public class DownloadLatestBundleResult: NSObject, Result {
    let bundleId: String?
    let customProperties: [String: Any]?

    /// - Parameter bundle: The latest bundle on the device, or `nil` if there is no new bundle.
    init(bundle: CreateCheckResponse.Bundle?) {
        self.bundleId = bundle?.id
        self.customProperties = bundle?.customProperties
    }

    public func toJSObject() -> AnyObject {
        var result = JSObject()
        result["bundleId"] = bundleId == nil ? NSNull() : bundleId
        if let customProperties = JSTypes.coerceDictionaryToJSObject(customProperties) {
            result["customProperties"] = customProperties
        }
        return result as AnyObject
    }
}
