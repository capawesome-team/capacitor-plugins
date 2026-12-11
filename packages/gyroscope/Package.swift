// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "CapawesomeCapacitorGyroscope",
    platforms: [.iOS(.v16)],
    products: [
        .library(
            name: "CapawesomeCapacitorGyroscope",
            targets: ["GyroscopePlugin"])
    ],
    dependencies: [
        .package(url: "https://github.com/ionic-team/capacitor.git", from: "9.0.0")
    ],
    targets: [
        .target(
            name: "GyroscopePlugin",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor")
            ],
            path: "ios/Sources/GyroscopePlugin"),
        .testTarget(
            name: "GyroscopePluginTests",
            dependencies: ["GyroscopePlugin"],
            path: "ios/Tests/GyroscopePluginTests")
    ]
)
