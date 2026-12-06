// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "CapawesomeCapacitorFerrostarNavigation",
    platforms: [.iOS(.v16)],
    products: [
        .library(
            name: "CapawesomeCapacitorFerrostarNavigation",
            targets: ["FerrostarNavigationPlugin"])
    ],
    dependencies: [
        .package(url: "https://github.com/ionic-team/capacitor.git", from: "9.0.0"),
        // Ferrostar changes its API in minor releases, so only patch releases are accepted (like `$ferrostarVersion` on Android)
        .package(url: "https://github.com/stadiamaps/ferrostar.git", .upToNextMinor(from: "0.59.0"))
    ],
    targets: [
        .target(
            name: "FerrostarNavigationPlugin",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor"),
                .product(name: "FerrostarCore", package: "ferrostar")
            ],
            path: "ios/Plugin")
    ]
)
