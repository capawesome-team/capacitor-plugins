// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "CapawesomeCapacitorAppIntegrity",
    platforms: [.iOS(.v16)],
    products: [
        .library(
            name: "CapawesomeCapacitorAppIntegrity",
            targets: ["AppIntegrityPlugin"])
    ],
    dependencies: [
        .package(url: "https://github.com/ionic-team/capacitor.git", from: "9.0.0")
    ],
    targets: [
        .target(
            name: "AppIntegrityPlugin",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor")
            ],
            path: "ios/Sources/AppIntegrityPlugin")
    ]
)
