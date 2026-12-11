// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "CapawesomeCapacitorPdfViewer",
    platforms: [.iOS(.v16)],
    products: [
        .library(
            name: "CapawesomeCapacitorPdfViewer",
            targets: ["PdfViewerPlugin"])
    ],
    dependencies: [
        .package(url: "https://github.com/ionic-team/capacitor.git", from: "9.0.0")
    ],
    targets: [
        .target(
            name: "PdfViewerPlugin",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor")
            ],
            path: "ios/Sources/PdfViewerPlugin")
    ]
)
