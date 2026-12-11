import Foundation
import Capacitor

/**
 * Please read the Capacitor iOS Plugin Development Guide
 * here: https://capacitorjs.com/docs/plugins/ios
 */
@objc(AppShortcutsPlugin)
public class AppShortcutsPlugin: CAPPlugin, CAPBridgedPlugin {
    public let identifier = "AppShortcutsPlugin"
    public let jsName = "AppShortcuts"
    public let pluginMethods: [CAPPluginMethod] = [
        CAPPluginMethod(name: "get", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "set", returnType: CAPPluginReturnPromise),
        CAPPluginMethod(name: "clear", returnType: CAPPluginReturnPromise)
    ]
    public let eventClick = "click"
    public let tag = "AppShortcuts"

    private static let loadedPlugins = NSHashTable<AppShortcutsPlugin>.weakObjects()
    private static var pendingShortcutItem: UIApplicationShortcutItem?

    private var implementation: AppShortcuts?

    /// Notifies the `click` listeners. An item that arrives before the plugin is loaded is kept until then.
    @objc public static func handleShortcutItem(_ shortcutItem: UIApplicationShortcutItem) {
        let plugins = loadedPlugins.allObjects
        guard !plugins.isEmpty else {
            pendingShortcutItem = shortcutItem
            return
        }
        plugins.forEach { $0.notifyClickListeners(ClickEvent(shortcutItem)) }
    }

    override public func load() {
        super.load()
        self.implementation = AppShortcuts(getAppShortcutConfig())
        Self.loadedPlugins.add(self)
        if let shortcutItem = Self.pendingShortcutItem {
            Self.pendingShortcutItem = nil
            notifyClickListeners(ClickEvent(shortcutItem))
        }
    }

    @objc public func notifyClickListeners(_ event: ClickEvent) {
        if let event = event.toJSObject() as? JSObject {
            notifyListeners(eventClick, data: event, retainUntilConsumed: true)
        }
    }

    @objc func get(_ call: CAPPluginCall) {
        implementation?.get(completion: { result in
            if let result = result.toJSObject() as? JSObject {
                self.resolveCall(call, result)
            }
        })
    }

    @objc func set(_ call: CAPPluginCall) {
        do {
            let options = try SetOptions(call: call)
            implementation?.set(shortcuts: options.getShortcuts, completion: { error in
                if let error = error {
                    self.rejectCall(call, error)
                } else {
                    self.resolveCall(call, nil)
                }
            })
        } catch let error {
            rejectCall(call, error)
        }
    }

    @objc func clear(_ call: CAPPluginCall) {
        implementation?.clear(completion: { error in
            if let error = error {
                self.rejectCall(call, error)
            } else {
                self.resolveCall(call, nil)
            }
        })
    }

    private func rejectCall(_ call: CAPPluginCall, _ error: Error) {
        CAPLog.print("[", self.tag, "] ", error)
        call.reject(error.localizedDescription)
    }

    private func resolveCall(_ call: CAPPluginCall, _ result: JSObject?) {
        if let result {
            call.resolve(result)
        } else {
            call.resolve()
        }
    }

    private func getAppShortcutConfig() -> AppShortcutsConfig {
        var config = AppShortcutsConfig()
        if let shortcuts = getConfig().getArray("shortcuts") as? [JSObject] {
            do {
                config.shortcuts = try AppShortcutsPluginHelper.getShortcutItemsFromJSArray(shortcuts: shortcuts)
            } catch {
                return config
            }
        }
        return config
    }
}
