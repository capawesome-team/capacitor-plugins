// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "CapawesomeCapacitorTorch",
    platforms: [.iOS(.v16)],
    products: [
        .library(
            name: "CapawesomeCapacitorTorch",
            targets: ["TorchPlugin"])
    ],
    dependencies: [
        .package(url: "https://github.com/ionic-team/capacitor.git", from: "9.0.0")
    ],
    targets: [
        .target(
            name: "TorchPlugin",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor")
            ],
            path: "ios/Sources/TorchPlugin")
    ]
)
