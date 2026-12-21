import Foundation
import CryptoKit
import ZIPFoundation
import Capacitor
import Alamofire
import CommonCrypto

/// One Capawesome Cloud app on the device. It runs the live updates of one web app and knows no web view.
///
/// An app that a host creates has its own bundle folder and its own record, keyed by its app ID. All objects of the same app ID
/// share the record, so they always see the same bundle. Such an app never touches the state of the main web app.
/// Only `tryDeleteUnusedMainBundle` deletes in the folder of the main web app.
public final class LiveUpdateApp {
    static let defaultWebAssetDir = "public" // DO NOT CHANGE! (See https://dub.sh/Buvz4yj)

    /// The app IDs whose unused bundles were deleted in this process.
    private static var appIdsWithUnusedBundlesDeleted = Set<String>()
    /// Guards `appIdsWithUnusedBundlesDeleted`: apps can be created on several threads at the same time.
    private static let appIdsWithUnusedBundlesDeletedLock = NSLock()
    private static let appsDirectoryUrl = libraryDirectoryUrl
        .appendingPathComponent("NoCloud/capawesome_capacitor_live_update_apps") // NEVER CHANGE! Bundles on devices are stored there.
    /// The wait after a 429 or a 503 per app id, from the answer until the wait ends. Shared by every instance, so that
    /// managers of the same app share one wait. Kept in memory only, so a restart of the app always checks.
    private static var checkWaits = [String: DateInterval]()
    /// Guards `checkWaits`: checks of several app ids can run at the same time.
    private static let checkWaitsLock = NSLock()
    private static let downloadsDirectoryUrl = FileManager.default
        .urls(for: .cachesDirectory, in: .userDomainMask).first!
        .appendingPathComponent("capawesome_capacitor_live_update_downloads")
    /// Deletes the leftovers of downloads that a process kill interrupted. Runs once per process and
    /// blocks concurrent initializers until it is done, so no other instance can have a download in flight.
    private static let interruptedDownloadsDeleted: Void = {
        try? FileManager.default.removeItem(at: downloadsDirectoryUrl)
    }()
    private static let libraryDirectoryUrl = FileManager.default.urls(for: .libraryDirectory, in: .userDomainMask).first!
    private static let mainBundlesDirectoryUrl = libraryDirectoryUrl
        .appendingPathComponent("NoCloud/ionic_built_snapshots") // NEVER CHANGE! Capacitor only serves from it at a cold start (see https://dub.sh/BLluidt).

    /// The folder of the bundle in use, or `nil` if no bundle was synced.
    public var bundleDirectory: URL? {
        guard let bundleId = bundleId else {
            return nil
        }
        return buildBundleURLFor(bundleId: bundleId)
    }

    /// The bundle in use, or `nil` if no bundle was synced or its folder is not on disk.
    public var bundleId: String? {
        guard let bundleId = preferences.getBundleId(), hasBundleById(bundleId) else {
            return nil
        }
        return bundleId
    }

    /// Gets the downloaded bytes and the total bytes of a download that this object started.
    /// It can be called on a background thread. `nil` removes it.
    public var downloadBundleProgressListener: ((_ downloadedBytes: Int64, _ totalBytes: Int64) -> Void)? {
        get {
            downloadBundleProgressListenerLock.lock()
            defer { downloadBundleProgressListenerLock.unlock() }
            return storedDownloadBundleProgressListener
        }
        set {
            downloadBundleProgressListenerLock.lock()
            defer { downloadBundleProgressListenerLock.unlock() }
            storedDownloadBundleProgressListener = newValue
        }
    }

    private let bundlesDirectoryUrl: URL
    private let config: LiveUpdateConfig
    private weak var delegate: LiveUpdateAppDelegate?
    /// Guards `storedDownloadBundleProgressListener`: it is set on one thread and read on the download threads.
    private let downloadBundleProgressListenerLock = NSLock()
    /// The app bundle whose folder `public` holds the default bundle, or `nil` for an app without a default bundle.
    private let hostAppBundle: Bundle?
    private let httpClient: LiveUpdateHttpClient
    private let manifestFileName = "capawesome-live-update-manifest.json" // DO NOT CHANGE!
    private let pluginPreferences = LiveUpdatePreferences()
    private let preferences: LiveUpdateAppPreferences
    private var rollbackPerformed = false
    private var storedDownloadBundleProgressListener: ((_ downloadedBytes: Int64, _ totalBytes: Int64) -> Void)?

    public init(config: LiveUpdateAppConfig) throws {
        try Self.requireValidAppId(config.appId)
        self.bundlesDirectoryUrl = Self.appsDirectoryUrl.appendingPathComponent(config.appId)
        self.config = Self.buildLiveUpdateConfig(from: config)
        self.hostAppBundle = nil
        self.httpClient = LiveUpdateHttpClient(config: self.config)
        self.preferences = LiveUpdateAppPreferences(userDefaults: .standard, name: config.appId)
        self.httpClient.setDeviceId(getDeviceId())
        _ = Self.interruptedDownloadsDeleted
        // Before the first unlock after a restart, stored values cannot be read
        guard UIDevice.current.identifierForVendor != nil else {
            return
        }
        preferences.resetBundleIdIfNativeVersionChanged(nativeVersion: buildNativeVersion())
        deleteUnusedBundlesOnce()
    }

    /// Creates the app of the main web app.
    init(config: LiveUpdateConfig, delegate: LiveUpdateAppDelegate) {
        self.bundlesDirectoryUrl = Self.mainBundlesDirectoryUrl
        self.config = config
        self.delegate = delegate
        self.hostAppBundle = .main
        self.httpClient = LiveUpdateHttpClient(config: config)
        self.preferences = LiveUpdateMainAppPreferences(userDefaults: .standard, bundlesDirectoryUrl: Self.mainBundlesDirectoryUrl)
        self.httpClient.setDeviceId(getDeviceId())
        _ = Self.interruptedDownloadsDeleted
    }

    public func fetchLatestBundle() async throws -> FetchLatestBundleResult {
        return try await fetchLatestBundle(FetchLatestBundleOptions(channel: nil))
    }

