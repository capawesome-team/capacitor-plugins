import Foundation

enum CustomError: Error {
    case backgroundColorInvalid
    case dataMissing
    case noBrowserOpen
    case scriptMissing
    case textColorInvalid
    case toolbarBackgroundColorInvalid
    case unavailable
    case urlInvalid
    case urlMissing

    var code: String? {
        switch self {
        case .noBrowserOpen:
            return "NO_BROWSER_OPEN"
        case .unavailable:
            return "UNAVAILABLE"
        default:
            return nil
        }
    }
}

extension CustomError: LocalizedError {
    public var errorDescription: String? {
        switch self {
        case .backgroundColorInvalid:
            return NSLocalizedString("backgroundColor must be a valid hex color code.", comment: "backgroundColorInvalid")
        case .dataMissing:
            return NSLocalizedString("data must be provided.", comment: "dataMissing")
        case .noBrowserOpen:
            return NSLocalizedString("No browser is currently open.", comment: "noBrowserOpen")
        case .scriptMissing:
            return NSLocalizedString("script must be provided.", comment: "scriptMissing")
        case .textColorInvalid:
            return NSLocalizedString("textColor must be a valid hex color code.", comment: "textColorInvalid")
        case .toolbarBackgroundColorInvalid:
            return NSLocalizedString("toolbarBackgroundColor must be a valid hex color code.", comment: "toolbarBackgroundColorInvalid")
        case .unavailable:
            return NSLocalizedString("This method is not available on this device.", comment: "unavailable")
        case .urlInvalid:
            return NSLocalizedString("url is invalid.", comment: "urlInvalid")
        case .urlMissing:
            return NSLocalizedString("url must be provided.", comment: "urlMissing")
        }
    }
}
