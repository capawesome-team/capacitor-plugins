// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "CapawesomeCapacitorMailComposer",
    platforms: [.iOS(.v16)],
    products: [
        .library(
            name: "CapawesomeCapacitorMailComposer",
            targets: ["MailComposerPlugin"])
    ],
    dependencies: [
        .package(url: "https://github.com/ionic-team/capacitor.git", from: "9.0.0")
    ],
    targets: [
        .target(
            name: "MailComposerPlugin",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor")
            ],
            path: "ios/Sources/MailComposerPlugin")
    ]
)
