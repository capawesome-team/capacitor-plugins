// swift-tools-version: 6.1
import PackageDescription

let package = Package(
    name: "CapawesomeCapacitorLiveUpdate",
    platforms: [.iOS(.v16)],
    products: [
        .library(
            name: "CapawesomeCapacitorLiveUpdate",
            targets: ["LiveUpdatePlugin"])
    ],
    traits: [
        .trait(
            name: "IonicProvider",
            description: "Enables the Ionic Live Update Provider SDK integration."
        )
    ],
    dependencies: [
        .package(url: "https://github.com/ionic-team/capacitor.git", from: "9.0.0"),
        .package(url: "https://github.com/Alamofire/Alamofire.git", .upToNextMajor(from: "5.10.2")),
        .package(url: "https://github.com/weichsel/ZIPFoundation.git", .upToNextMinor(from: "0.9.21")),
        .package(url: "https://github.com/ionic-team/live-update-provider-sdk.git", from: "1.0.0")
    ],
    targets: [
        .target(
            name: "LiveUpdatePlugin",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor"),
                .product(name: "Alamofire", package: "Alamofire"),
                .product(name: "ZIPFoundation", package: "ZIPFoundation"),
                .product(
                    name: "LiveUpdateProvider",
                    package: "live-update-provider-sdk",
                    condition: .when(traits: ["IonicProvider"])
                )
            ],
            path: "ios/Sources/LiveUpdatePlugin",
            resources: [.copy("PrivacyInfo.xcprivacy")],
            swiftSettings: [
                .define("CAPAWESOME_INCLUDE_IONIC_PROVIDER", .when(traits: ["IonicProvider"]))
            ]),
        .testTarget(
            name: "LiveUpdatePluginTests",
            dependencies: ["LiveUpdatePlugin"],
            path: "ios/Tests/LiveUpdatePluginTests",
            resources: [.copy("protocol-test-cases")])
    ],
    swiftLanguageModes: [.v5]
)
