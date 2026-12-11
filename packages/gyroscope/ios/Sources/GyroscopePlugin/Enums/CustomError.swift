import Foundation

enum CustomError: Error {
    case dataNotReceived
    case privacyDescriptionsMissing
}

extension CustomError: LocalizedError {
    public var errorDescription: String? {
        switch self {
        case .dataNotReceived:
            return NSLocalizedString("No gyroscope data received.", comment: "dataNotReceived")
        case .privacyDescriptionsMissing:
            return NSLocalizedString("One or more privacy descriptions are missing.", comment: "privacyDescriptionsMissing")
        }
    }
}
