// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "CapawesomeCapacitorLightSensor",
    platforms: [.iOS(.v16)],
    products: [
        .library(
            name: "CapawesomeCapacitorLightSensor",
            targets: ["LightSensorPlugin"])
    ],
    dependencies: [
        .package(url: "https://github.com/ionic-team/capacitor.git", from: "9.0.0")
    ],
    targets: [
        .target(
            name: "LightSensorPlugin",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor")
            ],
            path: "ios/Sources/LightSensorPlugin")
    ]
)