    /// Blocks the given bundle, reports it as a failed update with the next check and sets the app back to the built-in web app.
    /// A newer bundle that is forgotten by this is installed again by the next sync.
    public func rollback(bundleId: String) {
        rollbackPerformed = true
        preferences.setPreviousBundleId(bundleId)
        if let appId = getAppId() {
            preferences.trySetPendingFailure(UpdateFailure(appId: appId, bundleId: bundleId, reason: .readinessTimedOut))
        }
        if config.autoBlockRolledBackBundles {
            preferences.addBlockedBundleId(bundleId)
            CAPLog.print("[", LiveUpdatePlugin.tag, "] ", "Bundle blocked: ", bundleId)
        }
        saveBundleId(nil)
    }

    /// Downloads the latest bundle if needed and makes it the bundle in use.
    /// - Returns: The bundle in use as `nextBundleId`, or no `nextBundleId` if the bundle in use did not change.
    public func sync() async throws -> SyncResult {
        return try await sync(SyncOptions(channel: nil))
    }

    static func requireValidAppId(_ appId: String) throws {
        // The app ID is a folder name, and the cleanup deletes folders
        guard UUID(uuidString: appId) != nil else {
            throw CustomError.appIdInvalid
        }
    }

    /// Deletes a bundle from the folder of the main web app, unless it is its next bundle.
    /// - Returns: `true` if the bundle does not exist anymore.
    @discardableResult
    static func tryDeleteUnusedMainBundle(_ bundleId: String) -> Bool {
        let bundleUrl = mainBundlesDirectoryUrl.appendingPathComponent(bundleId)
        guard FileManager.default.fileExists(atPath: bundleUrl.path) else {
            return true
        }
        let preferences = LiveUpdateMainAppPreferences(userDefaults: .standard, bundlesDirectoryUrl: mainBundlesDirectoryUrl)
        guard bundleId != preferences.getBundleId() else {
            return false
        }
        do {
            try FileManager.default.removeItem(at: bundleUrl)
            return true
        } catch {
            CAPLog.print("[", LiveUpdatePlugin.tag, "] ", "Failed to delete bundle with id: \(bundleId)")
            return false
        }
    }

    func clearBlockedBundleIds() {
        preferences.clearBlockedBundleIds()
    }

    func deleteBundle(_ bundleId: String) throws {
        guard hasBundleById(bundleId) else {
            throw CustomError.bundleNotFound
        }
        try deleteBundleById(bundleId)
    }

    func deleteUnusedBundles() {
        for bundleId in getDownloadedBundleIds() {
            tryDeleteUnusedBundle(bundleId)
        }
    }

    func downloadBundle(_ options: DownloadBundleOptions) async throws {
        // Check if the bundle already exists
        if hasBundleById(options.getBundleId()) {
            throw CustomError.bundleAlreadyExists
        }
        try await downloadBundleAndRecordFailure(options)
    }

    func downloadLatestBundle(_ options: DownloadLatestBundleOptions) async throws -> DownloadLatestBundleResult {
        return try await fetchCheckAndDownloadLatestBundle(FetchLatestBundleOptions(channel: options.getChannel()))
    }

    func fetchChannels(_ options: FetchChannelsOptions) async throws -> FetchChannelsResult {
        var parameters = [String: String]()
        if let limit = options.getLimit() {
            parameters["limit"] = String(limit)
        }
        if let offset = options.getOffset() {
            parameters["offset"] = String(offset)
        }
        if let query = options.getQuery() {
            parameters["query"] = query
        }
        let appId = try requireAppId()
        var urlComponents = URLComponents(string: "https://\(config.serverDomain)/v1/apps/\(appId)/channels")!
        if !parameters.isEmpty {
            urlComponents.queryItems = parameters.map { URLQueryItem(name: $0.key, value: $0.value) }
        }
        let url = try urlComponents.asURL()
        let response = try await self.httpClient.requestWithDeviceId(url: url, type: [GetChannelsResponseItem].self)
        if let error = response.error {
            CAPLog.print("[", LiveUpdatePlugin.tag, "] ", "Failed to fetch channels: \(error)")
            if response.response?.statusCode == 401 {
                throw CustomError.channelDiscoveryNotEnabled
            }
            if case .sessionTaskFailed(let taskError) = error {
                try handleRequestFailure(taskError)
            }
            if case .responseValidationFailed = error {
                throw CustomError.requestFailed(message: error.localizedDescription)
            }
            throw error
        }
        let items = response.value ?? []
        let channels = items.map { ChannelResult(id: $0.id, name: $0.name) }
        return FetchChannelsResult(channels: channels)
    }

    func fetchLatestBundle(_ options: FetchLatestBundleOptions) async throws -> FetchLatestBundleResult {
        let response = try await fetchCheck(options)
        return FetchLatestBundleResult(response)
    }

    func getBlockedBundleIds() -> [String] {
        return preferences.getBlockedBundleIds()
    }

    func getDeviceId() -> String {
        if let deviceId = pluginPreferences.getDeviceId() {
            return deviceId
        }
        // Before the first unlock after a restart, stored values and `identifierForVendor` cannot be read
        guard UIDevice.current.identifierForVendor != nil else {
            return ""
        }
        let deviceId = getLegacyDeviceId() ?? UUID().uuidString.lowercased()
        pluginPreferences.setDeviceId(deviceId)
        return deviceId
    }

    func getDownloadedBundleIds() -> [String] {
        let url = bundlesDirectoryUrl
        do {
            let pathExists = FileManager.default.fileExists(atPath: url.path)
            var files: [String] = []
            if pathExists {
                files = try FileManager.default.contentsOfDirectory(atPath: url.path)
            }
            return files
        } catch {
            return []
        }
    }

    func getVersionCode() -> String {
        guard let appVersionCode = Bundle.main.infoDictionary?["CFBundleVersion"] as? String else {
            return ""
        }
        return appVersionCode
    }

    func getVersionName() -> String {
        guard let appVersionName = Bundle.main.infoDictionary?["CFBundleShortVersionString"] as? String else {
            return ""
        }
        return appVersionName
    }

    /// Stores the current bundle as the previous bundle and resets the rollback flag after it read both.
    func ready() -> ReadyResult {
        let currentBundleId = getCurrentBundleId()
        let result = ReadyResult(currentBundleId: currentBundleId, previousBundleId: preferences.getPreviousBundleId(), rollback: rollbackPerformed)
        preferences.setPreviousBundleId(currentBundleId)
        rollbackPerformed = false
        return result
    }

