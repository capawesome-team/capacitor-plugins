// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "CapawesomeCapacitorFlic",
    platforms: [.iOS(.v16)],
    products: [
        .library(
            name: "CapawesomeCapacitorFlic",
            targets: ["FlicPlugin"])
    ],
    dependencies: [
        .package(url: "https://github.com/ionic-team/capacitor.git", from: "9.0.0")
    ],
    targets: [
        .target(
            name: "FlicPlugin",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor"),
                .target(name: "flic2lib")
            ],
            path: "ios/Sources/FlicPlugin"),
        .binaryTarget(
            name: "flic2lib",
            path: "ios/flic2lib.xcframework")
    ]
)
