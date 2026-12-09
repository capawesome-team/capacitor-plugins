import Foundation
import Capacitor
import UIKit

/**
 * Please read the Capacitor iOS Plugin Development Guide
 * here: https://capacitorjs.com/docs/plugins/ios
 */
@objc(FilePickerPlugin)
public class FilePickerPlugin: CAPPlugin, CAPBridgedPlugin {
    public let identifier = "FilePickerPlugin"
    public let jsName = "FilePicker"
    public let pluginMethods: [CAPPluginMethod] = [
        CAPPluginMethod(name: "checkPermissions", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "convertHeicToJpeg", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "convertRawToJpeg", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "copyFile", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "pickFiles", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "pickImages", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "pickMedia", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "pickVideos", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "pickDirectory", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "requestPermissions", returnType: CAPPluginReturnPromise)
    ]
    public let errorPathMissing = "path must be provided."
    public let errorFileNotExist = "File does not exist."
    public let errorConvertFailed = "File could not be converted."
    public let errorPickFileCanceled = "pickFiles canceled."
    public let errorPickDirectoryCanceled = "pickDirectory canceled."
    public let errorUnknown = "Unknown error occurred."
    public let errorTemporaryCopyFailed = "An unknown error occurred while creating a temporary copy of the file."
    public let errorUnsupportedFileTypeIdentifier = "Unsupported file type identifier."
    public let pickerDismissedEvent = "pickerDismissed"
    private var implementation: FilePicker?
    private var savedCall: CAPPluginCall?

    override public func load() {
        self.implementation = FilePicker(self)
    }

    @objc override public func checkPermissions(_ call: CAPPluginCall) {
        rejectCallAsUnimplemented(call)
    }

    @objc func convertHeicToJpeg(_ call: CAPPluginCall) {
        guard let path = call.getString("path") else {
            call.reject(errorPathMissing)
            return
        }
        guard let url = implementation?.getFileUrlByPath(path) else {
            call.reject(errorFileNotExist)
            return
        }

        do {
            let jpegUrl = try implementation?.convertHeicToJpeg(url)
            guard let jpegUrl = jpegUrl else {
                call.reject(errorConvertFailed)
                return
            }

            var result = JSObject()
            result["path"] = jpegUrl.absoluteString
            call.resolve(result)
        } catch let error as NSError {
            call.reject(error.localizedDescription, nil, error)
        }
    }

    @objc func convertRawToJpeg(_ call: CAPPluginCall) {
        do {
            let options = try ConvertRawToJpegOptions(call)

            let jpegUrl = try implementation?.convertRawToJpeg(options.getUrl())
            guard let jpegUrl = jpegUrl else {
                call.reject(errorConvertFailed)
                return
            }

            var result = JSObject()
            result["path"] = jpegUrl.absoluteString
            call.resolve(result)
        } catch {
            call.reject(error.localizedDescription)
        }
    }

    @objc func copyFile(_ call: CAPPluginCall) {
        do {
            let options = try CopyFileOptions(call)
            try implementation?.copyFile(options) { error in
                if let error = error {
                    call.reject(error.localizedDescription)
                    return
                }
                call.resolve()
            }
        } catch {
            call.reject(error.localizedDescription)
        }
    }

    @objc func pickFiles(_ call: CAPPluginCall) {
        savedCall = call

        let options = PickFilesOptions(call)

        implementation?.openDocumentPicker(options)
    }

    @objc func pickDirectory(_ call: CAPPluginCall) {
        savedCall = call
        implementation?.openDirectoryPicker()
    }

    @objc func pickImages(_ call: CAPPluginCall) {
        savedCall = call

        let limit = call.getInt("limit", 0)
        let skipTranscoding = call.getBool("skipTranscoding", true)
        let ordered = call.getBool("ordered", false)

        implementation?.openImagePicker(limit: limit, skipTranscoding: skipTranscoding, ordered: ordered)
    }

    @objc func pickMedia(_ call: CAPPluginCall) {
        savedCall = call

        let limit = call.getInt("limit", 0)
        let skipTranscoding = call.getBool("skipTranscoding", true)
        let ordered = call.getBool("ordered", false)

        implementation?.openMediaPicker(limit: limit, skipTranscoding: skipTranscoding, ordered: ordered)
    }

    @objc func pickVideos(_ call: CAPPluginCall) {
        savedCall = call

        let limit = call.getInt("limit", 0)
        let skipTranscoding = call.getBool("skipTranscoding", true)
        let ordered = call.getBool("ordered", false)

        implementation?.openVideoPicker(limit: limit, skipTranscoding: skipTranscoding, ordered: ordered)
    }

    @objc override public func requestPermissions(_ call: CAPPluginCall) {
        rejectCallAsUnimplemented(call)
    }

    @objc func notifyPickerDismissedListener() {
        notifyListeners(pickerDismissedEvent, data: nil)
    }

    @objc func handleDocumentPickerResult(urls: [URL]?, error: String?) {
        guard let savedCall = savedCall else {
            return
        }
        if let error = error {
            savedCall.reject(error)
            return
        }
        guard let urls = urls else {
            savedCall.reject(errorPickFileCanceled)
            return
        }
        let readData = savedCall.getBool("readData", false)
        do {
            var result = JSObject()
            let filesResult = try urls.map {(url: URL) -> JSObject in
                var file = JSObject()
                if readData == true {
                    file["data"] = try implementation?.getDataFromUrl(url) ?? ""
                }
                let duration = implementation?.getDurationFromUrl(url)
                if let duration = duration {
                    file["duration"] = duration
                }
                let (height, width) = implementation?.getHeightAndWidthFromUrl(url) ?? (nil, nil)
                if let height = height {
                    file["height"] = height
                }
                if let width = width {
                    file["width"] = width
                }
                file["modifiedAt"] = implementation?.getModifiedAtFromUrl(url) ?? 0
                file["mimeType"] = implementation?.getMimeTypeFromUrl(url) ?? ""
                file["name"] = implementation?.getNameFromUrl(url) ?? ""
                file["path"] = implementation?.getPathFromUrl(url) ?? ""
                if let webPath = implementation?.getWebPathFromUrl(url) {
                    file["webPath"] = webPath
                }
                file["size"] = try implementation?.getSizeFromUrl(url) ?? -1
                return file
            }
            result["files"] = filesResult
            savedCall.resolve(result)
        } catch let error as NSError {
            savedCall.reject(error.localizedDescription, nil, error)
            return
        }
    }

    @objc func handleDirectoryPickerResult(path: String?, bookmark: String?, error: String?) {
        guard let savedCall = savedCall else {
            return
        }
        if let error = error {
            savedCall.reject(error)
            return
        }
        guard let path = path else {
            savedCall.reject(errorPickDirectoryCanceled)
            return
        }
        var result = JSObject()
        if let bookmark = bookmark {
            result["bookmark"] = bookmark
        }
        result["path"] = path
        savedCall.resolve(result)
    }

    private func rejectCallAsUnimplemented(_ call: CAPPluginCall) {
        call.unimplemented("This method is not implemented on this platform.")
    }
}
