#if CAPAWESOME_INCLUDE_IONIC_PROVIDER
import Foundation
import Capacitor
import LiveUpdateProvider

/// Ionic Live Update Provider manager backed by one `LiveUpdateApp`.
///
/// The state of a manager is kept per app ID in its own bundle folder, so that multiple shells
/// (Portals or Federated Capacitor apps) of different apps never collide with each other or with the
/// main web app. Managers of the same app ID share one state.
///
/// Provider configuration keys (V1):
/// - `appId`: Capawesome Cloud app UUID. A manager of the plugin falls back to the plugin config.
/// - `channel` (optional): Channel to sync. A manager of the plugin falls back to the channel of the plugin,
///   a manager without the plugin to the native channel.
/// - `publicKey`, `serverDomain`, `httpTimeout` (optional): Same as in the plugin config. A manager of the plugin falls back to it.
/// - `versionCode` (optional): The version code that checks send instead of the one of the native app.
///   Bundles synced on another version code are no longer used.
/// - `versionName` (optional): The version name that checks send instead of the one of the native app.
///   Bundles synced on another version name are no longer used.
public final class LiveUpdateIonicManager: ProviderManager {
    public var latestAppDirectory: URL? {
        return app.bundleDirectory
    }

    private let app: LiveUpdateApp
    private let channel: String?
    private let preferences: LiveUpdateIonicPreferences

    /// Creates a manager without a running Capacitor plugin, e.g. for Ionic Portals hosts
    /// that construct the manager directly and attach it to a Portal via
    /// `liveUpdateSource: .provider(manager:)`.
    public convenience init(configuration: [String: Any]) throws {
        let appConfig = try Self.buildAppConfig(
            configuration: configuration,
            appId: configuration["appId"] as? String,
            channel: configuration["channel"] as? String ?? LiveUpdate.getNativeChannel(),
            fallbackConfig: LiveUpdateConfig()
        )
        try self.init(appConfig: appConfig)
        tryDeleteLegacyBundles(tryDeleteUnusedBundle: LiveUpdateApp.tryDeleteUnusedMainBundle)
    }

    convenience init(configuration: [String: Any], liveUpdate: LiveUpdate) throws {
        let appConfig = try Self.buildAppConfig(
            configuration: configuration,
            appId: configuration["appId"] as? String ?? liveUpdate.getAppId(),
            channel: configuration["channel"] as? String ?? liveUpdate.getChannel(),
            fallbackConfig: liveUpdate.config
        )
        try self.init(appConfig: appConfig)
        tryDeleteLegacyBundles(tryDeleteUnusedBundle: liveUpdate.tryDeleteUnusedBundle)
    }

    private init(appConfig: LiveUpdateAppConfig) throws {
        do {
            self.app = try LiveUpdateApp(config: appConfig)
        } catch {
            throw ProviderError.invalidConfiguration(message: error.localizedDescription)
        }
        self.channel = appConfig.channel
        self.preferences = LiveUpdateIonicPreferences(appId: appConfig.appId)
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

    /// A value that the configuration does not set falls back to `fallbackConfig`, except `versionCode` and `versionName`.
    private static func buildAppConfig(configuration: [String: Any], appId: String?, channel: String?,
                                       fallbackConfig: LiveUpdateConfig) throws -> LiveUpdateAppConfig {
        guard let appId = appId, !appId.isEmpty else {
            throw ProviderError.invalidConfiguration(message: CustomError.appIdMissing.localizedDescription)
        }
        let httpTimeout = try optionalValue(configuration, key: "httpTimeout", type: NSNumber.self)?.intValue
        let publicKey = try optionalValue(configuration, key: "publicKey", type: String.self)
        let serverDomain = try optionalValue(configuration, key: "serverDomain", type: String.self)
        let versionCode = try optionalValue(configuration, key: "versionCode", type: String.self)
        let versionName = try optionalValue(configuration, key: "versionName", type: String.self)
        return LiveUpdateAppConfig(
            appId: appId,
            channel: channel,
            httpTimeout: httpTimeout ?? fallbackConfig.httpTimeout,
            publicKey: publicKey ?? fallbackConfig.publicKey,
            serverDomain: serverDomain ?? fallbackConfig.serverDomain,
            versionCode: versionCode,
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

    /// Deletes the bundles that older versions synced for this app into the bundles folder of the main web app.
    private func tryDeleteLegacyBundles(tryDeleteUnusedBundle: (String) -> Bool) {
        for bundleId in preferences.getLegacyBundleIds() {
            _ = tryDeleteUnusedBundle(bundleId)
        }
        preferences.removeLegacyBundleIds()
    }
}
#endif
