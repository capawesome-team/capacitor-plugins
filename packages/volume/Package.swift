// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "CapawesomeCapacitorVolume",
    platforms: [.iOS(.v16)],
    products: [
        .library(
            name: "CapawesomeCapacitorVolume",
            targets: ["VolumePlugin"])
    ],
    dependencies: [
        .package(url: "https://github.com/ionic-team/capacitor.git", from: "9.0.0")
    ],
    targets: [
        .target(
            name: "VolumePlugin",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor")
            ],
            path: "ios/Sources/VolumePlugin")
    ]
)
