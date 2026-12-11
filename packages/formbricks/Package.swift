// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "CapawesomeCapacitorFormbricks",
    platforms: [.iOS(.v16)],
    products: [
        .library(
            name: "CapawesomeCapacitorFormbricks",
            targets: ["FormbricksPlugin"])
    ],
    dependencies: [
        .package(url: "https://github.com/ionic-team/capacitor.git", from: "9.0.0"),
        .package(url: "https://github.com/formbricks/ios.git", .upToNextMajor(from: "2.3.0"))
    ],
    targets: [
        .target(
            name: "FormbricksPlugin",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor"),
                .product(name: "FormbricksSDK", package: "ios")
            ],
            path: "ios/Sources/FormbricksPlugin")
    ]
)
