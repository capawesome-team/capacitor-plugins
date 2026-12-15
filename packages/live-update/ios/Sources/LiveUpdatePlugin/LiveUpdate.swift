import Foundation
import Capacitor

/// The live updates of the main web app in the Capacitor web view. The app of the main web app runs them, this layer adds the web view.
@objc public class LiveUpdate: NSObject, LiveUpdateAppDelegate {
    let config: LiveUpdateConfig

    /// Set in the initializer, because the app needs `self` as its delegate.
    private var app: LiveUpdateApp!
    private let autoUpdateIntervalMs: Int64 = 15 * 60 * 1000 // 15 minutes
    private var isAppInBackground = false
    private var lastAutoUpdateCheckTimestamp: Int64 = 0
    private let plugin: LiveUpdatePlugin
    private let preferences: LiveUpdatePreferences
    /// Milliseconds left on the rollback timer while it is paused in the background.
    private var remainingRollbackTimeout: Int?
    private var rollbackDeadline: DispatchTime?
    private var rollbackDispatchWorkItem: DispatchWorkItem?
    /// Guards the rollback timer state: plugin methods run on the bridge queue, lifecycle callbacks on main.
    private let rollbackTimerLock = NSLock()
    private var syncInProgress = false

    init(config: LiveUpdateConfig, plugin: LiveUpdatePlugin) {
        self.config = config
        self.plugin = plugin
        self.preferences = LiveUpdatePreferences()
        super.init()

        // ALWAYS create the app before the version check, because the app reads the device ID
        // and the version check stores the version that marks a known installation
        self.app = LiveUpdateApp(config: config, delegate: self)

        // Check version and reset config if version changed
        checkAndResetConfigIfVersionChanged()

        // Start the rollback timer to rollback to the default bundle
        // if the app is not ready after a certain time
        startRollbackTimer()
    }

    @objc public func clearBlockedBundles() {
        app.clearBlockedBundleIds()
    }

    @objc public func deleteBundle(_ options: DeleteBundleOptions, completion: @escaping (Error?) -> Void) {
        do {
            try app.deleteBundle(options.getBundleId())
            completion(nil)
        } catch {
            completion(error)
        }
    }

    @objc public func downloadBundle(_ options: DownloadBundleOptions) async throws {
        try await app.downloadBundle(options)
    }

    @objc public func downloadLatestBundle(_ options: DownloadLatestBundleOptions) async throws -> DownloadLatestBundleResult {
        if syncInProgress {
            throw CustomError.syncInProgress
        }
        syncInProgress = true
        defer {
            syncInProgress = false
        }

        return try await app.downloadLatestBundle(options)
    }

    @objc public func fetchChannels(_ options: FetchChannelsOptions) async throws -> FetchChannelsResult {
        return try await app.fetchChannels(options)
    }

    @objc public func fetchLatestBundle(_ options: FetchLatestBundleOptions) async throws -> FetchLatestBundleResult {
        return try await app.fetchLatestBundle(options)
    }

    @objc public func getBlockedBundles(completion: @escaping (Result?, Error?) -> Void) {
        let result = GetBlockedBundlesResult(bundleIds: app.getBlockedBundleIds())
        completion(result, nil)
    }

    @objc public func getBundles(completion: @escaping (Result?, Error?) -> Void) {
        let bundleIds = app.getDownloadedBundleIds()
        let result = GetBundlesResult(bundleIds: bundleIds)
        completion(result, nil)
    }

    @objc public func getDownloadedBundles(completion: @escaping (Result?, Error?) -> Void) {
        let bundleIds = app.getDownloadedBundleIds()
        let result = GetDownloadedBundlesResult(bundleIds: bundleIds)
        completion(result, nil)
    }

    @objc public func getChannel(completion: @escaping (Result?, Error?) -> Void) {
        let channel = getChannel()
        let result = GetChannelResult(channel: channel)
        completion(result, nil)
    }

