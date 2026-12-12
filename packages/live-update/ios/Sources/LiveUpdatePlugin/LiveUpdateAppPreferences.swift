import Foundation
import Capacitor

/// The record of one Capawesome Cloud app on the device, keyed by its app ID.
/// All `LiveUpdateApp` objects of the same app ID share it.
final class LiveUpdateAppPreferences {
    private static let keyPrefix = "capawesome_capacitor_live_update_apps_" // NEVER CHANGE! Records on devices are stored under this key.

    let appId: String
    private let key: String
    private let userDefaults: UserDefaults

    init(userDefaults: UserDefaults, appId: String) {
        self.appId = appId
        self.key = Self.keyPrefix + appId
        self.userDefaults = userDefaults
    }

    func getBundleId() -> String? {
        return getRecord().bundleId
    }

    func getPendingFailure() -> UpdateFailure? {
        return getRecord().pendingFailure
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

    func setBundleId(_ bundleId: String) {
        var record = getRecord()
        record.bundleId = bundleId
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

        var bundleId: String?
        var nativeVersion: String?
        var pendingFailure: UpdateFailure?
        var version = Record.currentVersion
    }
}
