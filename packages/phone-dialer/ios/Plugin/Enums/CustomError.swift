import Foundation

public enum CustomError: Error {
    case numberInvalid
    case numberMissing
    case unavailable

    public var code: String? {
        switch self {
        case .numberInvalid:
            return nil
        case .numberMissing:
            return nil
        case .unavailable:
            return "UNAVAILABLE"
        }
    }
}

extension CustomError: LocalizedError {
    public var errorDescription: String? {
        switch self {
        case .numberInvalid:
            return NSLocalizedString("number is invalid.", comment: "numberInvalid")
        case .numberMissing:
            return NSLocalizedString("number must be provided.", comment: "numberMissing")
        case .unavailable:
            return NSLocalizedString("This method is not available on this device.", comment: "unavailable")
        }
    }
}
