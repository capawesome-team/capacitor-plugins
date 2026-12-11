// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "CapawesomeCapacitorDeviceInfo",
    platforms: [.iOS(.v16)],
    products: [
        .library(
            name: "CapawesomeCapacitorDeviceInfo",
            targets: ["DeviceInfoPlugin"])
    ],
    dependencies: [
        .package(url: "https://github.com/ionic-team/capacitor.git", from: "9.0.0")
    ],
    targets: [
        .target(
            name: "DeviceInfoPlugin",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor")
            ],
            path: "ios/Sources/DeviceInfoPlugin",
            resources: [.copy("PrivacyInfo.xcprivacy")])
    ]
)
