// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "CapawesomeCapacitorIntercom",
    platforms: [.iOS(.v16)],
    products: [
        .library(
            name: "CapawesomeCapacitorIntercom",
            targets: ["IntercomPlugin"])
    ],
    dependencies: [
        .package(url: "https://github.com/ionic-team/capacitor.git", from: "9.0.0"),
        .package(url: "https://github.com/intercom/intercom-ios-sp.git", .upToNextMajor(from: "19.0.0"))
    ],
    targets: [
        .target(
            name: "IntercomPlugin",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor"),
                .product(name: "Intercom", package: "intercom-ios-sp")
            ],
            path: "ios/Sources/IntercomPlugin")
    ]
)
