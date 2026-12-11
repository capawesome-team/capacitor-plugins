// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "CapawesomeCapacitorCloudinary",
    platforms: [.iOS(.v16)],
    products: [
        .library(
            name: "CapawesomeCapacitorCloudinary",
            targets: ["CloudinaryPlugin"])
    ],
    dependencies: [
        .package(url: "https://github.com/ionic-team/capacitor.git", from: "9.0.0"),
        .package(url: "https://github.com/cloudinary/cloudinary_ios.git", .upToNextMajor(from: "5.2.0"))
    ],
    targets: [
        .target(
            name: "CloudinaryPlugin",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor"),
                .product(name: "Cloudinary", package: "cloudinary_ios")
            ],
            path: "ios/Sources/CloudinaryPlugin")
    ]
)
