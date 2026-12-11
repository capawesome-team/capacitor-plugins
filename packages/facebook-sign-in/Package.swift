// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "CapawesomeCapacitorFacebookSignIn",
    platforms: [.iOS(.v16)],
    products: [
        .library(
            name: "CapawesomeCapacitorFacebookSignIn",
            targets: ["FacebookSignInPlugin"])
    ],
    dependencies: [
        .package(url: "https://github.com/ionic-team/capacitor.git", from: "9.0.0"),
        // NEVER allow 18.1.0 to 19.0.1. Their frameworks can stop an app from starting after an App Store update (facebook-ios-sdk issue 3997).
        .package(url: "https://github.com/facebook/facebook-ios-sdk", "18.0.0"..<"18.1.0")
    ],
    targets: [
        .target(
            name: "FacebookSignInPlugin",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor"),
                .product(name: "FacebookCore", package: "facebook-ios-sdk"),
                .product(name: "FacebookLogin", package: "facebook-ios-sdk")
            ],
            path: "ios/Sources/FacebookSignInPlugin")
    ]
)
