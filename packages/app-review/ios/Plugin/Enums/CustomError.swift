import Foundation

public enum CustomError: Error {
    case appIdMissing
    case appIdInvalid
    case unavailable
    case unknown

    var code: String? {
        switch self {
        case .appIdMissing:
            return nil
        case .appIdInvalid:
            return nil
        case .unavailable:
            return "UNAVAILABLE"
        case .unknown:
            return nil
        }
    }
}

extension CustomError: LocalizedError {
    public var errorDescription: String? {
        switch self {
        case .appIdMissing:
            return NSLocalizedString("appId must be provided.", comment: "appIdMissing")
        case .appIdInvalid:
            return NSLocalizedString("appId is invalid.", comment: "appIdInvalid")
        case .unavailable:
            return NSLocalizedString("This method is not available on this device.", comment: "unavailable")
        case .unknown:
            return NSLocalizedString("An unknown error occurred.", comment: "unknown")
        }
    }
}
