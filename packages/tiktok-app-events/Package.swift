// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "CapawesomeCapacitorTiktokAppEvents",
    platforms: [.iOS(.v16)],
    products: [
        .library(
            name: "CapawesomeCapacitorTiktokAppEvents",
            targets: ["TiktokAppEventsPlugin"])
    ],
    dependencies: [
        .package(url: "https://github.com/ionic-team/capacitor.git", from: "9.0.0"),
        .package(url: "https://github.com/tiktok/tiktok-business-ios-sdk.git", .upToNextMajor(from: "1.7.2"))
    ],
    targets: [
        .target(
            name: "TiktokAppEventsPlugin",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor"),
                .product(name: "TikTokBusinessSDK", package: "tiktok-business-ios-sdk")
            ],
            path: "ios/Sources/TiktokAppEventsPlugin")
    ]
)
