import Foundation
import Capacitor

/// The state of the main web app in the keys that older versions used.
/// Its signature failure is in the record of the base class, because older versions did not store one.
/// Its bundle is the setting from which Capacitor loads the web app at a cold start.
final class LiveUpdateMainAppPreferences: LiveUpdateAppPreferences {
    private let bundlesDirectoryUrl: URL
    private let defaultServerPathKey = "serverBasePath" // DO NOT CHANGE! (See https://dub.sh/ceDl0zT)
    private let pluginPreferences = LiveUpdatePreferences()

    init(userDefaults: UserDefaults, bundlesDirectoryUrl: URL) {
        self.bundlesDirectoryUrl = bundlesDirectoryUrl
        super.init(userDefaults: userDefaults, name: "main")
    }

    override func getBlockedBundleIds() -> [String] {
        guard let blockedBundleIds = pluginPreferences.getBlockedBundleIds(), !blockedBundleIds.isEmpty else {
            return []
        }
        return blockedBundleIds.split(separator: ",").map(String.init)
    }

    /// - Returns: The bundle that Capacitor loads at the next cold start, or `nil` if the default bundle will be used.
    override func getBundleId() -> String? {
        guard let path = KeyValueStore.standard[defaultServerPathKey, as: String.self], !path.isEmpty else {
            return nil
        }
        let bundleId = URL(fileURLWithPath: path).lastPathComponent
        if bundleId == LiveUpdateApp.defaultWebAssetDir {
            return nil
        }
        return bundleId
    }

    override func getPendingFailure() -> UpdateFailure? {
        return pluginPreferences.getPendingFailure()
    }

    override func getPreviousBundleId() -> String? {
        return pluginPreferences.getPreviousBundleId()
    }

    override func removeReportedFailure(_ failure: UpdateFailure) {
        pluginPreferences.removeReportedFailure(failure)
    }

    override func setBlockedBundleIds(_ bundleIds: [String]) {
        pluginPreferences.setBlockedBundleIds(bundleIds.isEmpty ? nil : bundleIds.joined(separator: ","))
    }

    /// - Parameter bundleId: The bundle that Capacitor loads at the next cold start. If `nil`, the default bundle will be used.
    override func setBundleId(_ bundleId: String?) {
        guard let bundleId = bundleId, bundleId != LiveUpdateApp.defaultWebAssetDir else {
            // Must set an empty string to reset the custom server base path
            KeyValueStore.standard[defaultServerPathKey] = ""
            return
        }
        // Attention: Only the lastPathComponent is used (see https://dub.sh/BLluidt)
        KeyValueStore.standard[defaultServerPathKey] = bundlesDirectoryUrl.appendingPathComponent(bundleId).path
    }

    override func setPreviousBundleId(_ bundleId: String?) {
        pluginPreferences.setPreviousBundleId(bundleId)
    }

    override func trySetPendingFailure(_ failure: UpdateFailure) {
        pluginPreferences.trySetPendingFailure(failure)
    }
}
