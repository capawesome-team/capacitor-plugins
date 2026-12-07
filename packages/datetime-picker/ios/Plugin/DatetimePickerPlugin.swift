import Foundation
import Capacitor

/**
 * Please read the Capacitor iOS Plugin Development Guide
 * here: https://capacitorjs.com/docs/plugins/ios
 */
@objc(DatetimePickerPlugin)
public class DatetimePickerPlugin: CAPPlugin, CAPBridgedPlugin {
    public let identifier = "DatetimePickerPlugin"
    public let jsName = "DatetimePicker"
    public let pluginMethods: [CAPPluginMethod] = [
        CAPPluginMethod(name: "cancel", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "present", returnType: CAPPluginReturnPromise)
    ]
    public let errorPickerCanceled = "The picker was canceled."
    public let errorPickerDismissed = "The picker was dismissed."
    public let errorPickerUnavailable = "The picker could not be presented."
    public let errorCodeCanceled = "canceled"
    public let errorCodeDismissed = "dismissed"

    private var implementation: DatetimePicker?

    override public func load() {
        let config = getDatetimePickerConfig()
        implementation = DatetimePicker(plugin: self, config: config)
    }

    @objc func present(_ call: CAPPluginCall) {
        do {
            let options = try PresentOptions(call)

            let completion: (Date?, ErrorCode) -> Void = { (date, errorCode) in
                switch errorCode {
                case .canceled:
                    call.reject(self.errorPickerCanceled, self.errorCodeCanceled, nil, nil)
                    return
                case .dismissed:
                    call.reject(self.errorPickerDismissed, self.errorCodeDismissed, nil, nil)
                    return
                case .unavailable:
                    call.reject(self.errorPickerUnavailable)
                    return
                case .none:
                    var value: String?
                    if let date = date {
                        value = DatetimePickerHelper.convertDateToString(options.format, date)
                    }
                    var result = JSObject()
                    result["value"] = value
                    call.resolve(result)
                }
            }

            implementation?.present(options, completion: completion)
        } catch {
            call.reject(error.localizedDescription)
        }
    }

    @objc func cancel(_ call: CAPPluginCall) {
        implementation?.cancel()
        call.resolve()
    }

    private func getDatetimePickerConfig() -> DatetimePickerConfig {
        var config = DatetimePickerConfig()

        if let theme = getConfig().getString("theme") {
            if let convertedTheme = DatetimePickerHelper.convertStringToTheme(theme) {
                config.theme = convertedTheme
            }
        }

        return config
    }
}
