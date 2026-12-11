// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "CapawesomeCapacitorNodejs",
    platforms: [.iOS(.v16)],
    products: [
        .library(
            name: "CapawesomeCapacitorNodejs",
            targets: ["NodejsPlugin"])
    ],
    dependencies: [
        .package(url: "https://github.com/ionic-team/capacitor.git", from: "9.0.0")
    ],
    targets: [
        .binaryTarget(
            name: "NodeMobile",
            path: "ios/libnode/NodeMobile.xcframework"),
        .target(
            name: "NodejsPluginNative",
            dependencies: ["NodeMobile"],
            path: "ios/Sources/NodejsPluginNative",
            publicHeadersPath: "include",
            cxxSettings: [
                .headerSearchPath("../../libnode/include/node")
            ]),
        .target(
            name: "NodejsPlugin",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor"),
                "NodejsPluginNative"
            ],
            path: "ios/Sources/NodejsPlugin",
            resources: [.copy("Assets/builtin_modules")])
    ],
    cxxLanguageStandard: .gnucxx20
)
