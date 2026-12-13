import Foundation
import Capacitor
import LiveUpdatePlugin

/// Calls the native API of the live update plugin, so that the web page can test it.
@objc(LiveUpdateAppTestPlugin)
public class LiveUpdateAppTestPlugin: CAPPlugin, CAPBridgedPlugin {
    public let identifier = "LiveUpdateAppTestPlugin"
    public let jsName = "LiveUpdateAppTest"
    public let pluginMethods: [CAPPluginMethod] = [
        CAPPluginMethod(name: "fetchLatestBundle", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "getBundleDirectory", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "getBundleId", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "rollback", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "sync", returnType: CAPPluginReturnPromise)
    ]

    @objc func fetchLatestBundle(_ call: CAPPluginCall) {
        Task {
            do {
                let result = try await createLiveUpdateApp(call).fetchLatestBundle()
                call.resolve([
                    "bundleId": result.bundleId ?? NSNull(),
                    "customProperties": result.customProperties ?? NSNull()
                ])
            } catch {
                call.reject(error.localizedDescription)
            }
        }
    }

    @objc func getBundleDirectory(_ call: CAPPluginCall) {
        do {
            let directory = try createLiveUpdateApp(call).bundleDirectory
            call.resolve(["directory": directory?.path ?? NSNull()])
        } catch {
            call.reject(error.localizedDescription)
        }
    }

    @objc func getBundleId(_ call: CAPPluginCall) {
        do {
            let bundleId = try createLiveUpdateApp(call).bundleId
            call.resolve(["bundleId": bundleId ?? NSNull()])
        } catch {
            call.reject(error.localizedDescription)
        }
    }

    @objc func rollback(_ call: CAPPluginCall) {
        do {
            let app = try createLiveUpdateApp(call)
            guard let bundleId = call.getString("bundleId") ?? app.bundleId else {
                call.reject("The app has no bundle.")
                return
            }
            app.rollback(bundleId: bundleId)
            call.resolve()
        } catch {
            call.reject(error.localizedDescription)
        }
    }

    @objc func sync(_ call: CAPPluginCall) {
        Task {
            do {
                let app = try createLiveUpdateApp(call)
                app.downloadBundleProgressListener = { downloadedBytes, totalBytes in
                    CAPLog.print("Download progress: \(downloadedBytes)/\(totalBytes)")
                }
                let result = try await app.sync()
                call.resolve([
                    "nextBundleId": result.nextBundleId ?? NSNull(),
                    "customProperties": result.customProperties ?? NSNull()
                ])
            } catch {
                call.reject(error.localizedDescription)
            }
        }
    }

    private func createLiveUpdateApp(_ call: CAPPluginCall) throws -> LiveUpdateApp {
        let config = LiveUpdateAppConfig(appId: call.getString("appId", ""), channel: call.getString("channel"),
                                         versionCode: call.getString("versionCode"), versionName: call.getString("versionName"))
        return try LiveUpdateApp(config: config)
    }
}