    /// - Parameter bundleId: The bundle to use, which must be on disk. If `nil`, the default bundle will be used.
    func setBundleId(_ bundleId: String?) throws {
        if let bundleId = bundleId, !hasBundleById(bundleId) {
            throw CustomError.bundleNotFound
        }
        saveBundleId(bundleId)
    }

    func sync(_ options: SyncOptions) async throws -> SyncResult {
        let result = try await fetchCheckAndDownloadLatestBundle(FetchLatestBundleOptions(channel: options.getChannel()))
        if let bundleId = result.bundleId {
            saveBundleId(bundleId)
        }
        return SyncResult(customProperties: result.customProperties, nextBundleId: result.bundleId)
    }

    /// Deletes the bundle unless it is the current bundle or the bundle of the record.
    /// - Returns: `true` if the bundle does not exist anymore.
    @discardableResult
    func tryDeleteUnusedBundle(_ bundleId: String) -> Bool {
        guard hasBundleById(bundleId) else {
            return true
        }
        guard bundleId != getCurrentBundleId() && bundleId != preferences.getBundleId() else {
            return false
        }
        do {
            try deleteBundleById(bundleId)
            return true
        } catch {
            CAPLog.print("[", LiveUpdatePlugin.tag, "] ", "Failed to delete bundle with id: \(bundleId)")
            return false
        }
    }

    private static func buildLiveUpdateConfig(from appConfig: LiveUpdateAppConfig) -> LiveUpdateConfig {
        var config = LiveUpdateConfig()
        config.appId = appConfig.appId
        // ALWAYS block, because a rolled back bundle stays on disk until the next start and the next sync would use it again
        config.autoBlockRolledBackBundles = true
        config.defaultChannel = appConfig.channel
        if let httpTimeout = appConfig.httpTimeout {
            config.httpTimeout = httpTimeout
        }
        config.publicKey = appConfig.publicKey
        if let serverDomain = appConfig.serverDomain {
            config.serverDomain = serverDomain
        }
        config.versionCode = appConfig.versionCode
        config.versionName = appConfig.versionName
        return config
    }

    private func addBundle(bundleId: String, directory: URL) throws {
        // Search folder with index.html file
        guard let indexHtmlFile = self.searchIndexHtmlFile(url: directory) else {
            throw CustomError.bundleIndexHtmlMissing
        }

        // Create the bundles directory if it does not exist
        self.createBundlesDirectory()

        // Move the unzipped files to the bundles directory
        let bundlePath = self.buildBundlePathFor(bundleId: bundleId)
        do {
            try FileManager.default.moveItem(atPath: indexHtmlFile.deletingLastPathComponent().path, toPath: bundlePath)
        } catch where hasBundleById(bundleId) {
            // A concurrent download of the same bundle was installed first
            CAPLog.print("[", LiveUpdatePlugin.tag, "] ", "Bundle already installed: \(bundleId)")
        }
    }

    private func addBundleOfTypeManifest(bundleId: String, directory: URL) async throws {
        try addBundle(bundleId: bundleId, directory: directory)
    }

    private func addBundleOfTypeZip(bundleId: String, zipFile: URL) async throws {
        // Unzip the bundle
        let unzippedDirectory = try self.unzipDownloadedBundle(zipFile: zipFile)
        // Add the bundle
        try self.addBundle(bundleId: bundleId, directory: unzippedDirectory)
    }

    private func buildBundlePathFor(bundleId: String) -> String {
        return buildBundleURLFor(bundleId: bundleId).path
    }

    private func buildBundleURLFor(bundleId: String) -> URL {
        let url = bundlesDirectoryUrl.appendingPathComponent(bundleId)
        return url
    }

    private func buildCheckUrl(appId: String) throws -> URL {
        return try "https://\(config.serverDomain)/v1/live-updates/apps/\(appId)/checks".asURL()
    }

    private func buildCreateCheckRequest(_ options: FetchLatestBundleOptions, pendingFailure: UpdateFailure?) async -> CreateCheckRequest {
        let osVersion = await UIDevice.current.systemVersion
        return CreateCheckRequest(
            appVersionCode: config.versionCode ?? getVersionCode(),
            appVersionName: config.versionName ?? getVersionName(),
            bundleId: getCurrentBundleId(),
            channelName: options.getChannel() ?? getChannel(),
            customId: pluginPreferences.getCustomId(),
            deviceId: getDeviceId(),
            failure: pendingFailure.map { CreateCheckRequest.Failure(bundleId: $0.bundleId, reason: $0.reason) },
            osVersion: osVersion,
            platform: "ios",
            pluginVersion: LiveUpdatePlugin.version,
            runtime: "capacitor"
        )
    }

    private func buildDownloadDestination(file: URL) -> DownloadRequest.Destination {
        return { _, _ in
            // `removePreviousFile` ensures that a leftover file from a failed attempt does not fail the download
            return (file, [.createIntermediateDirectories, .removePreviousFile])
        }
    }

    private func buildDownloadProgressCallback(bundleId: String) -> (Progress) -> Void {
        return { progress in
            let downloadedBytes = progress.completedUnitCount
            let totalBytes = progress.totalUnitCount
            // The progress cannot be computed without a positive total
            guard totalBytes > 0 else {
                return
            }
            self.downloadBundleProgressListener?(downloadedBytes, totalBytes)
            let event = DownloadBundleProgressEvent(bundleId: bundleId, downloadedBytes: downloadedBytes, totalBytes: totalBytes)
            self.delegate?.handleDownloadBundleProgress(event)
        }
    }

    private func buildDownloadsDirectoryUrl() -> URL {
        return Self.downloadsDirectoryUrl
    }

    /// - Returns: The configured version name and version code, each only if it is set.
    ///   If none is set, the version name and version code of the native app.
    private func buildNativeVersion() -> String {
        switch (config.versionName, config.versionCode) {
        case (nil, nil):
            return "\(getVersionName()) (\(getVersionCode()))"
        case let (versionName?, nil):
            return versionName
        case let (nil, versionCode?):
            return "(\(versionCode))"
        case let (versionName?, versionCode?):
            return "\(versionName) (\(versionCode))"
        }
    }

