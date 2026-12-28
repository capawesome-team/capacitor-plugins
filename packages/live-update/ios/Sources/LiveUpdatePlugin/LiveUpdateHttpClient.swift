import Foundation
import Capacitor
import Alamofire

public class LiveUpdateHttpClient: NSObject {

    /// Tries again after 1 and after 3 seconds. A timeout is not retried, because the app already waited for the whole `httpTimeout`.
    private static let downloadRetryPolicy = RetryPolicy(
        exponentialBackoffBase: 3,
        exponentialBackoffScale: 1,
        retryableHTTPStatusCodes: Set(500...599),
        retryableURLErrorCodes: RetryPolicy.defaultRetryableURLErrorCodes.subtracting([.timedOut])
    )
    private static let userAgent = "capawesome-capacitor-live-update/\(LiveUpdatePlugin.version) (ios)"

    private let config: LiveUpdateConfig
    private var deviceId: String?

    public static func getChecksumFromResponse(response: HTTPURLResponse) -> String? {
        guard let headers = response.allHeaderFields as? [String: String] else { return nil }
        return headers.first(where: { $0.key.lowercased() == "x-checksum" })?.value
    }

    public static func getSignatureFromResponse(response: HTTPURLResponse) -> String? {
        guard let headers = response.allHeaderFields as? [String: String] else { return nil }
        return headers.first(where: { $0.key.lowercased() == "x-signature" })?.value
    }

    init(config: LiveUpdateConfig) {
        self.config = config
    }

    public func setDeviceId(_ deviceId: String) {
        self.deviceId = deviceId
    }

    public func download(url: URL, destination: @escaping DownloadRequest.Destination, callback: ((Progress) -> Void)?) async -> AFDownloadResponse<Data> {
        return await download(buildRequest(url: url), destination: destination, callback: callback)
    }

    public func downloadWithDeviceId(url: URL, destination: @escaping DownloadRequest.Destination, callback: ((Progress) -> Void)?) async -> AFDownloadResponse<Data> {
        return await download(buildRequestWithDeviceId(url: url), destination: destination, callback: callback)
    }

    public func downloadWithoutCompression(url: URL, destination: @escaping DownloadRequest.Destination, callback: ((Progress) -> Void)?) async -> AFDownloadResponse<Data> {
        return await download(buildRequestWithoutCompression(url: url), destination: destination, callback: callback)
    }

    /// Resolves for every status code, so that the caller can read the status, the headers and the body of an error answer.
    public func post<T: Encodable>(url: URL, body: T) async throws -> AFDataResponse<Data?> {
        let request = try buildPostRequest(url: url, body: body)
        return await withCheckedContinuation { continuation in
            AF.request(request).response { response in
                continuation.resume(returning: response)
            }
        }
    }

    public func requestWithDeviceId<T: Decodable>(url: URL, type: T.Type) async throws -> AFDataResponse<T> {
        let request = buildRequestWithDeviceId(url: url)
        return try await withCheckedThrowingContinuation { continuation in
            AF.request(request).validate().responseDecodable(of: type) { response in
                continuation.resume(returning: response)
            }
        }
    }

    func buildRequest(url: URL) -> URLRequest {
        var request = URLRequest(url: url)
        // Ignore the URL cache so that a cached response is never replayed for a deterministic request URL
        request.cachePolicy = .reloadIgnoringLocalCacheData
        request.timeoutInterval = Double(config.httpTimeout) / 1000.0
        request.setValue(Self.userAgent, forHTTPHeaderField: "User-Agent")
        return request
    }

    func buildPostRequest<T: Encodable>(url: URL, body: T) throws -> URLRequest {
        var request = buildRequest(url: url)
        request.httpMethod = HTTPMethod.post.rawValue
        request.setValue("application/json", forHTTPHeaderField: "Content-Type")
        request.httpBody = try JSONEncoder().encode(body)
        return request
    }

    func buildRequestWithDeviceId(url: URL) -> URLRequest {
        var request = buildRequest(url: url)
        if let deviceId = deviceId, !deviceId.isEmpty {
            request.setValue(deviceId, forHTTPHeaderField: "X-Capawesome-Device-Id")
        }
        return request
    }

    func buildRequestWithoutCompression(url: URL) -> URLRequest {
        var request = buildRequest(url: url)
        // A compressed answer has no `Content-Length`, so the download progress would have no total
        request.setValue("identity", forHTTPHeaderField: "Accept-Encoding")
        return request
    }

    private func download(_ request: URLRequest, destination: @escaping DownloadRequest.Destination, callback: ((Progress) -> Void)?) async -> AFDownloadResponse<Data> {
        return await withCheckedContinuation { continuation in
            let download = AF.download(request, interceptor: Self.downloadRetryPolicy, to: destination)
            // `validate()` treats non-2xx responses as errors so that an error body is never saved as a bundle file
            download.validate().downloadProgress { [weak download] progress in
                // The body of an error answer is not a part of the file
                if let statusCode = download?.response?.statusCode, 200..<300 ~= statusCode {
                    callback?(progress)
                }
            }.responseData(emptyResponseCodes: [200, 204, 205]) { response in
                continuation.resume(returning: response)
            }
        }
    }
}
