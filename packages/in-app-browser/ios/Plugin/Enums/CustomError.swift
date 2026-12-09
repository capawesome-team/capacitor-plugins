import Foundation

enum CustomError: Error {
    case backgroundColorInvalid
    case colorInvalid
    case dataMissing
    case noBrowserOpen
    case scriptMissing
    case toolbarColorInvalid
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
        case .colorInvalid:
            return NSLocalizedString("color must be a valid hex color code.", comment: "colorInvalid")
        case .dataMissing:
            return NSLocalizedString("data must be provided.", comment: "dataMissing")
        case .noBrowserOpen:
            return NSLocalizedString("No browser is currently open.", comment: "noBrowserOpen")
        case .scriptMissing:
            return NSLocalizedString("script must be provided.", comment: "scriptMissing")
        case .toolbarColorInvalid:
            return NSLocalizedString("toolbarColor must be a valid hex color code.", comment: "toolbarColorInvalid")
        case .unavailable:
            return NSLocalizedString("This method is not available on this device.", comment: "unavailable")
        case .urlInvalid:
            return NSLocalizedString("url is invalid.", comment: "urlInvalid")
        case .urlMissing:
            return NSLocalizedString("url must be provided.", comment: "urlMissing")
        }
    }
}
