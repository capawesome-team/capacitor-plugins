import Foundation
import Capacitor
import UIKit

@objc public class WebViewToolbarOptions: NSObject {
    let backgroundColor: UIColor?
    let closeButtonText: String
    let show: Bool
    let showNavigationButtons: Bool
    let showUrl: Bool
    let textColor: UIColor?
    let title: String?

    init(_ object: JSObject?) throws {
        self.backgroundColor = try WebViewToolbarOptions.getColorFromObject(
            object,
            key: "backgroundColor",
            invalidError: CustomError.backgroundColorInvalid
        )
        self.closeButtonText = object?["closeButtonText"] as? String ?? "Close"
        self.show = object?["show"] as? Bool ?? true
        self.showNavigationButtons = object?["showNavigationButtons"] as? Bool ?? false
        self.showUrl = object?["showUrl"] as? Bool ?? false
        self.textColor = try WebViewToolbarOptions.getColorFromObject(object, key: "textColor", invalidError: CustomError.textColorInvalid)
        self.title = object?["title"] as? String
    }

    private static func getColorFromObject(_ object: JSObject?, key: String, invalidError: Error) throws -> UIColor? {
        guard let value = object?[key] as? String else {
            return nil
        }
        guard let color = InAppBrowserHelper.parseColor(value) else {
            throw invalidError
        }
        return color
    }
}
