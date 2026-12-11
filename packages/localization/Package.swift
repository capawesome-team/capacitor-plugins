// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "CapawesomeCapacitorLocalization",
    platforms: [.iOS(.v16)],
    products: [
        .library(
            name: "CapawesomeCapacitorLocalization",
            targets: ["LocalizationPlugin"])
    ],
    dependencies: [
        .package(url: "https://github.com/ionic-team/capacitor.git", from: "9.0.0")
    ],
    targets: [
        .target(
            name: "LocalizationPlugin",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor")
            ],
            path: "ios/Sources/LocalizationPlugin")
    ]
)
