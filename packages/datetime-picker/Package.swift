// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "CapawesomeTeamCapacitorDatetimePicker",
    platforms: [.iOS(.v16)],
    products: [
        .library(
            name: "CapawesomeTeamCapacitorDatetimePicker",
            targets: ["DatetimePickerPlugin"])
    ],
    dependencies: [
        .package(url: "https://github.com/ionic-team/capacitor.git", from: "9.0.0")
    ],
    targets: [
        .target(
            name: "DatetimePickerPlugin",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor")
            ],
            path: "ios/Sources/DatetimePickerPlugin")
    ]
)
