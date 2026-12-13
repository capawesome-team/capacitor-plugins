import Foundation
import Capacitor

@objc public class FetchLatestBundleOptions: NSObject {
    private var channel: String?

    convenience init(_ call: CAPPluginCall) {
        self.init(channel: call.getString("channel"))
    }

    init(channel: String?) {
        self.channel = channel
    }

    func getChannel() -> String? {
        return channel
    }
}