    @objc public func getConfig(completion: @escaping (Result?, Error?) -> Void) {
        let appId = getAppId()
        let autoUpdateStrategy = config.autoUpdateStrategy
        let result = GetConfigResult(appId: appId, autoUpdateStrategy: autoUpdateStrategy)
        completion(result, nil)
    }

    @objc public func getCurrentBundle(completion: @escaping (Result?, Error?) -> Void) {
        let bundleId = getCurrentBundleId()
        let result = GetCurrentBundleResult(bundleId: bundleId)
        completion(result, nil)
    }

    @objc public func getCustomId(completion: @escaping (Result?, Error?) -> Void) {
        let customId = preferences.getCustomId()

        let result = GetCustomIdResult(customId: customId)
        completion(result, nil)
    }

    @objc public func getDeviceId(completion: @escaping (Result?, Error?) -> Void) {
        let deviceId = app.getDeviceId()
        let result = GetDeviceIdResult(deviceId: deviceId)
        completion(result, nil)
    }

    @objc public func getNextBundle(completion: @escaping (Result?, Error?) -> Void) {
        let bundleId: String? = app.bundleId
        let result = GetNextBundleResult(bundleId: bundleId)
        completion(result, nil)
    }

    @objc public func getVersionCode(completion: @escaping (Result?, Error?) -> Void) {
        let versionCode = app.getVersionCode()
        let result = GetVersionCodeResult(versionCode: versionCode)
        completion(result, nil)
    }

    @objc public func getVersionName(completion: @escaping (Result?, Error?) -> Void) {
        let versionName = app.getVersionName()
        let result = GetVersionNameResult(versionName: versionName)
        completion(result, nil)
    }

    @objc public func isSyncing(completion: @escaping (Result?, Error?) -> Void) {
        let result = IsSyncingResult(syncing: syncInProgress)
        completion(result, nil)
    }

    @objc public func handleLoad() {
        if config.autoUpdateStrategy == "background" {
            performAutoUpdate()
        }
    }

    @objc public func handleAppDidEnterBackground() {
        rollbackTimerLock.lock()
        defer { rollbackTimerLock.unlock() }
        isAppInBackground = true
        pauseRollbackTimer()
    }

    @objc public func handleAppWillEnterForeground() {
        rollbackTimerLock.lock()
        defer { rollbackTimerLock.unlock() }
        isAppInBackground = false
        resumeRollbackTimer()
        if config.autoUpdateStrategy == "background" {
            performAutoUpdate()
        }
    }

    @objc public func ready(completion: @escaping (Result?, Error?) -> Void) {
        CAPLog.print("[", LiveUpdatePlugin.tag, "] ", "App is ready.")
        if config.readyTimeout <= 0 {
            CAPLog.print("[", LiveUpdatePlugin.tag, "] ", "Ready timeout is set to 0. Automatic rollback is disabled.")
        }
        // Stop the rollback timer
        stopRollbackTimer()
        // Delete unused bundles
        if config.autoDeleteBundles {
            app.deleteUnusedBundles()
        }
        completion(app.ready(), nil)
    }

    @objc public func reload() {
        let path = app.bundleDirectory?.path ?? buildDefaultCapacitorServerPath()
        setCurrentCapacitorServerPath(path: path)
        startRollbackTimer()
    }

    @objc public func reset() {
        try? app.setBundleId(nil)
    }

    @objc public func resetConfig() {
        preferences.setAppId(nil)
    }

    @objc public func setChannel(_ options: SetChannelOptions, completion: @escaping (Error?) -> Void) {
        let channel = options.getChannel()

        preferences.setChannel(channel)
        completion(nil)
    }

    @objc public func setConfig(_ options: SetConfigOptions) {
        let appId = options.getAppId()
        preferences.setAppId(appId)
    }

    @objc public func setCustomId(_ options: SetCustomIdOptions, completion: @escaping (Error?) -> Void) {
        let customId = options.getCustomId()

        preferences.setCustomId(customId)
        completion(nil)
    }

