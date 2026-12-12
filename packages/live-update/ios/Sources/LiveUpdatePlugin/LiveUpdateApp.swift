import Foundation

/// One Capawesome Cloud app on the device, for a web app other than the main web app of the Capacitor app.
///
/// The app has its own bundle folder and its own record, keyed by its app ID. All objects of the same app ID
/// share the record, so they always see the same bundle. The state of the main web app is never touched.
public final class LiveUpdateApp {
    /// The app IDs whose unused bundles were deleted in this process.
    private static var appIdsWithUnusedBundlesDeleted = Set<String>()
    /// Guards `appIdsWithUnusedBundlesDeleted`: apps can be created on several threads at the same time.
    private static let appIdsWithUnusedBundlesDeletedLock = NSLock()

    /// The folder of the bundle in use, or `nil` if no bundle was synced.
    public var bundleDirectory: URL? {
        guard let bundleId = bundleId else {
            return nil
        }
        return liveUpdate.getBundleDirectory(bundleId: bundleId)
    }

    /// The bundle in use, or `nil` if no bundle was synced.
    public var bundleId: String? {
        return liveUpdate.getCurrentBundleId()
    }

    private let appPreferences: LiveUpdateAppPreferences
    private let config: LiveUpdateAppConfig
    private let liveUpdate: LiveUpdate

    public init(config: LiveUpdateAppConfig) throws {
        try Self.requireValidAppId(config.appId)
        let appPreferences = LiveUpdateAppPreferences(userDefaults: .standard, appId: config.appId)
        self.appPreferences = appPreferences
        self.config = config
        self.liveUpdate = LiveUpdate(config: Self.buildLiveUpdateConfig(from: config), appPreferences: appPreferences)
        appPreferences.resetBundleIdIfNativeVersionChanged(nativeVersion: buildNativeVersion())
        deleteUnusedBundlesOnce()
    }

    public func fetchLatestBundle() async throws -> FetchLatestBundleResult {
        return try await liveUpdate.fetchLatestBundle(buildFetchLatestBundleOptions())
    }

    /// Downloads the latest bundle if needed and makes it the bundle in use.
    /// - Returns: The bundle in use as `nextBundleId`, or no `nextBundleId` if the bundle in use did not change.
    public func sync() async throws -> SyncResult {
        let response = try await liveUpdate.fetchCheck(buildFetchLatestBundleOptions())
        guard response.result == .available, let bundle = response.bundle, bundle.id != bundleId else {
            return SyncResult(customProperties: nil, nextBundleId: nil)
        }
        try await downloadBundleOnce(bundle)
        appPreferences.setBundleId(bundle.id)
        return SyncResult(customProperties: bundle.customProperties, nextBundleId: bundle.id)
    }

    static func requireValidAppId(_ appId: String) throws {
        // The app ID is a folder name, and the cleanup deletes folders
        guard UUID(uuidString: appId) != nil else {
            throw CustomError.appIdInvalid
        }
    }

    private static func buildLiveUpdateConfig(from appConfig: LiveUpdateAppConfig) -> LiveUpdateConfig {
        var config = LiveUpdateConfig()
        config.appId = appConfig.appId
        config.defaultChannel = appConfig.channel
        if let httpTimeout = appConfig.httpTimeout {
            config.httpTimeout = httpTimeout
        }
        config.publicKey = appConfig.publicKey
        if let serverDomain = appConfig.serverDomain {
            config.serverDomain = serverDomain
        }
        config.versionName = appConfig.versionName
        return config
    }

    private func buildFetchLatestBundleOptions() -> FetchLatestBundleOptions {
        return FetchLatestBundleOptions(appId: config.appId, bundleId: bundleId, channel: config.channel)
    }

    /// - Returns: The configured version name, or else the version name and version code of the native app.
    private func buildNativeVersion() -> String {
        if let versionName = config.versionName {
            return versionName
        }
        return "\(liveUpdate.getVersionName()) (\(liveUpdate.getVersionCode()))"
    }

    private func deleteUnusedBundlesOnce() {
        Self.appIdsWithUnusedBundlesDeletedLock.lock()
        defer { Self.appIdsWithUnusedBundlesDeletedLock.unlock() }
        guard Self.appIdsWithUnusedBundlesDeleted.insert(config.appId).inserted else {
            return
        }
        // A web view may still show an older bundle after a sync, so the cleanup never runs later
        liveUpdate.deleteUnusedBundles()
    }

    /// Downloads the bundle if it is not on disk, or waits for a running download of the same bundle.
    private func downloadBundleOnce(_ bundle: CreateCheckResponse.Bundle) async throws {
        let options = DownloadBundleOptions(bundle: bundle, appId: config.appId)
        try await BundleDownloads.shared.run(bundleId: bundle.id) { [liveUpdate] in
            // ALWAYS check inside the operation, so that a download that just ended is never started again
            if liveUpdate.getBundleDirectory(bundleId: options.getBundleId()) == nil {
                try await liveUpdate.downloadBundle(options)
            }
        }
    }
}

/// De-duplicates concurrent downloads of the same bundle across all apps in the process.
/// A second caller for a bundle that is already downloading awaits the running download.
private actor BundleDownloads {
    static let shared = BundleDownloads()

    private var tasks: [String: Task<Void, Error>] = [:]

    func run(bundleId: String, operation: @escaping @Sendable () async throws -> Void) async throws {
        if let task = tasks[bundleId] {
            return try await task.value
        }
        let task = Task { try await operation() }
        tasks[bundleId] = task
        defer { tasks[bundleId] = nil }
        try await task.value
    }
}
