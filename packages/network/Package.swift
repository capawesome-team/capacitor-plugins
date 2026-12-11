// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "CapawesomeCapacitorNetwork",
    platforms: [.iOS(.v16)],
    products: [
        .library(
            name: "CapawesomeCapacitorNetwork",
            targets: ["NetworkPlugin"])
    ],
    dependencies: [
        .package(url: "https://github.com/ionic-team/capacitor.git", from: "9.0.0")
    ],
    targets: [
        .target(
            name: "NetworkPlugin",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor")
            ],
            path: "ios/Sources/NetworkPlugin"),
        .testTarget(
            name: "NetworkPluginTests",
            dependencies: ["NetworkPlugin"],
            path: "ios/Tests/NetworkPluginTests")
    ]
)
