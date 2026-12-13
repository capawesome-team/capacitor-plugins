import Foundation
import Capacitor

/// The record of one web app on the device, stored under its name.
/// All objects of the same name share it.
class LiveUpdateAppPreferences {
    private static let keyPrefix = "capawesome_capacitor_live_update_apps_" // NEVER CHANGE! Records on devices are stored under this key.

    private let key: String
    private let userDefaults: UserDefaults

    init(userDefaults: UserDefaults, name: String) {
        self.key = Self.keyPrefix + name
        self.userDefaults = userDefaults
    }

    /// Keeps at most 100 blocked bundles. The oldest goes first.
    func addBlockedBundleId(_ bundleId: String) {
        var blockedBundleIds = getBlockedBundleIds()
        if blockedBundleIds.contains(bundleId) {
            return
        }
        if blockedBundleIds.count >= 100 {
            blockedBundleIds.removeFirst()
        }
        blockedBundleIds.append(bundleId)
        setBlockedBundleIds(blockedBundleIds)
    }

    func clearBlockedBundleIds() {
        setBlockedBundleIds([])
    }

    func getBlockedBundleIds() -> [String] {
        return getRecord().blockedBundleIds ?? []
    }

    func getBundleId() -> String? {
        return getRecord().bundleId
    }

    func getPendingFailure() -> UpdateFailure? {
        return getRecord().pendingFailure
    }

    func getPreviousBundleId() -> String? {
        return getRecord().previousBundleId
    }

    /// Removes the pending failure only if it is still the given one. A failure that was recorded since then is kept.
    func removeReportedFailure(_ failure: UpdateFailure) {
        var record = getRecord()
        guard record.pendingFailure == failure else {
            return
        }
        record.pendingFailure = nil
        trySetRecord(record)
    }

    /// Forgets the bundle if it was synced on another native version, because the bundle was built for that version.
    func resetBundleIdIfNativeVersionChanged(nativeVersion: String) {
        var record = getRecord()
        guard record.nativeVersion != nativeVersion else {
            return
        }
        record.bundleId = nil
        record.nativeVersion = nativeVersion
        trySetRecord(record)
    }

    func setBlockedBundleIds(_ bundleIds: [String]) {
        var record = getRecord()
        record.blockedBundleIds = bundleIds
        trySetRecord(record)
    }

    func setBundleId(_ bundleId: String?) {
        var record = getRecord()
        record.bundleId = bundleId
        trySetRecord(record)
    }

    func setPreviousBundleId(_ bundleId: String?) {
        var record = getRecord()
        record.previousBundleId = bundleId
        trySetRecord(record)
    }

    func trySetPendingFailure(_ failure: UpdateFailure) {
        var record = getRecord()
        record.pendingFailure = failure
        trySetRecord(record)
    }

    /// - Returns: An empty record if none is stored or the stored one cannot be read.
    private func getRecord() -> Record {
        guard let data = userDefaults.data(forKey: key),
              let record = try? JSONDecoder().decode(Record.self, from: data),
              record.version == Record.currentVersion else {
            return Record()
        }
        return record
    }

    private func trySetRecord(_ record: Record) {
        do {
            userDefaults.set(try JSONEncoder().encode(record), forKey: key)
        } catch {
            CAPLog.print("[", LiveUpdatePlugin.tag, "] ", "Failed to store the record of the app: ", error.localizedDescription)
        }
    }

    private struct Record: Codable {
        static let currentVersion = 1

        var blockedBundleIds: [String]?
        var bundleId: String?
        var nativeVersion: String?
        var pendingFailure: UpdateFailure?
        var previousBundleId: String?
        var version = Record.currentVersion

        init() {}

        /// Reads each field on its own, so that one unreadable field never drops the others.
        init(from decoder: Decoder) throws {
            let container = try decoder.container(keyedBy: CodingKeys.self)
            blockedBundleIds = try? container.decodeIfPresent([String].self, forKey: .blockedBundleIds)
            bundleId = try? container.decodeIfPresent(String.self, forKey: .bundleId)
            nativeVersion = try? container.decodeIfPresent(String.self, forKey: .nativeVersion)
            pendingFailure = try? container.decodeIfPresent(UpdateFailure.self, forKey: .pendingFailure)
            previousBundleId = try? container.decodeIfPresent(String.self, forKey: .previousBundleId)
            version = try container.decode(Int.self, forKey: .version)
        }
    }
}
