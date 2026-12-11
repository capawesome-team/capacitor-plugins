// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "CapawesomeCapacitorTabBar",
    platforms: [.iOS(.v16)],
    products: [
        .library(
            name: "CapawesomeCapacitorTabBar",
            targets: ["TabBarPlugin"])
    ],
    dependencies: [
        .package(url: "https://github.com/ionic-team/capacitor.git", from: "9.0.0")
    ],
    targets: [
        .target(
            name: "TabBarPlugin",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor")
            ],
            path: "ios/Sources/TabBarPlugin"),
        .testTarget(
            name: "TabBarPluginTests",
            dependencies: ["TabBarPlugin"],
            path: "ios/Tests/TabBarPluginTests")
    ]
)
