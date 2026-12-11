// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "CapawesomeCapacitorCompass",
    platforms: [.iOS(.v16)],
    products: [
        .library(
            name: "CapawesomeCapacitorCompass",
            targets: ["CompassPlugin"])
    ],
    dependencies: [
        .package(url: "https://github.com/ionic-team/capacitor.git", from: "9.0.0")
    ],
    targets: [
        .target(
            name: "CompassPlugin",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor")
            ],
            path: "ios/Sources/CompassPlugin")
    ]
)
