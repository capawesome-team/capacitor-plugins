import Foundation
import Capacitor

@objc public class SignInOptions: NSObject {
    let nonce: String?

    init(_ call: CAPPluginCall) {
        self.nonce = call.getString("nonce")
    }
}
