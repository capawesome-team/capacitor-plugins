// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "CapawesomeCapacitorSingular",
    platforms: [.iOS(.v16)],
    products: [
        .library(
            name: "CapawesomeCapacitorSingular",
            targets: ["SingularPlugin"])
    ],
    dependencies: [
        .package(url: "https://github.com/ionic-team/capacitor.git", from: "9.0.0"),
        .package(url: "https://github.com/singular-labs/Singular-iOS-SDK.git", .upToNextMajor(from: "12.16.0"))
    ],
    targets: [
        .target(
            name: "SingularPlugin",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor"),
                .product(name: "Singular", package: "Singular-iOS-SDK")
            ],
            path: "ios/Sources/SingularPlugin"),
        .testTarget(
            name: "SingularPluginTests",
            dependencies: ["SingularPlugin"],
            path: "ios/Tests/SingularPluginTests")
    ]
)
