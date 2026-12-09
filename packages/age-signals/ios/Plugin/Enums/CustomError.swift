import Foundation

public enum CustomError: Error {
    case apiNotAvailable
    case illegalAgeGates
    case invalidRequest
    case presentationContextUnavailable
    case updateDescriptionMissing
    case xcodeVersionOutdated

    var code: String? {
        switch self {
        case .apiNotAvailable:
            return "API_NOT_AVAILABLE"
        case .invalidRequest:
            return "INVALID_REQUEST"
        case .presentationContextUnavailable:
            return "PRESENTATION_CONTEXT_UNAVAILABLE"
        case .illegalAgeGates, .updateDescriptionMissing, .xcodeVersionOutdated:
            return nil
        }
    }
}

extension CustomError: LocalizedError {
    public var errorDescription: String? {
        switch self {
        case .apiNotAvailable:
            return NSLocalizedString("The system was unable to share the age range.", comment: "apiNotAvailable")
        case .illegalAgeGates:
            return NSLocalizedString("ageGates must contain at least 1 and at most 3 ages.", comment: "illegalAgeGates")
        case .invalidRequest:
            return NSLocalizedString("The request contains invalid parameters.", comment: "invalidRequest")
        case .presentationContextUnavailable:
            return NSLocalizedString("No view controller was found to present the system interface.", comment: "presentationContextUnavailable")
        case .updateDescriptionMissing:
            return NSLocalizedString("updateDescription must be provided.", comment: "updateDescriptionMissing")
        case .xcodeVersionOutdated:
            return NSLocalizedString("The app was built with an Xcode version that is too old for this method.", comment: "xcodeVersionOutdated")
        }
    }
}
