import Foundation

/// The layer that shows the web app of a `LiveUpdateApp`. It provides the settings and the bundle in use and gets the events.
protocol LiveUpdateAppDelegate: AnyObject {
    func getAppId() -> String?
    func getChannel() -> String?
    func getCurrentBundleId() -> String?
    func handleDownloadBundleProgress(_ event: DownloadBundleProgressEvent)
    func handleNextBundleSet(_ bundleId: String?)
}
