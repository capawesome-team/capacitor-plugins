// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "CapawesomeCapacitorIntune",
    platforms: [.iOS("18.0")], // .v18 needs swift-tools-version 6.0
    products: [
        .library(
            name: "CapawesomeCapacitorIntune",
            targets: ["IntunePlugin"])
    ],
    dependencies: [
        .package(url: "https://github.com/ionic-team/capacitor.git", from: "9.0.0"),
        .package(url: "https://github.com/msintuneappsdk/ms-intune-app-sdk-ios.git", exact: "22.2.0"),
        .package(url: "https://github.com/AzureAD/microsoft-authentication-library-for-objc.git", exact: "2.19.2")
    ],
    targets: [
        .target(
            name: "IntunePlugin",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor"),
                .product(name: "IntuneMAMSwift", package: "ms-intune-app-sdk-ios"),
                .product(name: "MSAL", package: "microsoft-authentication-library-for-objc")
            ],
            path: "ios/Sources/IntunePlugin",
            resources: [.copy("PrivacyInfo.xcprivacy")])
    ]
)
