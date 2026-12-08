import Foundation

@objc public class DatetimePicker: NSObject {
    private let plugin: DatetimePickerPlugin
    private let config: DatetimePickerConfig

    private let waitForKeyboardCloseSeconds = 0.05

    init(plugin: DatetimePickerPlugin, config: DatetimePickerConfig) {
        self.plugin = plugin
        self.config = config
    }

    @objc public func present(_ options: PresentOptions, completion: @escaping (Date?, ErrorCode) -> Void) {
        switch options.mode {
        case "date":
            presentDatePicker(options, completion: completion)
        case "datetime":
            presentDatetimePicker(options, completion: completion)
        case "month":
            presentMonthPicker(options, completion: completion)
        case "time":
            presentTimePicker(options, completion: completion)
        default:
            // PresentOptions rejects every other mode.
            break
        }
    }

    private func closeKeyboard() {
        DispatchQueue.main.async {
            self.plugin.bridge?.viewController?.view.endEditing(true)
        }
    }

    private func getTheme(unconvertedTheme: String?) -> Theme {
        var overrideConfig: Theme?
        if let unconvertedTheme = unconvertedTheme {
            overrideConfig = DatetimePickerHelper.convertStringToTheme(unconvertedTheme)
        }
        var theme = self.config.theme
        if let overrideConfig = overrideConfig {
            theme = overrideConfig
        }
        return theme
    }

    private func presentDatePicker(_ options: PresentOptions, completion: @escaping (Date?, ErrorCode) -> Void) {
        closeKeyboard()
        DispatchQueue.main.asyncAfter(deadline: .now() + waitForKeyboardCloseSeconds) {
            RPicker.selectDate(title: "", cancelText: options.cancelButtonText, doneText: options.doneButtonText,
                               datePickerMode: .date, selectedDate: options.date, minDate: options.minDate, maxDate: options.maxDate,
                               locale: options.locale, theme: self.getTheme(unconvertedTheme: options.theme),
                               presenter: self.plugin.bridge?.viewController, completion: { (date, errorCode) in
                                completion(date, errorCode)
                               })
        }
    }

    private func presentDatetimePicker(_ options: PresentOptions, completion: @escaping (Date?, ErrorCode) -> Void) {
        closeKeyboard()
        DispatchQueue.main.asyncAfter(deadline: .now() + waitForKeyboardCloseSeconds) {
            RPicker.selectDate(title: "", cancelText: options.cancelButtonText, doneText: options.doneButtonText,
                               datePickerMode: .dateAndTime, selectedDate: options.date, minDate: options.minDate, maxDate: options.maxDate,
                               locale: options.locale, theme: self.getTheme(unconvertedTheme: options.theme), minuteInterval: options.minuteInterval,
                               presenter: self.plugin.bridge?.viewController, completion: { (date, errorCode) in
                                completion(date, errorCode)
                               })
        }
    }

    private func presentMonthPicker(_ options: PresentOptions, completion: @escaping (Date?, ErrorCode) -> Void) {
        closeKeyboard()
        DispatchQueue.main.asyncAfter(deadline: .now() + waitForKeyboardCloseSeconds) {
            MonthPicker.selectMonth(cancelText: options.cancelButtonText, doneText: options.doneButtonText, selectedDate: options.date,
                                    minDate: options.minDate, maxDate: options.maxDate, locale: options.locale,
                                    theme: self.getTheme(unconvertedTheme: options.theme), presenter: self.plugin.bridge?.viewController,
                                    completion: { (date, errorCode) in
                                        completion(date, errorCode)
                                    })
        }
    }

    private func presentTimePicker(_ options: PresentOptions, completion: @escaping (Date?, ErrorCode) -> Void) {
        closeKeyboard()
        DispatchQueue.main.asyncAfter(deadline: .now() + waitForKeyboardCloseSeconds) {
            RPicker.selectDate(title: "", cancelText: options.cancelButtonText, doneText: options.doneButtonText,
                               datePickerMode: .time, selectedDate: options.date, locale: options.locale, style: DatetimePickerStyle.wheel,
                               theme: self.getTheme(unconvertedTheme: options.theme), minuteInterval: options.minuteInterval,
                               presenter: self.plugin.bridge?.viewController, completion: { (date, errorCode) in
                                completion(date, errorCode)
                               })
        }
    }

    @objc public func cancel() {
        RPicker.cancel()
        MonthPicker.cancel()
    }
}
