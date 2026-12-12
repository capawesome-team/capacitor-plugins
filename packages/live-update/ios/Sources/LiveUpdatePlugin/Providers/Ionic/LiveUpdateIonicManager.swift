#if CAPAWESOME_INCLUDE_IONIC_PROVIDER
import Foundation
import Capacitor
import LiveUpdateProvider

/// Ionic Live Update Provider manager backed by one `LiveUpdateApp`.
///
/// The state of a manager is kept per app ID in its own bundle folder, so that multiple shells
/// (Portals or Federated Capacitor apps) of different apps never collide with each other or with the
/// standalone plugin's `currentBundleId` / `nextBundleId` state. Managers of the same app ID share one state.
///
/// Provider configuration keys (V1):
/// - `appId` (optional): Capawesome Cloud app UUID. Falls back to the plugin config, required in either.
/// - `channel` (optional): Channel to sync. Falls back to the plugin config.
/// - `publicKey`, `serverDomain`, `httpTimeout` (optional): Same as in the plugin config, and fall back to it.
/// - `versionName` (optional): The version name that checks send instead of the one of the native app.
///   Bundles synced on another version name are no longer used.
public final class LiveUpdateIonicManager: ProviderManager {
    public var latestAppDirectory: URL? {
        return app.bundleDirectory
    }

    private let app: LiveUpdateApp
    private let channel: String?
    private let liveUpdate: LiveUpdate
    private let preferences: LiveUpdateIonicPreferences

    /// Creates a manager without a running Capacitor plugin, e.g. for Ionic Portals hosts
    /// that construct the manager directly and attach it to a Portal via
    /// `liveUpdateSource: .provider(manager:)`. Uses a headless `LiveUpdate` instance with
    /// the default configuration. The configuration dictionary applies to the app of the manager.
    public convenience init(configuration: [String: Any]) throws {
        try self.init(configuration: configuration, liveUpdate: LiveUpdate(config: LiveUpdateConfig()))
    }

    init(configuration: [String: Any], liveUpdate: LiveUpdate) throws {
        let appConfig = try Self.buildAppConfig(configuration: configuration, liveUpdate: liveUpdate)
        do {
            self.app = try LiveUpdateApp(config: appConfig)
        } catch {
            throw ProviderError.invalidConfiguration(message: error.localizedDescription)
        }
        self.channel = appConfig.channel
        self.liveUpdate = liveUpdate
        self.preferences = LiveUpdateIonicPreferences(appId: appConfig.appId)
        tryDeleteLegacyBundles()
    }

    public func sync() async throws -> (any ProviderSyncResult)? {
        do {
            let result = try await app.sync()
            guard let bundleId = result.nextBundleId else {
                return nil
            }
            return MetadataSyncResult(metadata: buildMetadata(bundleId: bundleId, customProperties: result.customProperties))
        } catch {
            CAPLog.print("[", LiveUpdatePlugin.tag, "] Ionic provider sync failed: ", error.localizedDescription)
            throw error
        }
    }

    /// Every value of the configuration falls back to the plugin, except `versionName`.
    private static func buildAppConfig(configuration: [String: Any], liveUpdate: LiveUpdate) throws -> LiveUpdateAppConfig {
        guard let appId = configuration["appId"] as? String ?? liveUpdate.getAppId(), !appId.isEmpty else {
            throw ProviderError.invalidConfiguration(message: CustomError.appIdMissing.localizedDescription)
        }
        let channel = configuration["channel"] as? String ?? liveUpdate.getChannel()
        let httpTimeout = try optionalValue(configuration, key: "httpTimeout", type: NSNumber.self)?.intValue
        let publicKey = try optionalValue(configuration, key: "publicKey", type: String.self)
        let serverDomain = try optionalValue(configuration, key: "serverDomain", type: String.self)
        let versionName = try optionalValue(configuration, key: "versionName", type: String.self)
        return LiveUpdateAppConfig(
            appId: appId,
            channel: channel,
            httpTimeout: httpTimeout ?? liveUpdate.config.httpTimeout,
            publicKey: publicKey ?? liveUpdate.config.publicKey,
            serverDomain: serverDomain ?? liveUpdate.config.serverDomain,
            versionName: versionName
        )
    }

    private static func optionalValue<T>(_ configuration: [String: Any], key: String, type: T.Type) throws -> T? {
        guard let value = configuration[key] else {
            return nil
        }
        guard let typedValue = value as? T else {
            let message = CustomError.configurationValueInvalid(key: key).localizedDescription
            throw ProviderError.invalidConfiguration(message: message)
        }
        return typedValue
    }

    private func buildMetadata(bundleId: String, customProperties: [String: Any]?) -> [String: Any] {
        var metadata: [String: Any] = ["bundleId": bundleId]
        if let channel = channel {
            metadata["channel"] = channel
        }
        if let customProperties = customProperties, !customProperties.isEmpty {
            metadata["customProperties"] = customProperties
        }
        return metadata
    }

    /// Deletes the bundles that older versions synced for this app into the bundles folder of the plugin.
    private func tryDeleteLegacyBundles() {
        for bundleId in preferences.getLegacyBundleIds() {
            liveUpdate.tryDeleteUnusedBundle(bundleId: bundleId)
        }
        preferences.removeLegacyBundleIds()
    }
}
#endif