    @objc public func setNextBundle(_ options: SetNextBundleOptions, completion: @escaping (Error?) -> Void) {
        do {
            try app.setBundleId(options.getBundleId())
            completion(nil)
        } catch {
            completion(error)
        }
    }

    @objc public func sync(_ options: SyncOptions) async throws -> SyncResult {
        if syncInProgress {
            throw CustomError.syncInProgress
        }
        syncInProgress = true
        defer {
            syncInProgress = false
        }

        return try await app.sync(options)
    }

    static func getNativeChannel() -> String? {
        return Bundle.main.object(forInfoDictionaryKey: "CapawesomeLiveUpdateDefaultChannel") as? String
    }

    func getAppId() -> String? {
        if let appId = preferences.getAppId() {
            return appId
        }
        return config.appId
    }

    func getChannel() -> String? {
        var channel: String?
        if let _ = config.defaultChannel {
            channel = config.defaultChannel
        }
        if let nativeChannel = Self.getNativeChannel() {
            channel = nativeChannel
        }
        if let _ = preferences.getChannel() {
            channel = preferences.getChannel()
        }
        return channel
    }

    /// - Returns: The current bundle ID or `nil` if no view controller was found (should never happen) or the default bundle is in use.
    func getCurrentBundleId() -> String? {
        guard let path = getCurrentCapacitorServerPath() else {
            return nil
        }
        let bundleId = URL(fileURLWithPath: path).lastPathComponent
        if bundleId == LiveUpdateApp.defaultWebAssetDir {
            return nil
        }
        return bundleId
    }

    func handleDownloadBundleProgress(_ event: DownloadBundleProgressEvent) {
        plugin.notifyDownloadBundleProgressListeners(event)
    }

    func handleNextBundleSet(_ bundleId: String?) {
        let event = NextBundleSetEvent(bundleId: bundleId)
        plugin.notifyNextBundleSetListeners(event)
    }

    /// Deletes the bundle unless it is the current or next bundle.
    /// - Returns: `true` if the bundle does not exist anymore.
    @discardableResult
    func tryDeleteUnusedBundle(_ bundleId: String) -> Bool {
        return app.tryDeleteUnusedBundle(bundleId)
    }

    /// - Returns: The absolute path to the default bundle directory.
    private func buildDefaultCapacitorServerPath() -> String {
        return Bundle.main.bundleURL.appendingPathComponent(LiveUpdateApp.defaultWebAssetDir).path
    }

    private func checkAndResetConfigIfVersionChanged() {
        let currentVersionCode = app.getVersionCode()
        let currentVersionName = app.getVersionName()
        let lastVersionCode = preferences.getLastVersionCode()
        let lastVersionName = preferences.getLastVersionName()

        if lastVersionCode == nil || lastVersionName == nil || lastVersionCode != currentVersionCode || lastVersionName != currentVersionName {
            CAPLog.print(
                "[", LiveUpdatePlugin.tag, "] ",
                "App version changed (last: \(lastVersionName ?? "nil")/\(lastVersionCode ?? "nil"), current: \(currentVersionName)/\(currentVersionCode)), resetting config."
            )
            resetConfig()
            preferences.setLastVersionCode(currentVersionCode)
            preferences.setLastVersionName(currentVersionName)
        }
    }

    /// Must be called with `rollbackTimerLock` held.
    private func clearRollbackTimer() {
        rollbackDispatchWorkItem?.cancel()
        rollbackDispatchWorkItem = nil
        rollbackDeadline = nil
        remainingRollbackTimeout = nil
    }

    /// - Returns: The path to the current bundle directory or `nil` if no view controller was found.
    private func getCurrentCapacitorServerPath() -> String? {
        guard let bridge = self.plugin.bridge, bridge.viewController is CAPBridgeViewController else {
            return nil
        }
        // The view controller gets its bridge only after all plugins are loaded,
        // so its `getServerBasePath()` returns an empty string during `load()`.
        return bridge.config.appLocation.path
    }

    private func notifyReloadedListeners() {
        plugin.notifyReloadedListeners()
    }

