import Foundation
import Capacitor
import SuperwallKit

@objc public class ConfigureOptions: NSObject {
    let apiKey: String
    let options: SuperwallOptions?

    init(_ call: CAPPluginCall) throws {
        self.apiKey = try ConfigureOptions.getApiKeyFromCall(call)
        self.options = ConfigureOptions.buildSuperwallOptions(ConfigureOptions.getOptionsFromCall(call))
    }

    private static func applyLoggingOptions(_ source: JSObject, to options: SuperwallOptions) {
        if let levelStr = source["level"] as? String {
            options.logging.level = parseLogLevel(levelStr)
        }

        if let scopesArray = source["scopes"] as? [String], !scopesArray.isEmpty {
            let scopes = parseLogScopes(scopesArray)
            if !scopes.isEmpty {
                options.logging.scopes = scopes
            }
        }
    }

    private static func applyPaywallOptions(_ source: JSObject, to options: SuperwallOptions) {
        if let isHapticFeedbackEnabled = source["isHapticFeedbackEnabled"] as? Bool {
            options.paywalls.isHapticFeedbackEnabled = isHapticFeedbackEnabled
        }

        if let shouldShowPurchaseFailureAlert = source["shouldShowPurchaseFailureAlert"] as? Bool {
            options.paywalls.shouldShowPurchaseFailureAlert = shouldShowPurchaseFailureAlert
        }

        if let shouldPreload = source["shouldPreload"] as? Bool {
            options.paywalls.shouldPreload = shouldPreload
        }

        if let automaticallyDismiss = source["automaticallyDismiss"] as? Bool {
            options.paywalls.automaticallyDismiss = automaticallyDismiss
        }
    }

    private static func buildSuperwallOptions(_ optionsObject: JSObject?) -> SuperwallOptions? {
        guard let optionsObject = optionsObject else {
            return nil
        }

        let superwallOptions = SuperwallOptions()

        if let paywallsObj = optionsObject["paywalls"] as? JSObject {
            applyPaywallOptions(paywallsObj, to: superwallOptions)
        }

        if let loggingObj = optionsObject["logging"] as? JSObject {
            applyLoggingOptions(loggingObj, to: superwallOptions)
        }

        if let networkEnvStr = optionsObject["networkEnvironment"] as? String {
            superwallOptions.networkEnvironment = parseNetworkEnvironment(networkEnvStr)
        }

        if let localeIdentifier = optionsObject["localeIdentifier"] as? String {
            superwallOptions.localeIdentifier = localeIdentifier
        }

        return superwallOptions
    }

    private static func getApiKeyFromCall(_ call: CAPPluginCall) throws -> String {
        guard let apiKey = call.getString("apiKey") else {
            throw CustomError.apiKeyMissing
        }
        return apiKey
    }

    private static func getOptionsFromCall(_ call: CAPPluginCall) -> JSObject? {
        return call.getObject("options")
    }

    private static func parseLogLevel(_ value: String) -> LogLevel {
        switch value {
        case "DEBUG":
            return .debug
        case "INFO":
            return .info
        case "WARN":
            return .warn
        case "ERROR":
            return .error
        default:
            return .warn
        }
    }

    private static func parseLogScopes(_ values: [String]) -> Set<LogScope> {
        var scopes: Set<LogScope> = []
        for scopeStr in values {
            switch scopeStr {
            case "ALL":
                scopes.insert(.all)
            case "ANALYTICS":
                scopes.insert(.analytics)
            case "CONFIG":
                scopes.insert(.configManager)
            case "EVENTS":
                scopes.insert(.paywallEvents)
            case "PAYWALLS":
                scopes.insert(.paywallPresentation)
            case "PURCHASES":
                scopes.insert(.productsManager)
            default:
                break
            }
        }
        return scopes
    }

    private static func parseNetworkEnvironment(_ value: String) -> SuperwallOptions.NetworkEnvironment {
        switch value {
        case "RELEASE":
            return .release
        case "DEVELOPER":
            return .developer
        default:
            return .release
        }
    }
}