    private func buildUrl(_ text: String) throws -> URL {
        guard let urlComponents = URLComponents(string: text) else {
            throw AFError.invalidURL(url: text)
        }
        return try urlComponents.asURL()
    }

    private func copyCurrentBundleFile(sourceHref: String, destination: URL) throws {
        let currentBundleId = getCurrentBundleId()
        let parentDirectory = destination.deletingLastPathComponent()
        try FileManager.default.createDirectory(at: parentDirectory, withIntermediateDirectories: true, attributes: nil)

        let sourceURL: URL
        if let currentBundleId = currentBundleId {
            sourceURL = buildBundleURLFor(bundleId: currentBundleId).appendingPathComponent(sourceHref)
        } else {
            guard let file = hostAppBundle?.url(forResource: sourceHref, withExtension: nil, subdirectory: Self.defaultWebAssetDir) else {
                // If the file does not exist in the current bundle, throw an error
                // We can use CustomError.unknown here since this error will not be handled by the user
                throw CustomError.unknown
            }
            sourceURL = file
        }

        try FileManager.default.copyItem(at: sourceURL, to: destination)
    }

    /// A file is copied from the first path of the current bundle with the same checksum. A file that cannot be copied is downloaded.
    /// - Returns: The files of the new manifest that must be downloaded, in the order of the new manifest.
    private func copyUnchangedFilesAndListFilesToDownload(_ latestManifest: Manifest, directory: URL) -> [ManifestItem] {
        let currentHrefsByChecksum = tryLoadCurrentManifest()?.mapFirstHrefsByChecksum() ?? [:]
        var itemsToDownload = [ManifestItem]()
        for item in latestManifest.items {
            let destination = directory.appendingPathComponent(item.href)
            if let sourceHref = currentHrefsByChecksum[item.checksum], tryCopyCurrentBundleFile(sourceHref: sourceHref, destination: destination) {
                continue
            }
            itemsToDownload.append(item)
        }
        return itemsToDownload
    }

    private func createBundlesDirectory() {
        let exists = FileManager.default.fileExists(atPath: bundlesDirectoryUrl.path)
        if !exists {
            do {
                try FileManager.default.createDirectory(at: bundlesDirectoryUrl, withIntermediateDirectories: true, attributes: nil)
            } catch {
                CAPLog.print("[", LiveUpdatePlugin.tag, "] ", "Failed to create bundles directory.")
            }
        }
    }

    private func createPublicKeyFromString(_ value: String) throws -> SecKey {
        let publicKeyAsBase64 = value
            .replacingOccurrences(of: "-----BEGIN PUBLIC KEY-----", with: "")
            .replacingOccurrences(of: "-----END PUBLIC KEY-----", with: "")
            .replacingOccurrences(of: "\n", with: "")
        guard let publicKeyData = Data(base64Encoded: publicKeyAsBase64) else {
            CAPLog.print("[", LiveUpdatePlugin.tag, "] ", "Failed to decode public key.")
            throw CustomError.publicKeyInvalid
        }
        let publicKeyAttributes: [CFString: Any] = [
            kSecAttrKeyType: kSecAttrKeyTypeRSA,
            kSecAttrKeyClass: kSecAttrKeyClassPublic,
            kSecAttrKeySizeInBits: 2048,
            kSecReturnPersistentRef: true
        ]
        var secKeyCreateWithDataError: Unmanaged<CFError>?
        guard let publicKey = SecKeyCreateWithData(publicKeyData as CFData, publicKeyAttributes as CFDictionary, &secKeyCreateWithDataError) else {
            if let error = secKeyCreateWithDataError?.takeRetainedValue() {
                CAPLog.print("[", LiveUpdatePlugin.tag, "] ", "Failed to create public key with error: \(error)")
            }
            throw CustomError.publicKeyInvalid
        }
        return publicKey
    }

    private func createTemporaryDownloadDirectory() throws -> URL {
        let temporaryDirectory = buildDownloadsDirectoryUrl().appendingPathComponent(UUID().uuidString)
        try FileManager.default.createDirectory(at: temporaryDirectory, withIntermediateDirectories: true, attributes: nil)
        return temporaryDirectory
    }

    /// Resets the bundle of the app to the default bundle if it was the deleted bundle.
    private func deleteBundleById(_ bundleId: String) throws {
        let isBundleOfRecord = bundleId == preferences.getBundleId()
        try FileManager.default.removeItem(atPath: buildBundlePathFor(bundleId: bundleId))
        if isBundleOfRecord {
            saveBundleId(nil)
        }
    }

    private func deleteUnusedBundlesOnce() {
        guard let appId = getAppId() else {
            return
        }
        Self.appIdsWithUnusedBundlesDeletedLock.lock()
        defer { Self.appIdsWithUnusedBundlesDeletedLock.unlock() }
        guard Self.appIdsWithUnusedBundlesDeleted.insert(appId).inserted else {
            return
        }
        // A web view may still show an older bundle after a sync, so the cleanup never runs later
        deleteUnusedBundles()
    }

    private func downloadAndVerifyFile(url: URL, file: URL, checksum: String?, signature: String?, callback: ((Progress) -> Void)?) async throws {
        let result = await httpClient.downloadWithDeviceId(url: url, destination: buildDownloadDestination(file: file), callback: callback)
        let response = try requireSuccessfulDownloadResponse(result)
        let checksum = checksum ?? LiveUpdateHttpClient.getChecksumFromResponse(response: response)
        let signature = signature ?? LiveUpdateHttpClient.getSignatureFromResponse(response: response)
        try verifyFile(url: file, checksum: checksum, signature: signature)
    }

    /// Records a failed download as the pending failure of the app, so that the next check reports it.
    private func downloadBundleAndRecordFailure(_ options: DownloadBundleOptions) async throws {
        do {
            try verifySignatureCanBeChecked(options)
            if options.getArtifactType() == .manifest {
                try await downloadBundleOfTypeManifest(options)
            } else {
                try await downloadBundleOfTypeZip(options)
            }
        } catch {
            if let appId = getAppId(), let reason = FailureReason(error: error) {
                preferences.trySetPendingFailure(UpdateFailure(appId: appId, bundleId: options.getBundleId(), reason: reason))
            }
            throw error
        }
    }

