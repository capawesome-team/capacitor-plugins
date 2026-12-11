// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "CapawesomeCapacitorBadge",
    platforms: [.iOS(.v16)],
    products: [
        .library(
            name: "CapawesomeCapacitorBadge",
            targets: ["BadgePlugin"])
    ],
    dependencies: [
        .package(url: "https://github.com/ionic-team/capacitor.git", from: "9.0.0")
    ],
    targets: [
        .target(
            name: "BadgePlugin",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor")
            ],
            path: "ios/Sources/BadgePlugin",
            resources: [.copy("PrivacyInfo.xcprivacy")])
    ]
)
