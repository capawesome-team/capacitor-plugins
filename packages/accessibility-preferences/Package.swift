// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "CapawesomeCapacitorAccessibilityPreferences",
    platforms: [.iOS(.v16)],
    products: [
        .library(
            name: "CapawesomeCapacitorAccessibilityPreferences",
            targets: ["AccessibilityPreferencesPlugin"])
    ],
    dependencies: [
        .package(url: "https://github.com/ionic-team/capacitor.git", from: "9.0.0")
    ],
    targets: [
        .target(
            name: "AccessibilityPreferencesPlugin",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor")
            ],
            path: "ios/Sources/AccessibilityPreferencesPlugin")
    ]
)
