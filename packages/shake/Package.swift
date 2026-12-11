// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "CapawesomeCapacitorShake",
    platforms: [.iOS(.v16)],
    products: [
        .library(
            name: "CapawesomeCapacitorShake",
            targets: ["ShakePlugin"])
    ],
    dependencies: [
        .package(url: "https://github.com/ionic-team/capacitor.git", from: "9.0.0")
    ],
    targets: [
        .target(
            name: "ShakePlugin",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor")
            ],
            path: "ios/Sources/ShakePlugin")
    ]
)
