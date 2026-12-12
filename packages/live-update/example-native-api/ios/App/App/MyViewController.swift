import Capacitor

class MyViewController: CAPBridgeViewController {
    override func capacitorDidLoad() {
        // Capacitor finds plugins only in packages, so a plugin of the app target is registered by hand.
        bridge?.registerPluginInstance(LiveUpdateAppTestPlugin())
    }
}
