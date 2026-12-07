import Foundation

enum CustomError: Error {
    case modeInvalid

    var code: String? {
        switch self {
        case .modeInvalid:
            return nil
        }
    }
}

extension CustomError: LocalizedError {
    public var errorDescription: String? {
        switch self {
        case .modeInvalid:
            return NSLocalizedString("The provided mode is invalid.", comment: "modeInvalid")
        }
    }
}
