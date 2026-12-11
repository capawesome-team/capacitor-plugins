import Foundation
import Capacitor

@objc public class AuthorizeResult: NSObject, Result {
    let accessToken: String

    init(accessToken: String) {
        self.accessToken = accessToken
    }

    @objc public func toJSObject() -> AnyObject {
        var result = JSObject()
        result["accessToken"] = accessToken
        return result as AnyObject
    }
}
