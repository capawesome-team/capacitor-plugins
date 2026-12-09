import Foundation

enum CustomError: Error {
    case unavailable

    var code: String? {
        switch self {
        case .unavailable:
            return "UNAVAILABLE"
        }
    }
}

extension CustomError: LocalizedError {
    public var errorDescription: String? {
        switch self {
        case .unavailable:
            return NSLocalizedString("This method is not available on this device.", comment: "unavailable")
        }
    }
}
