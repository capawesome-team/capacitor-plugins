import Foundation

/// A bundle that failed the signature verification, with the public key it was verified with.
struct SignatureVerificationFailure: Codable, Equatable {
    let bundleId: String
    let publicKey: String
}
