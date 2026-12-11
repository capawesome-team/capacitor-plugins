// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "CapawesomeCapacitorRealtimekit",
    platforms: [.iOS(.v16)],
    products: [
        .library(
            name: "CapawesomeCapacitorRealtimekit",
            targets: ["RealtimeKitPlugin"])
    ],
    dependencies: [
        .package(url: "https://github.com/ionic-team/capacitor.git", from: "9.0.0"),
        .package(url: "https://github.com/cloudflare/realtimekit-ios-core.git", exact: "3.3.0"),
        .package(url: "https://github.com/cloudflare/realtimekit-ios-ui.git", exact: "3.3.0")
    ],
    targets: [
        .target(
            name: "RealtimeKitPlugin",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor"),
                .product(name: "RealtimeKitUI", package: "realtimekit-ios-ui")
            ],
            path: "ios/Sources/RealtimeKitPlugin")
    ]
)
