import Foundation
import Capacitor

@objc public class SetupOptions: NSObject {
    private let appUrl: String
    private let workspaceId: String

    init(call: CAPPluginCall) throws {
        guard let appUrl = call.getString("appUrl") else {
            throw CustomError.appUrlMissing
        }
        guard let workspaceId = call.getString("workspaceId") else {
            throw CustomError.workspaceIdMissing
        }
        self.appUrl = appUrl
        self.workspaceId = workspaceId
    }

    func getAppUrl() -> String {
        return appUrl
    }

    func getWorkspaceId() -> String {
        return workspaceId
    }
}