    private func downloadBundleFile(baseUrl: String, href: String, directory: URL, callback: ((Progress) -> Void)?) async throws -> URL {
        let fileURL = directory.appendingPathComponent(href)
        var parameters = [String: String]()
        parameters["href"] = href
        guard var urlComponents = URLComponents(string: baseUrl) else {
            throw AFError.invalidURL(url: baseUrl)
        }
        urlComponents.queryItems = parameters.map { URLQueryItem(name: $0.key, value: $0.value) }
        try await self.downloadAndVerifyFile(url: urlComponents.asURL(), file: fileURL, checksum: nil, signature: nil, callback: callback)
        return fileURL
    }

    private func downloadBundleFiles(_ options: DownloadBundleOptions, filesToDownload: [ManifestItem], directory: URL, callback: ((Progress) -> Void)?) async throws {
        let totalBytesToDownload = Int64(filesToDownload.map { $0.sizeInBytes }.reduce(0, +))
        actor TotalBytesDownloaded {
            var value: Int64 = 0
            func add(_ amount: Int64) {
                value += amount
            }
        }
        let totalBytesDownloaded = TotalBytesDownloaded()
        try await withThrowingTaskGroup(of: Void.self) { group in
            for fileToDownload in filesToDownload {
                group.addTask {
                    try await self.downloadManifestItem(fileToDownload, options: options, directory: directory, callback: { progress in
                        Task {
                            // Progress is only reported if the file is downloaded in chunks
                            if let callback = callback {
                                let totalBytesDownloaded = await totalBytesDownloaded.value
                                let totalProgress = Progress(totalUnitCount: totalBytesToDownload, completedUnitCount: progress.completedUnitCount + totalBytesDownloaded)
                                callback(totalProgress)
                            }
                        }
                    })
                    // Emit the current progress in case the file was not downloaded in chunks
                    if let callback = callback {
                        await totalBytesDownloaded.add(Int64(fileToDownload.sizeInBytes))
                        let totalBytesDownloaded = await totalBytesDownloaded.value
                        let totalProgress = Progress(totalUnitCount: totalBytesToDownload, completedUnitCount: totalBytesDownloaded)
                        callback(totalProgress)
                    }
                }
            }
            try await group.waitForAll()
            // Call the callback one last time to make sure the progress is at 100%
            if let callback = callback {
                let totalProgress = Progress(totalUnitCount: totalBytesToDownload, completedUnitCount: totalBytesToDownload)
                callback(totalProgress)
            }
        }
    }

    private func downloadBundleOfTypeManifest(_ options: DownloadBundleOptions) async throws {
        // Create a temporary directory that is deleted once the download completed or failed
        let temporaryDirectory = try createTemporaryDownloadDirectory()
        defer { tryDeleteDirectory(temporaryDirectory) }
        let latestManifestFile = try await downloadManifestFile(options, directory: temporaryDirectory)
        guard let latestManifest = try loadManifest(file: latestManifestFile) else {
            throw CustomError.manifestInvalid
        }
        let filesToDownload = copyUnchangedFilesAndListFilesToDownload(latestManifest, directory: temporaryDirectory)
        let callback = buildDownloadProgressCallback(bundleId: options.getBundleId())
        try await downloadBundleFiles(options, filesToDownload: filesToDownload, directory: temporaryDirectory, callback: callback)
        try await addBundleOfTypeManifest(bundleId: options.getBundleId(), directory: temporaryDirectory)
        let downloaded = filesToDownload.count
        let copied = latestManifest.items.count - downloaded
        CAPLog.print("[", LiveUpdatePlugin.tag, "] ", "Delta update: \(downloaded) files downloaded, \(copied) files copied.")
    }

    private func downloadBundleOfTypeZip(_ options: DownloadBundleOptions) async throws {
        // Create a temporary directory that is deleted once the download completed or failed
        let temporaryDirectory = try createTemporaryDownloadDirectory()
        defer { tryDeleteDirectory(temporaryDirectory) }
        let zipFile = temporaryDirectory.appendingPathComponent("bundle.zip")
        let callback = buildDownloadProgressCallback(bundleId: options.getBundleId())
        if let urlTemplate = options.urlTemplate {
            let url = try urlTemplate.buildFileUrl(checksum: options.requireChecksum())
            try await downloadZipFileWithUrlTemplate(url: url, file: zipFile, callback: callback)
            try verifyFirstFileWithUrlTemplate(zipFile, options: options)
        } else {
            let url = try buildUrl(options.getUrl())
            try await downloadAndVerifyFile(
                url: url,
                file: zipFile,
                checksum: options.getChecksum(),
                signature: options.getSignature(),
                callback: callback
            )
        }
        try await addBundleOfTypeZip(bundleId: options.getBundleId(), zipFile: zipFile)
    }

    /// Downloads the bundle if it is not on disk, or waits for a running download into the same bundle folder.
    private func downloadBundleOnce(_ bundle: CreateCheckResponse.Bundle) async throws {
        let options = DownloadBundleOptions(bundle: bundle)
        try await BundleDownloads.shared.run(bundleDirectory: buildBundleURLFor(bundleId: bundle.id)) { [self] in
            // ALWAYS check inside the operation, so that a download that just ended is never started again
            if !hasBundleById(options.getBundleId()) {
                try await downloadBundleAndRecordFailure(options)
            }
        }
    }

    /// Downloads without the device id header.
    private func downloadFileWithUrlTemplate(url: String, file: URL, callback: ((Progress) -> Void)?) async throws {
        let destination = buildDownloadDestination(file: file)
        let result = await httpClient.download(url: try buildUrl(url), destination: destination, callback: callback)
        _ = try requireSuccessfulDownloadResponse(result)
    }

    private func downloadManifestFile(_ options: DownloadBundleOptions, directory: URL) async throws -> URL {
        guard let urlTemplate = options.urlTemplate else {
            return try await downloadBundleFile(baseUrl: options.getUrl(), href: manifestFileName, directory: directory, callback: nil)
        }
        let file = directory.appendingPathComponent(manifestFileName)
        try await downloadFileWithUrlTemplate(url: urlTemplate.buildFileUrl(checksum: options.requireChecksum()), file: file, callback: nil)
        try verifyFirstFileWithUrlTemplate(file, options: options)
        return file
    }

