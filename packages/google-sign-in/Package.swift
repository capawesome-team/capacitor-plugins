// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "CapawesomeCapacitorGoogleSignIn",
    platforms: [.iOS(.v16)],
    products: [
        .library(
            name: "CapawesomeCapacitorGoogleSignIn",
            targets: ["GoogleSignInPlugin"])
    ],
    dependencies: [
        .package(url: "https://github.com/ionic-team/capacitor.git", from: "9.0.0"),
        .package(url: "https://github.com/google/GoogleSignIn-iOS", .upToNextMajor(from: "10.1.0"))
    ],
    targets: [
        .target(
            name: "GoogleSignInPlugin",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor"),
                .product(name: "GoogleSignIn", package: "GoogleSignIn-iOS")
            ],
            path: "ios/Sources/GoogleSignInPlugin")
    ]
)
