import Foundation
import Capacitor

/**
 * Please read the Capacitor iOS Plugin Development Guide
 * here: https://capacitorjs.com/docs/plugins/ios
 */
@objc(PhotoEditorPlugin)
public class PhotoEditorPlugin: CAPPlugin, CAPBridgedPlugin {
    public let identifier = "PhotoEditorPlugin"
    public let jsName = "PhotoEditor"
    public let pluginMethods: [CAPPluginMethod] = [
        CAPPluginMethod(name: "editPhoto", returnType: CAPPluginReturnPromise)
    ]
    private let implementation = PhotoEditor()

    @objc func editPhoto(_ call: CAPPluginCall) {
        rejectCallAsUnimplemented(call)
    }

    private func rejectCallAsUnimplemented(_ call: CAPPluginCall) {
        call.unimplemented("This method is not implemented on this platform.")
    }
}