    private func downloadManifestItem(_ item: ManifestItem, options: DownloadBundleOptions, directory: URL, callback: ((Progress) -> Void)?) async throws {
        guard let urlTemplate = options.urlTemplate else {
            _ = try await downloadBundleFile(baseUrl: options.getUrl(), href: item.href, directory: directory, callback: callback)
            return
        }
        let file = directory.appendingPathComponent(item.href)
        try await downloadFileWithUrlTemplate(url: urlTemplate.buildFileUrl(checksum: item.checksum), file: file, callback: callback)
        try verifyChecksum(url: file, expectedChecksum: item.checksum)
    }

    /// Downloads without the device id header and without compression.
    private func downloadZipFileWithUrlTemplate(url: String, file: URL, callback: ((Progress) -> Void)?) async throws {
        let destination = buildDownloadDestination(file: file)
        let result = await httpClient.downloadWithoutCompression(url: try buildUrl(url), destination: destination, callback: callback)
        _ = try requireSuccessfulDownloadResponse(result)
    }

    /// Resolves as "no update" while the server asked to wait.
    private func fetchCheck(_ options: FetchLatestBundleOptions) async throws -> CreateCheckResponse {
        let appId = try requireAppId()
        if isCheckWaiting(appId: appId) {
            CAPLog.print("[", LiveUpdatePlugin.tag, "] ", "No update available. No check was made because the server asked to wait.")
            return CreateCheckResponse.createWithoutUpdate()
        }
        let pendingFailure = getPendingFailure(appId: appId)
        let request = await buildCreateCheckRequest(options, pendingFailure: pendingFailure)
        let url = try buildCheckUrl(appId: appId)
        CAPLog.print("[", LiveUpdatePlugin.tag, "] Creating check: ", url)
        let response = try await httpClient.post(url: url, body: request)
        let checkResponse = try parseCheckResponse(response)
        if let retryAfterMs = checkResponse.retryAfterMs {
            startCheckWait(appId: appId, retryAfterMs: retryAfterMs)
        } else if let pendingFailure = pendingFailure {
            // Only a 200 comes without a wait, because every status other than 200, 429 and 503 throws.
            preferences.removeReportedFailure(pendingFailure)
        }
        return checkResponse
    }

    private func fetchCheckAndDownloadLatestBundle(_ options: FetchLatestBundleOptions) async throws -> DownloadLatestBundleResult {
        let response = try await fetchCheck(options)
        return try await handleDownloadLatestBundleCheckResponse(response)
    }

    private func getAppId() -> String? {
        guard let delegate = delegate else {
            return config.appId
        }
        return delegate.getAppId()
    }

    private func getChannel() -> String? {
        guard let delegate = delegate else {
            return config.defaultChannel
        }
        return delegate.getChannel()
    }

    /// - Returns: The sha256 checksum of the file at the given URL.
    private func getChecksumForFile(url: URL) throws -> String {
        let handle = try FileHandle(forReadingFrom: url)
        var hasher = SHA256()
        while autoreleasepool(invoking: {
            let nextChunk = handle.readData(ofLength: 2048)
            guard !nextChunk.isEmpty else { return false }
            hasher.update(data: nextChunk)
            return true
        }) { }
        let digest = hasher.finalize()
        return digest.map { String(format: "%02hhx", $0) }.joined()
    }

    /// - Returns: The bundle in use, or `nil` if the default bundle is in use.
    private func getCurrentBundleId() -> String? {
        guard let delegate = delegate else {
            return bundleId
        }
        return delegate.getCurrentBundleId()
    }

    /// - Returns: The device ID of an installation that ran the plugin before it stored one, or `nil` for a new installation.
    private func getLegacyDeviceId() -> String? {
        // Since 7.4.0 the plugin stores the version of the app at its first start, so the value marks a known installation
        guard pluginPreferences.getLastVersionCode() != nil else {
            return nil
        }
        return UIDevice.current.identifierForVendor?.uuidString.lowercased()
    }

    private func getPendingFailure(appId: String) -> UpdateFailure? {
        guard let pendingFailure = preferences.getPendingFailure(), pendingFailure.appId == appId else {
            return nil
        }
        return pendingFailure
    }

    private func handleDownloadLatestBundleCheckResponse(_ response: CreateCheckResponse) async throws -> DownloadLatestBundleResult {
        guard response.result == .available, let bundle = response.bundle else {
            return DownloadLatestBundleResult(bundle: nil)
        }
        if preferences.getBlockedBundleIds().contains(bundle.id) {
            CAPLog.print("[", LiveUpdatePlugin.tag, "] ", "Bundle is blocked and will not be downloaded.")
            return DownloadLatestBundleResult(bundle: nil)
        }
        if hasBundleById(bundle.id) {
            if bundle.id == getCurrentBundleId() {
                return DownloadLatestBundleResult(bundle: nil)
            }
            return DownloadLatestBundleResult(bundle: bundle)
        }
        if isSignatureVerificationFailureRecorded(bundleId: bundle.id) {
            CAPLog.print(
                "[", LiveUpdatePlugin.tag, "] ",
                "Bundle failed the signature verification with this public key before and will not be downloaded."
            )
            throw CustomError.signatureVerificationFailed
        }
        do {
            try await downloadBundleOnce(bundle)
        } catch {
            // Only a bundle with a URL template is checked against its checksum before its signature. So only then the bytes cannot be the cause.
            if bundle.urlTemplate != nil, case CustomError.signatureVerificationFailed = error {
                recordSignatureVerificationFailure(bundleId: bundle.id)
            }
            throw error
        }
        return DownloadLatestBundleResult(bundle: bundle)
    }

    private func handleRequestFailure(_ error: Error) throws -> Never {
        if let urlError = error as? URLError, urlError.code == .timedOut {
            throw CustomError.requestFailed(message: LiveUpdatePlugin.errorHttpTimeout)
        }
        throw CustomError.requestFailed(message: error.localizedDescription)
    }

