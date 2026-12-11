// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "CapawesomeCapacitorMapsLauncher",
    platforms: [.iOS(.v16)],
    products: [
        .library(
            name: "CapawesomeCapacitorMapsLauncher",
            targets: ["MapsLauncherPlugin"])
    ],
    dependencies: [
        .package(url: "https://github.com/ionic-team/capacitor.git", from: "9.0.0")
    ],
    targets: [
        .target(
            name: "MapsLauncherPlugin",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor")
            ],
            path: "ios/Sources/MapsLauncherPlugin")
    ]
)
