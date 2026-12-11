// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "CapawesomeCapacitorSuperwall",
    platforms: [.iOS(.v16)],
    products: [
        .library(
            name: "CapawesomeCapacitorSuperwall",
            targets: ["SuperwallPlugin"])
    ],
    dependencies: [
        .package(url: "https://github.com/ionic-team/capacitor.git", from: "9.0.0"),
        .package(url: "https://github.com/superwall/Superwall-iOS.git", from: "4.11.0")
    ],
    targets: [
        .target(
            name: "SuperwallPlugin",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor"),
                .product(name: "SuperwallKit", package: "Superwall-iOS")
            ],
            path: "ios/Sources/SuperwallPlugin")
    ]
)
