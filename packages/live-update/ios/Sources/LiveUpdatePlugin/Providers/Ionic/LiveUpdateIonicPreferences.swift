import Foundation

/// The state that older versions stored for the provider managers of one app ID,
/// under the state key `<appId>` or `<appId>.<channel>`.
final class LiveUpdateIonicPreferences {
    private static let keyPrefix = "CapawesomeLiveUpdateIonicProvider."
    private static let lastSyncedBundleIdPrefix = keyPrefix + "lastSyncedBundleId."
    private static let lastVersionCodePrefix = keyPrefix + "lastVersionCode."
    private static let supersededBundleIdsPrefix = keyPrefix + "supersededBundleIds."

    private let appId: String
    private let userDefaults: UserDefaults

    init(userDefaults: UserDefaults = .standard, appId: String) {
        self.appId = appId
        self.userDefaults = userDefaults
    }

    /// - Returns: The last synced and the superseded bundle IDs of every channel of this app ID.
    func getLegacyBundleIds() -> Set<String> {
        var bundleIds = Set<String>()
        for (key, value) in userDefaults.dictionaryRepresentation() {
            if isKeyOfAppId(key, prefix: Self.lastSyncedBundleIdPrefix), let bundleId = value as? String {
                bundleIds.insert(bundleId)
            } else if isKeyOfAppId(key, prefix: Self.supersededBundleIdsPrefix), let supersededBundleIds = value as? [String] {
                bundleIds.formUnion(supersededBundleIds)
            }
        }
        return bundleIds
    }

    func removeLegacyBundleIds() {
        let prefixes = [Self.lastSyncedBundleIdPrefix, Self.lastVersionCodePrefix, Self.supersededBundleIdsPrefix]
        for key in userDefaults.dictionaryRepresentation().keys where prefixes.contains(where: { isKeyOfAppId(key, prefix: $0) }) {
            userDefaults.removeObject(forKey: key)
        }
    }

    private func isKeyOfAppId(_ key: String, prefix: String) -> Bool {
        guard key.hasPrefix(prefix) else {
            return false
        }
        let stateKey = key.dropFirst(prefix.count)
        return stateKey == appId || stateKey.hasPrefix(appId + ".")
    }
}
