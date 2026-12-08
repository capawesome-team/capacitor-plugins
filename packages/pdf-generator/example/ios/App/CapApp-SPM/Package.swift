// swift-tools-version: 5.9
import PackageDescription

// DO NOT MODIFY THIS FILE - managed by Capacitor CLI commands
let package = Package(
    name: "CapApp-SPM",
    platforms: [.iOS(.v16)],
    products: [
        .library(
            name: "CapApp-SPM",
            targets: ["CapApp-SPM"])
    ],
    dependencies: [
        .package(name: "capacitor-ios", path: "../../../node_modules/@capacitor/ios"),
        .package(name: "CapawesomeCapacitorPdfGenerator", path: "../../../.."),
        .package(name: "CapawesomeCapacitorPdfViewer", path: "../../../../../pdf-viewer")
    ],
    targets: [
        .target(
            name: "CapApp-SPM",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor-ios"),
                .product(name: "CapawesomeCapacitorPdfGenerator", package: "CapawesomeCapacitorPdfGenerator"),
                .product(name: "CapawesomeCapacitorPdfViewer", package: "CapawesomeCapacitorPdfViewer")
            ]
        )
    ]
)
