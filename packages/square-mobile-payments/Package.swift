// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "CapawesomeCapacitorSquareMobilePayments",
    platforms: [.iOS(.v16)],
    products: [
        .library(
            name: "CapawesomeCapacitorSquareMobilePayments",
            targets: ["SquareMobilePaymentsPlugin"])
    ],
    dependencies: [
        .package(url: "https://github.com/ionic-team/capacitor.git", from: "9.0.0"),
        .package(url: "https://github.com/square/mobile-payments-sdk-ios.git", exact: "2.6.0")
    ],
    targets: [
        .target(
            name: "SquareMobilePaymentsPlugin",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor"),
                .product(name: "SquareMobilePaymentsSDK", package: "mobile-payments-sdk-ios"),
                .product(name: "MockReaderUI", package: "mobile-payments-sdk-ios")
            ],
            path: "ios/Sources/SquareMobilePaymentsPlugin")
    ]
)
