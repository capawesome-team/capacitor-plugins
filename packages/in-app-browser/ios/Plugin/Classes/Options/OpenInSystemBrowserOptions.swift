import Foundation
import Capacitor
import SafariServices
import UIKit

@objc public class OpenInSystemBrowserOptions: NSObject {
    let enterReaderMode: Bool
    let hideToolbarOnScroll: Bool
    let iosDismissButtonStyle: SFSafariViewController.DismissButtonStyle
    let toolbarBackgroundColor: UIColor?
    let url: URL

    init(_ call: CAPPluginCall) throws {
        self.enterReaderMode = call.getBool("enterReaderMode", false)
        self.hideToolbarOnScroll = call.getBool("hideToolbarOnScroll", false)
        self.iosDismissButtonStyle = OpenInSystemBrowserOptions.getIosDismissButtonStyleFromCall(call)
        self.toolbarBackgroundColor = try OpenInSystemBrowserOptions.getToolbarBackgroundColorFromCall(call)
        self.url = try OpenInSystemBrowserOptions.getUrlFromCall(call)
    }

    private static func getIosDismissButtonStyleFromCall(_ call: CAPPluginCall) -> SFSafariViewController.DismissButtonStyle {
        switch call.getString("iosDismissButtonStyle") {
        case "CANCEL":
            return .cancel
        case "CLOSE":
            return .close
        default:
            return .done
        }
    }

    private static func getToolbarBackgroundColorFromCall(_ call: CAPPluginCall) throws -> UIColor? {
        guard let toolbarBackgroundColor = call.getString("toolbarBackgroundColor") else {
            return nil
        }
        guard let color = InAppBrowserHelper.parseColor(toolbarBackgroundColor) else {
            throw CustomError.toolbarBackgroundColorInvalid
        }
        return color
    }

    private static func getUrlFromCall(_ call: CAPPluginCall) throws -> URL {
        guard let urlString = call.getString("url"), !urlString.isEmpty else {
            throw CustomError.urlMissing
        }
        guard let url = URL(string: urlString), let scheme = url.scheme, ["http", "https"].contains(scheme.lowercased()) else {
            throw CustomError.urlInvalid
        }
        return url
    }
}
