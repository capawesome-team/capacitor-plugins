// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "CapawesomeCapacitorPdfAnnotator",
    platforms: [.iOS(.v16)],
    products: [
        .library(
            name: "CapawesomeCapacitorPdfAnnotator",
            targets: ["PdfAnnotatorPlugin"])
    ],
    dependencies: [
        .package(url: "https://github.com/ionic-team/capacitor.git", from: "9.0.0")
    ],
    targets: [
        .target(
            name: "PdfAnnotatorPlugin",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor")
            ],
            path: "ios/Sources/PdfAnnotatorPlugin")
    ]
)
