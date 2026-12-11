// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "CapawesomeCapacitorThermalState",
    platforms: [.iOS(.v16)],
    products: [
        .library(
            name: "CapawesomeCapacitorThermalState",
            targets: ["ThermalStatePlugin"])
    ],
    dependencies: [
        .package(url: "https://github.com/ionic-team/capacitor.git", from: "9.0.0")
    ],
    targets: [
        .target(
            name: "ThermalStatePlugin",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor")
            ],
            path: "ios/Sources/ThermalStatePlugin")
    ]
)
