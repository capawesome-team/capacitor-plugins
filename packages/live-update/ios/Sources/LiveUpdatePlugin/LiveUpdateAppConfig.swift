/// The configuration of a `LiveUpdateApp`. A value that is not set keeps the default of the plugin configuration.
public struct LiveUpdateAppConfig {
    /// The ID of the Capawesome Cloud app, a UUID.
    let appId: String
    let channel: String?
    /// The timeout of HTTP requests in milliseconds.
    let httpTimeout: Int?
    let publicKey: String?
    let serverDomain: String?
    /// The version code that checks send instead of the version code of the native app.
    /// Bundles synced on another version code are no longer used.
    let versionCode: String?
    /// The version name that checks send instead of the version name of the native app.
    /// Bundles synced on another version name are no longer used.
    let versionName: String?

    public init(appId: String, channel: String? = nil, httpTimeout: Int? = nil,
                publicKey: String? = nil, serverDomain: String? = nil, versionCode: String? = nil, versionName: String? = nil) {
        self.appId = appId
        self.channel = channel
        self.httpTimeout = httpTimeout
        self.publicKey = publicKey
        self.serverDomain = serverDomain
        self.versionCode = versionCode
        self.versionName = versionName
    }
}
