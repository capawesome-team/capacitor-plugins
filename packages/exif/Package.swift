// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "CapawesomeCapacitorExif",
    platforms: [.iOS(.v16)],
    products: [
        .library(
            name: "CapawesomeCapacitorExif",
            targets: ["ExifPlugin"])
    ],
    dependencies: [
        .package(url: "https://github.com/ionic-team/capacitor.git", from: "9.0.0")
    ],
    targets: [
        .target(
            name: "ExifPlugin",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor")
            ],
            path: "ios/Sources/ExifPlugin")
    ]
)
