import Foundation
import Capacitor

@objc public class PresentOptions: NSObject {
    let cancelButtonText: String
    let date: Date
    let doneButtonText: String
    let format: String
    let locale: Locale?
    let maxDate: Date?
    let minDate: Date?
    let minuteInterval: Int
    let mode: String
    let theme: String?

    init(_ call: CAPPluginCall) throws {
        let format = call.getString("format") ?? "yyyy-MM-dd'T'HH:mm:ss.sss'Z'"
        self.cancelButtonText = call.getString("cancelButtonText", "Cancel")
        self.doneButtonText = call.getString("doneButtonText", "Ok")
        self.format = format
        self.locale = PresentOptions.getLocaleFromCall(call)
        self.minuteInterval = call.getInt("minuteInterval", 1)
        self.theme = call.getString("theme")
        self.date = PresentOptions.getDateFromCall(call, format: format)
        self.minDate = PresentOptions.getMinDateFromCall(call, format: format)
        self.maxDate = PresentOptions.getMaxDateFromCall(call, format: format)
        self.mode = try PresentOptions.getModeFromCall(call)
    }

    private static func getDateFromCall(_ call: CAPPluginCall, format: String) -> Date {
        guard let value = call.getString("value") else {
            return Date()
        }
        return DatetimePickerHelper.convertStringToDate(format, value) ?? Date()
    }

    private static func getLocaleFromCall(_ call: CAPPluginCall) -> Locale? {
        guard let locale = call.getString("locale") else {
            return nil
        }
        return DatetimePickerHelper.convertStringToLocale(locale)
    }

    private static func getMaxDateFromCall(_ call: CAPPluginCall, format: String) -> Date? {
        guard let max = call.getString("max") else {
            return nil
        }
        return DatetimePickerHelper.convertStringToDate(format, max)
    }

    private static func getMinDateFromCall(_ call: CAPPluginCall, format: String) -> Date? {
        guard let min = call.getString("min") else {
            return nil
        }
        return DatetimePickerHelper.convertStringToDate(format, min)
    }

    private static func getModeFromCall(_ call: CAPPluginCall) throws -> String {
        let mode = call.getString("mode", "datetime")
        guard ["date", "datetime", "month", "time"].contains(mode) else {
            throw CustomError.modeInvalid
        }
        return mode
    }
}
