// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "CapawesomeCapacitorAssetManager",
    platforms: [.iOS(.v16)],
    products: [
        .library(
            name: "CapawesomeCapacitorAssetManager",
            targets: ["AssetManagerPlugin"])
    ],
    dependencies: [
        .package(url: "https://github.com/ionic-team/capacitor.git", from: "9.0.0")
    ],
    targets: [
        .target(
            name: "AssetManagerPlugin",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor")
            ],
            path: "ios/Sources/AssetManagerPlugin")
    ]
)
