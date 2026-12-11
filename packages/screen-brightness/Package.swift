// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "CapawesomeCapacitorScreenBrightness",
    platforms: [.iOS(.v16)],
    products: [
        .library(
            name: "CapawesomeCapacitorScreenBrightness",
            targets: ["ScreenBrightnessPlugin"])
    ],
    dependencies: [
        .package(url: "https://github.com/ionic-team/capacitor.git", from: "9.0.0")
    ],
    targets: [
        .target(
            name: "ScreenBrightnessPlugin",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor")
            ],
            path: "ios/Sources/ScreenBrightnessPlugin")
    ]
)
