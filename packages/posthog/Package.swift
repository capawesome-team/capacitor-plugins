// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "CapawesomeCapacitorPosthog",
    platforms: [.iOS(.v16)],
    products: [
        .library(
            name: "CapawesomeCapacitorPosthog",
            targets: ["PosthogPlugin"])
    ],
    dependencies: [
        .package(url: "https://github.com/ionic-team/capacitor.git", from: "9.0.0"),
        .package(url: "https://github.com/PostHog/posthog-ios.git", .upToNextMajor(from: "4.3.0"))
    ],
    targets: [
        .target(
            name: "PosthogPlugin",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor"),
                .product(name: "PostHog", package: "posthog-ios")
            ],
            path: "ios/Sources/PosthogPlugin")
    ]
)
