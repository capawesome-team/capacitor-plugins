import Foundation
import Capacitor

/// The record of one web app on the device, stored under its name.
/// All objects of the same name share it.
class LiveUpdateAppPreferences {
    private static let keyPrefix = "capawesome_capacitor_live_update_apps_" // NEVER CHANGE! Records on devices are stored under this key.
    /// Guards every change of a record: apps of the same name can change their record on several threads at the same time.
    private static let lock = NSRecursiveLock()

    private let key: String
    private let userDefaults: UserDefaults

    init(userDefaults: UserDefaults, name: String) {
        self.key = Self.keyPrefix + name
        self.userDefaults = userDefaults
    }

    /// Keeps at most 100 blocked bundles. The oldest goes first.
    func addBlockedBundleId(_ bundleId: String) {
        Self.lock.lock()
        defer { Self.lock.unlock() }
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

    func getSignatureVerificationFailure() -> SignatureVerificationFailure? {
        return getRecord().signatureVerificationFailure
    }

    /// Removes the pending failure only if it is still the given one. A failure that was recorded since then is kept.
    func removeReportedFailure(_ failure: UpdateFailure) {
        updateRecord { record in
            guard record.pendingFailure == failure else {
                return
            }
            record.pendingFailure = nil
        }
    }

    /// Forgets the bundle if it was synced on another native version, because the bundle was built for that version.
    func resetBundleIdIfNativeVersionChanged(nativeVersion: String) {
        updateRecord { record in
            guard record.nativeVersion != nativeVersion else {
                return
            }
            record.bundleId = nil
            record.nativeVersion = nativeVersion
        }
    }

    func setBlockedBundleIds(_ bundleIds: [String]) {
        updateRecord { record in
            record.blockedBundleIds = bundleIds
        }
    }

    func setBundleId(_ bundleId: String?) {
        updateRecord { record in
            record.bundleId = bundleId
        }
    }

    func setPreviousBundleId(_ bundleId: String?) {
        updateRecord { record in
            record.previousBundleId = bundleId
        }
    }

    func trySetPendingFailure(_ failure: UpdateFailure) {
        updateRecord { record in
            record.pendingFailure = failure
        }
    }

    func trySetSignatureVerificationFailure(_ failure: SignatureVerificationFailure) {
        updateRecord { record in
            record.signatureVerificationFailure = failure
        }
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

    /// Reads, changes and writes the record in one step. It writes nothing if the change left the record as it was.
    /// NEVER call a function that changes the record inside `change`, because the write of this step would overwrite its change.
    private func updateRecord(_ change: (inout Record) -> Void) {
        Self.lock.lock()
        defer { Self.lock.unlock() }
        let storedRecord = getRecord()
        var record = storedRecord
        change(&record)
        guard record != storedRecord else {
            return
        }
        trySetRecord(record)
    }

    private struct Record: Codable, Equatable {
        static let currentVersion = 1

        var blockedBundleIds: [String]?
        var bundleId: String?
        var nativeVersion: String?
        var pendingFailure: UpdateFailure?
        var previousBundleId: String?
        var signatureVerificationFailure: SignatureVerificationFailure?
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
            signatureVerificationFailure = try? container.decodeIfPresent(SignatureVerificationFailure.self, forKey: .signatureVerificationFailure)
            version = try container.decode(Int.self, forKey: .version)
        }
    }
}