    /// Must be called with `rollbackTimerLock` held.
    private func pauseRollbackTimer() {
        guard let deadline = rollbackDeadline else {
            return
        }
        rollbackDispatchWorkItem?.cancel()
        rollbackDispatchWorkItem = nil
        rollbackDeadline = nil
        let now = DispatchTime.now()
        remainingRollbackTimeout = deadline > now ? Int((deadline.uptimeNanoseconds - now.uptimeNanoseconds) / 1_000_000) : 0
    }

    private func performAutoUpdate() {
        // Check if enough time has passed since the last check
        let now = Int64(Date().timeIntervalSince1970 * 1000)
        if lastAutoUpdateCheckTimestamp > 0 && (now - lastAutoUpdateCheckTimestamp) < autoUpdateIntervalMs {
            CAPLog.print("[", LiveUpdatePlugin.tag, "] ", "Auto-update skipped. Last check was less than 15 minutes ago.")
            return
        }

        // Update the timestamp
        lastAutoUpdateCheckTimestamp = now

        // Run sync in background task
        Task {
            do {
                CAPLog.print("[", LiveUpdatePlugin.tag, "] ", "Auto-update started.")
                let options = SyncOptions(channel: nil)
                _ = try await sync(options)
                CAPLog.print("[", LiveUpdatePlugin.tag, "] ", "Auto-update completed successfully.")
            } catch {
                CAPLog.print("[", LiveUpdatePlugin.tag, "] ", "Auto-update failed: ", error.localizedDescription)
            }
        }
    }

    /// Must be called with `rollbackTimerLock` held.
    private func resumeRollbackTimer() {
        guard let remainingRollbackTimeout = remainingRollbackTimeout else {
            return
        }
        self.remainingRollbackTimeout = nil
        scheduleRollback(afterMilliseconds: remainingRollbackTimeout)
    }

    private func rollback() {
        guard let currentBundleId = getCurrentBundleId() else {
            CAPLog.print("[", LiveUpdatePlugin.tag, "] ", "App is not ready. Default bundle is already in use.")
            return
        }
        CAPLog.print("[", LiveUpdatePlugin.tag, "] ", "App is not ready. Rolling back to default bundle.")
        app.rollback(bundleId: currentBundleId)
        setCurrentCapacitorServerPath(path: buildDefaultCapacitorServerPath())
    }

    private func scheduleRollback(afterMilliseconds milliseconds: Int) {
        let deadline = DispatchTime.now() + DispatchTimeInterval.milliseconds(milliseconds)
        let workItem = DispatchWorkItem { [weak self] in
            guard let self = self else {
                return
            }
            self.rollbackTimerLock.lock()
            self.rollbackDeadline = nil
            self.rollbackTimerLock.unlock()
            self.rollback()
        }
        rollbackDeadline = deadline
        rollbackDispatchWorkItem = workItem
        DispatchQueue.main.asyncAfter(deadline: deadline, execute: workItem)
    }

    private func setCurrentCapacitorServerPath(path: String) {
        // The web view reads the server path on the main thread for every request.
        guard Thread.isMainThread else {
            DispatchQueue.main.async { self.setCurrentCapacitorServerPath(path: path) }
            return
        }
        guard let viewController = self.plugin.bridge?.viewController as? CAPBridgeViewController else {
            return
        }
        viewController.setServerBasePath(path: path)
        // Notify listeners
        notifyReloadedListeners()
    }

    /// The timer only counts time in the foreground, because a suspended app cannot call `ready()`.
    private func startRollbackTimer() {
        guard config.readyTimeout > 0 else {
            return
        }
        rollbackTimerLock.lock()
        defer { rollbackTimerLock.unlock() }
        clearRollbackTimer()
        if isAppInBackground {
            remainingRollbackTimeout = config.readyTimeout
        } else {
            scheduleRollback(afterMilliseconds: config.readyTimeout)
        }
    }

    private func stopRollbackTimer() {
        rollbackTimerLock.lock()
        defer { rollbackTimerLock.unlock() }
        clearRollbackTimer()
    }
}
