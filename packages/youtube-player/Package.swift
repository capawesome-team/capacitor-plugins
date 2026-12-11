// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "CapawesomeCapacitorYoutubePlayer",
    platforms: [.iOS(.v16)],
    products: [
        .library(
            name: "CapawesomeCapacitorYoutubePlayer",
            targets: ["YoutubePlayerPlugin"])
    ],
    dependencies: [
        .package(url: "https://github.com/ionic-team/capacitor.git", from: "9.0.0")
    ],
    targets: [
        .target(
            name: "YoutubePlayerPlugin",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor")
            ],
            path: "ios/Sources/YoutubePlayerPlugin")
    ]
)
