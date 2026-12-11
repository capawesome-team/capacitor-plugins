// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "CapawesomeCapacitorNavigationBar",
    platforms: [.iOS(.v16)],
    products: [
        .library(
            name: "CapawesomeCapacitorNavigationBar",
            targets: ["NavigationBarPlugin"])
    ],
    dependencies: [
        .package(url: "https://github.com/ionic-team/capacitor.git", from: "9.0.0")
    ],
    targets: [
        .target(
            name: "NavigationBarPlugin",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor")
            ],
            path: "ios/Sources/NavigationBarPlugin")
    ]
)
