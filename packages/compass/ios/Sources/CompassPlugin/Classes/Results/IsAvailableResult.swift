import Foundation
import Capacitor

@objc public class IsAvailableResult: NSObject, Result {
    private let available: Bool

    init(available: Bool) {
        self.available = available
    }

    @objc public func toJSObject() -> AnyObject {
        var result = JSObject()
        result["isAvailable"] = available
        result["available"] = available
        return result as AnyObject
    }
}
