import Foundation

@objc public class Localization: NSObject {
    let plugin: LocalizationPlugin

    init(plugin: LocalizationPlugin) {
        self.plugin = plugin
    }

    @objc public func getLocales(completion: @escaping (GetLocalesResult?, Error?) -> Void) {
        let locales = Locale.preferredLanguages.map { createLocaleResult(identifier: $0) }
        completion(GetLocalesResult(locales: locales), nil)
    }

    @objc public func getSettings(completion: @escaping (GetSettingsResult?, Error?) -> Void) {
        let timeZone = TimeZone.current.identifier
        let uses24HourClock = determineUses24HourClock()
        let firstDayOfWeek = convertToIsoDayOfWeek(Calendar.current.firstWeekday)
        let result = GetSettingsResult(timeZone: timeZone, uses24HourClock: uses24HourClock, firstDayOfWeek: firstDayOfWeek)
        completion(result, nil)
    }

    private func convertToIsoDayOfWeek(_ weekday: Int) -> Int {
        return ((weekday + 5) % 7) + 1
    }

    private func createLocaleResult(identifier: String) -> LocaleResult {
        let locale = Locale(identifier: identifier)
        let languageCode = locale.language.languageCode?.identifier
        let regionCode = locale.region?.identifier
        let currencyCode = locale.currency?.identifier
        let currencySymbol = locale.currencySymbol.flatMap { $0.isEmpty ? nil : $0 }
        let resolvedLanguageCode = languageCode ?? identifier
        return LocaleResult(
            languageTag: identifier,
            languageCode: resolvedLanguageCode,
            regionCode: regionCode,
            currencyCode: currencyCode,
            currencySymbol: currencySymbol,
            decimalSeparator: locale.decimalSeparator,
            groupingSeparator: locale.groupingSeparator,
            textDirection: resolveTextDirection(languageCode: resolvedLanguageCode),
            measurementSystem: resolveMeasurementSystem(locale: locale)
        )
    }

    private func determineUses24HourClock() -> Bool {
        guard let format = DateFormatter.dateFormat(fromTemplate: "j", options: 0, locale: Locale.current) else {
            return false
        }
        return !format.contains("a")
    }

    private func resolveMeasurementSystem(locale: Locale) -> String? {
        switch locale.measurementSystem {
        case .metric:
            return "metric"
        case .us:
            return "us"
        case .uk:
            return "uk"
        default:
            return nil
        }
    }

    private func resolveTextDirection(languageCode: String) -> String {
        return Locale.characterDirection(forLanguage: languageCode) == .rightToLeft ? "rtl" : "ltr"
    }
}