    private func hasBundleById(_ bundleId: String) -> Bool {
        let path = buildBundlePathFor(bundleId: bundleId)
        return FileManager.default.fileExists(atPath: path)
    }

    private func isCheckWaiting(appId: String) -> Bool {
        Self.checkWaitsLock.lock()
        defer { Self.checkWaitsLock.unlock() }
        guard let checkWait = Self.checkWaits[appId] else {
            return false
        }
        // A clock that was set back to before the answer ends the wait, so that the wait never grows
        let now = Date()
        return now >= checkWait.start && now < checkWait.end
    }

    private func isSignatureVerificationFailureRecorded(bundleId: String) -> Bool {
        guard let failure = preferences.getSignatureVerificationFailure() else {
            return false
        }
        return failure.bundleId == bundleId && failure.publicKey == config.publicKey
    }

    private func isSignatureValid(url: URL, signature: String, publicKey: String) throws -> Bool {
        let publicKey = try createPublicKeyFromString(publicKey)
        guard let signatureData = Data(base64Encoded: signature) else {
            CAPLog.print("[", LiveUpdatePlugin.tag, "] ", "Failed to decode signature.")
            return false
        }

        // Create SHA256 digest
        var digestContext = CC_SHA256_CTX()
        CC_SHA256_Init(&digestContext)

        // Update the digest with the file's data
        let handle = try FileHandle(forReadingFrom: url)
        while autoreleasepool(invoking: {
            let nextChunk = handle.readData(ofLength: 2048)
            guard !nextChunk.isEmpty else { return false }
            nextChunk.withUnsafeBytes {
                _ = CC_SHA256_Update(&digestContext, $0.baseAddress, CC_LONG(nextChunk.count))
            }
            return true
        }) { }

        // Compute the digest
        var digest = Data(count: Int(CC_SHA256_DIGEST_LENGTH))
        digest.withUnsafeMutableBytes {
            _ = CC_SHA256_Final($0.bindMemory(to: UInt8.self).baseAddress, &digestContext)
        }

        // Verify the signature
        var secKeyVerifySignatureError: Unmanaged<CFError>?
        let signatureAlgorithm = SecKeyAlgorithm.rsaSignatureDigestPKCS1v15SHA256
        let verificationResult = SecKeyVerifySignature(publicKey, signatureAlgorithm, digest as CFData, signatureData as CFData, &secKeyVerifySignatureError)
        if let error = secKeyVerifySignatureError?.takeRetainedValue() {
            CAPLog.print("[", LiveUpdatePlugin.tag, "] ", "Failed to verify signature with error: \(error)")
        }
        return verificationResult
    }

    private func loadCurrentManifest() throws -> Manifest? {
        if let currentBundleId = getCurrentBundleId() {
            let manifestFileUrl = buildBundleURLFor(bundleId: currentBundleId).appendingPathComponent(manifestFileName)
            let manifestFileExists = FileManager.default.fileExists(atPath: manifestFileUrl.path)
            if manifestFileExists {
                return try loadManifest(file: manifestFileUrl)
            } else {
                return nil
            }
        } else if let hostAppBundle = hostAppBundle {
            let files = hostAppBundle.urls(forResourcesWithExtension: nil, subdirectory: Self.defaultWebAssetDir) ?? []
            let manifestFileUrl = files.first { $0.lastPathComponent == manifestFileName }
            if let manifestFileUrl = manifestFileUrl {
                return try loadManifest(file: manifestFileUrl)
            } else {
                return nil
            }
        } else {
            return nil
        }
    }

    /// - Returns: `nil` if the manifest cannot be used.
    private func loadManifest(file: URL) throws -> Manifest? {
        let data = try Data(contentsOf: file)
        return Manifest.parse(data)
    }

    private func logNoUpdateReason(_ response: CreateCheckResponse, statusCode: Int) {
        if statusCode != 200 {
            CAPLog.print("[", LiveUpdatePlugin.tag, "] ", "No update available. The server answered with status \(statusCode).")
        } else if response.result == .skipped {
            CAPLog.print("[", LiveUpdatePlugin.tag, "] ", "No update available. The check was skipped with the reason \(response.reason ?? "null").")
        } else if response.result == .upToDate {
            CAPLog.print("[", LiveUpdatePlugin.tag, "] ", "The app is up to date.")
        } else {
            CAPLog.print("[", LiveUpdatePlugin.tag, "] ", "No update available.")
        }
    }

    /// Throws if the server could not be reached or answered with a status other than 200, 429 and 503.
    private func parseCheckResponse(_ response: AFDataResponse<Data?>) throws -> CreateCheckResponse {
        let body = response.data.flatMap { String(bytes: $0, encoding: .utf8) }
        if let body = body {
            CAPLog.print("[", LiveUpdatePlugin.tag, "] Check response: ", body)
        }
        // A transfer that broke after the headers arrived is a failed request, not an answer.
        if case .sessionTaskFailed(let taskError)? = response.error {
            try handleRequestFailure(taskError)
        }
        guard let httpResponse = response.response else {
            let error: Error = response.error.map { $0.underlyingError ?? $0 } ?? CustomError.unknown
            throw error
        }
        let retryAfter = httpResponse.value(forHTTPHeaderField: "Retry-After")
        let checkResponse = try CreateCheckResponse.parse(statusCode: httpResponse.statusCode, retryAfter: retryAfter, body: body)
        if checkResponse.result != .available {
            logNoUpdateReason(checkResponse, statusCode: httpResponse.statusCode)
        }
        return checkResponse
    }

    private func recordSignatureVerificationFailure(bundleId: String) {
        guard let publicKey = config.publicKey else {
            return
        }
        preferences.trySetSignatureVerificationFailure(SignatureVerificationFailure(bundleId: bundleId, publicKey: publicKey))
    }

    private func requireAppId() throws -> String {
        guard let appId = getAppId(), !appId.isEmpty else {
            throw CustomError.appIdMissing
        }
        return appId
    }

    private func requireSuccessfulDownloadResponse(_ result: AFDownloadResponse<Data>) throws -> HTTPURLResponse {
        if let error = result.error {
            CAPLog.print("[", LiveUpdatePlugin.tag, "] ", "Failed to download file: \(error)")
            if case .sessionTaskFailed(let taskError) = error {
                try handleRequestFailure(taskError)
            }
            throw CustomError.requestFailed(message: LiveUpdatePlugin.errorDownloadFailed)
        }
        guard let response = result.response else {
            throw CustomError.unknown
        }
        return response
    }

