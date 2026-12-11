// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "CapawesomeCapacitorActionSheet",
    platforms: [.iOS(.v16)],
    products: [
        .library(
            name: "CapawesomeCapacitorActionSheet",
            targets: ["ActionSheetPlugin"])
    ],
    dependencies: [
        .package(url: "https://github.com/ionic-team/capacitor.git", from: "9.0.0")
    ],
    targets: [
        .target(
            name: "ActionSheetPlugin",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor")
            ],
            path: "ios/Sources/ActionSheetPlugin")
    ]
)
