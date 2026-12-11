// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "CapawesomeCapacitorProximitySensor",
    platforms: [.iOS(.v16)],
    products: [
        .library(
            name: "CapawesomeCapacitorProximitySensor",
            targets: ["ProximitySensorPlugin"])
    ],
    dependencies: [
        .package(url: "https://github.com/ionic-team/capacitor.git", from: "9.0.0")
    ],
    targets: [
        .target(
            name: "ProximitySensorPlugin",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor")
            ],
            path: "ios/Sources/ProximitySensorPlugin"),
        .testTarget(
            name: "ProximitySensorPluginTests",
            dependencies: ["ProximitySensorPlugin"],
            path: "ios/Tests/ProximitySensorPluginTests")
    ]
)