    /// Writes the bundle of the record and tells the delegate.
    private func saveBundleId(_ bundleId: String?) {
        preferences.setBundleId(bundleId)
        delegate?.handleNextBundleSet(bundleId)
    }

    private func searchIndexHtmlFile(url: URL) -> URL? {
        do {
            let directoryContents = try FileManager.default.contentsOfDirectory(at: url, includingPropertiesForKeys: nil, options: [])
            if directoryContents.isEmpty {
                return nil
            }
            let fileNames = directoryContents.map { $0.lastPathComponent }
            if fileNames.contains("index.html") {
                return url.appendingPathComponent("index.html")
            } else {
                for fileUrl in directoryContents {
                    var isDirectory: ObjCBool = false
                    if FileManager.default.fileExists(atPath: fileUrl.path, isDirectory: &isDirectory) {
                        if isDirectory.boolValue {
                            if let indexHtmlFile = searchIndexHtmlFile(url: fileUrl) {
                                return indexHtmlFile
                            }
                        }
                    }
                }
            }
        } catch {
            CAPLog.print("[", LiveUpdatePlugin.tag, "] ", "Failed to search index.html file: \(error.localizedDescription)")
        }
        return nil
    }

    private func startCheckWait(appId: String, retryAfterMs: Int64) {
        Self.checkWaitsLock.lock()
        defer { Self.checkWaitsLock.unlock() }
        Self.checkWaits[appId] = DateInterval(start: Date(), duration: Double(retryAfterMs) / 1000.0)
    }

    /// - Returns: `true` if the file was copied.
    private func tryCopyCurrentBundleFile(sourceHref: String, destination: URL) -> Bool {
        do {
            try copyCurrentBundleFile(sourceHref: sourceHref, destination: destination)
            return true
        } catch {
            CAPLog.print("[", LiveUpdatePlugin.tag, "] ", "Failed to copy file: \(sourceHref)")
            return false
        }
    }

    private func tryDeleteDirectory(_ url: URL) {
        guard FileManager.default.fileExists(atPath: url.path) else {
            return
        }
        do {
            try FileManager.default.removeItem(at: url)
        } catch {
            CAPLog.print("[", LiveUpdatePlugin.tag, "] ", "Failed to delete directory: \(url.path)")
        }
    }

    /// - Returns: `nil` if the current bundle has no manifest or its manifest cannot be used, so that every file is downloaded.
    private func tryLoadCurrentManifest() -> Manifest? {
        do {
            return try loadCurrentManifest()
        } catch {
            CAPLog.print("[", LiveUpdatePlugin.tag, "] ", "Failed to load the current manifest: \(error.localizedDescription)")
            return nil
        }
    }

    private func unzipDownloadedBundle(zipFile: URL) throws -> URL {
        let destinationDirectory = zipFile.deletingLastPathComponent().appendingPathComponent("bundle")
        do {
            try FileManager.default.createDirectory(at: destinationDirectory, withIntermediateDirectories: true, attributes: nil)
            try FileManager.default.unzipItem(at: zipFile, to: destinationDirectory)
        } catch {
            throw CustomError.bundleUnzipFailed(underlyingError: error)
        }
        return destinationDirectory
    }

    private func verifyChecksum(url: URL, expectedChecksum: String) throws {
        let receivedChecksum: String
        do {
            receivedChecksum = try self.getChecksumForFile(url: url)
        } catch {
            throw CustomError.checksumCalculationFailed
        }
        if receivedChecksum != expectedChecksum {
            throw CustomError.checksumMismatch
        }
    }

    private func verifyFile(url: URL, checksum: String?, signature: String?) throws {
        if let publicKey = self.config.publicKey {
            try verifySignature(url: url, signature: signature, publicKey: publicKey)
        } else if let expectedChecksum = checksum {
            try verifyChecksum(url: url, expectedChecksum: expectedChecksum)
        }
    }

    /// Verifies the zip file or the manifest of a bundle with a URL template: the checksum always,
    /// and the signature as well if a public key is configured.
    private func verifyFirstFileWithUrlTemplate(_ file: URL, options: DownloadBundleOptions) throws {
        try verifyChecksum(url: file, expectedChecksum: options.requireChecksum())
        if let publicKey = config.publicKey {
            try verifySignature(url: file, signature: options.getSignature(), publicKey: publicKey)
        }
    }

    private func verifySignature(url: URL, signature: String?, publicKey: String) throws {
        guard let signature = signature else {
            throw CustomError.signatureMissing
        }
        let verified: Bool
        do {
            verified = try self.isSignatureValid(url: url, signature: signature, publicKey: publicKey)
        } catch {
            throw CustomError.signatureVerificationFailed
        }
        if !verified {
            throw CustomError.signatureVerificationFailed
        }
    }

    private func verifySignatureCanBeChecked(_ options: DownloadBundleOptions) throws {
        guard let publicKey = config.publicKey else {
            return
        }
        // Without a URL template, the signature can still come with the response of the download.
        if options.urlTemplate != nil && options.getSignature() == nil {
            throw CustomError.signatureMissing
        }
        _ = try createPublicKeyFromString(publicKey)
    }
}

/// De-duplicates concurrent downloads into the same bundle folder across all apps in the process.
/// A second caller for a folder that is already downloading awaits the running download.
/// The key is the folder, because apps with the same bundle ID can store their bundles in different folders.
private actor BundleDownloads {
    static let shared = BundleDownloads()

    private var tasks: [URL: Task<Void, Error>] = [:]

    func run(bundleDirectory: URL, operation: @escaping @Sendable () async throws -> Void) async throws {
        if let task = tasks[bundleDirectory] {
            return try await task.value
        }
        let task = Task { try await operation() }
        tasks[bundleDirectory] = task
        defer { tasks[bundleDirectory] = nil }
        try await task.value
    }
}

extension Progress {
    convenience init(totalUnitCount: Int64, completedUnitCount: Int64) {
        self.init(totalUnitCount: totalUnitCount)
        self.completedUnitCount = completedUnitCount
    }
}
