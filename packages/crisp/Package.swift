// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "CapawesomeCapacitorCrisp",
    platforms: [.iOS(.v16)],
    products: [
        .library(
            name: "CapawesomeCapacitorCrisp",
            targets: ["CrispPlugin"])
    ],
    dependencies: [
        .package(url: "https://github.com/ionic-team/capacitor.git", from: "9.0.0"),
        .package(url: "https://github.com/crisp-im/crisp-sdk-ios.git", .upToNextMajor(from: "2.13.0"))
    ],
    targets: [
        .target(
            name: "CrispPlugin",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor"),
                .product(name: "Crisp", package: "crisp-sdk-ios")
            ],
            path: "ios/Plugin")
    ]
)
