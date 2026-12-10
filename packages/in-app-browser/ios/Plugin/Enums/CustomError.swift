import Foundation

enum CustomError: Error {
    case backgroundColorInvalid
    case browserNotFound
    case dataMissing
    case noBrowserOpen
    case scriptMissing
    case textColorInvalid
    case toolbarBackgroundColorInvalid
    case urlInvalid
    case urlMissing

    var code: String? {
        switch self {
        case .browserNotFound:
            return "BROWSER_NOT_FOUND"
        case .noBrowserOpen:
            return "NO_BROWSER_OPEN"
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
        case .browserNotFound:
            return NSLocalizedString("No app was found on the device that can open the URL.", comment: "browserNotFound")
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
        case .urlInvalid:
            return NSLocalizedString("url is invalid.", comment: "urlInvalid")
        case .urlMissing:
            return NSLocalizedString("url must be provided.", comment: "urlMissing")
        }
    }
}
