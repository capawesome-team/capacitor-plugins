// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "CapawesomeCapacitorWallet",
    platforms: [.iOS(.v16)],
    products: [
        .library(
            name: "CapawesomeCapacitorWallet",
            targets: ["WalletPlugin"])
    ],
    dependencies: [
        .package(url: "https://github.com/ionic-team/capacitor.git", from: "9.0.0")
    ],
    targets: [
        .target(
            name: "WalletPlugin",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor")
            ],
            path: "ios/Sources/WalletPlugin")
    ]
)
