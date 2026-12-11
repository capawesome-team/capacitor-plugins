import Foundation

public enum CustomError: Error {
    case appIdMissing
    case appIdInvalid
    case appStoreNotOpened
    case unknown
}

extension CustomError: LocalizedError {
    public var errorDescription: String? {
        switch self {
        case .appIdMissing:
            return NSLocalizedString("appId must be provided.", comment: "appIdMissing")
        case .appIdInvalid:
            return NSLocalizedString("appId is invalid.", comment: "appIdInvalid")
        case .appStoreNotOpened:
            return NSLocalizedString("The App Store page could not be opened.", comment: "appStoreNotOpened")
        case .unknown:
            return NSLocalizedString("An unknown error occurred.", comment: "unknown")
        }
    }
}
