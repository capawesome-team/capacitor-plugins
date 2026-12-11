// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "CapawesomeCapacitorAgeSignals",
    platforms: [.iOS(.v16)],
    products: [
        .library(
            name: "CapawesomeCapacitorAgeSignals",
            targets: ["AgeSignalsPlugin"])
    ],
    dependencies: [
        .package(url: "https://github.com/ionic-team/capacitor.git", from: "9.0.0")
    ],
    targets: [
        .target(
            name: "AgeSignalsPlugin",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor")
            ],
            path: "ios/Sources/AgeSignalsPlugin")
    ]
)
