// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "CapawesomeCapacitorMaplibre",
    platforms: [.iOS(.v16)],
    products: [
        .library(
            name: "CapawesomeCapacitorMaplibre",
            targets: ["MapLibrePlugin"])
    ],
    dependencies: [
        .package(url: "https://github.com/ionic-team/capacitor.git", from: "9.0.0"),
        .package(url: "https://github.com/maplibre/maplibre-gl-native-distribution.git", from: "6.28.0")
    ],
    targets: [
        .target(
            name: "MapLibrePlugin",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor"),
                .product(name: "MapLibre", package: "maplibre-gl-native-distribution")
            ],
            path: "ios/Plugin")
    ]
)
