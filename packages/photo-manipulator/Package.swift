// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "CapawesomeCapacitorPhotoManipulator",
    platforms: [.iOS(.v16)],
    products: [
        .library(
            name: "CapawesomeCapacitorPhotoManipulator",
            targets: ["PhotoManipulatorPlugin"])
    ],
    dependencies: [
        .package(url: "https://github.com/ionic-team/capacitor.git", from: "9.0.0")
    ],
    targets: [
        .target(
            name: "PhotoManipulatorPlugin",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor")
            ],
            path: "ios/Sources/PhotoManipulatorPlugin")
    ]
)
