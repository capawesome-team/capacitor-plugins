import Foundation

enum CustomError: Error {
    case unavailable
    case urlMissing

    var code: String? {
        switch self {
        case .unavailable:
            return "UNAVAILABLE"
        case .urlMissing:
            return nil
        }
    }
}

extension CustomError: LocalizedError {
    public var errorDescription: String? {
        switch self {
        case .unavailable:
            return NSLocalizedString("This method is not available on this device.", comment: "unavailable")
        case .urlMissing:
            return NSLocalizedString("url must be provided.", comment: "urlMissing")
        }
    }
}
