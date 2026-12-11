// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "CapawesomeCapacitorSystemWebview",
    platforms: [.iOS(.v16)],
    products: [
        .library(
            name: "CapawesomeCapacitorSystemWebview",
            targets: ["SystemWebviewPlugin"])
    ],
    dependencies: [
        .package(url: "https://github.com/ionic-team/capacitor.git", from: "9.0.0")
    ],
    targets: [
        .target(
            name: "SystemWebviewPlugin",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor")
            ],
            path: "ios/Sources/SystemWebviewPlugin")
    ]
)
