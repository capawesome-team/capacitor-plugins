import Foundation

public enum CustomError: Error {
    case appIdMissing
    case appIdInvalid
    case unknown
}

extension CustomError: LocalizedError {
    public var errorDescription: String? {
        switch self {
        case .appIdMissing:
            return NSLocalizedString("appId must be provided.", comment: "appIdMissing")
        case .appIdInvalid:
            return NSLocalizedString("appId is invalid.", comment: "appIdInvalid")
        case .unknown:
            return NSLocalizedString("An unknown error occurred.", comment: "unknown")
        }
    }
}
