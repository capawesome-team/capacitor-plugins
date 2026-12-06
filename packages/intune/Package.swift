// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "CapawesomeCapacitorIntune",
    platforms: [.iOS(.v17)],
    products: [
        .library(
            name: "CapawesomeCapacitorIntune",
            targets: ["IntunePlugin"])
    ],
    dependencies: [
        .package(url: "https://github.com/ionic-team/capacitor.git", from: "9.0.0"),
        .package(url: "https://github.com/msintuneappsdk/ms-intune-app-sdk-ios.git", exact: "21.7.1"),
        .package(url: "https://github.com/AzureAD/microsoft-authentication-library-for-objc.git", exact: "2.16.0")
    ],
    targets: [
        .target(
            name: "IntunePlugin",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor"),
                .product(name: "IntuneMAMSwift", package: "ms-intune-app-sdk-ios"),
                .product(name: "MSAL", package: "microsoft-authentication-library-for-objc")
            ],
            path: "ios/Plugin")
    ]
)
