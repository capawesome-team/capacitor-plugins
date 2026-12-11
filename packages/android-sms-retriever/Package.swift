// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "CapawesomeCapacitorAndroidSmsRetriever",
    platforms: [.iOS(.v16)],
    products: [
        .library(
            name: "CapawesomeCapacitorAndroidSmsRetriever",
            targets: ["AndroidSmsRetrieverPlugin"])
    ],
    dependencies: [
        .package(url: "https://github.com/ionic-team/capacitor.git", from: "9.0.0")
    ],
    targets: [
        .target(
            name: "AndroidSmsRetrieverPlugin",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor")
            ],
            path: "ios/Sources/AndroidSmsRetrieverPlugin")
    ]
)
