import Foundation

enum CustomError: Error {
    case openFailed
    case unavailable

    var code: String? {
        switch self {
        case .openFailed:
            return "OPEN_FAILED"
        case .unavailable:
            return "UNAVAILABLE"
        }
    }
}

extension CustomError: LocalizedError {
    public var errorDescription: String? {
        switch self {
        case .openFailed:
            return NSLocalizedString("The settings screen could not be opened.", comment: "openFailed")
        case .unavailable:
            return NSLocalizedString("This method is not available on this device.", comment: "unavailable")
        }
    }
}
