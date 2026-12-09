import Foundation
import UIKit

@objc public class AppIcon: NSObject {
    let plugin: AppIconPlugin

    init(plugin: AppIconPlugin) {
        self.plugin = plugin
    }

    @objc public func getCurrentIcon() -> GetCurrentIconResult {
        let icon = UIApplication.shared.alternateIconName
        return GetCurrentIconResult(icon: icon)
    }

    @objc public func isAvailable() -> IsAvailableResult {
        return IsAvailableResult(available: supportsAlternateIcons())
    }

    @objc public func resetIcon(completion: @escaping (Error?) -> Void) {
        setAlternateIconName(nil, failure: CustomError.changeFailed, completion: completion)
    }

    @objc public func setIcon(_ options: SetIconOptions, completion: @escaping (Error?) -> Void) {
        setAlternateIconName(options.icon, failure: CustomError.iconNotFound, completion: completion)
    }

    @objc public func supportsAlternateIcons() -> Bool {
        return UIApplication.shared.supportsAlternateIcons
    }

    private func setAlternateIconName(_ name: String?, failure: CustomError, completion: @escaping (Error?) -> Void) {
        DispatchQueue.main.async {
            UIApplication.shared.setAlternateIconName(name) { error in
                if error != nil {
                    completion(failure)
                    return
                }
                completion(nil)
            }
        }
    }
}
