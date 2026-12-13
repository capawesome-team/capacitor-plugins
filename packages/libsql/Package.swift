// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "CapawesomeCapacitorLibsql",
    platforms: [.iOS(.v16)],
    products: [
        .library(
            name: "CapawesomeCapacitorLibsql",
            targets: ["LibsqlPlugin"])
    ],
    dependencies: [
        .package(url: "https://github.com/ionic-team/capacitor.git", from: "9.0.0"),
        // NEVER change this version without checking the internal names that QueryResult.swift (inner) and LibsqlPlugin.swift (runtimeError) read.
        .package(url: "https://github.com/tursodatabase/libsql-swift", exact: "0.3.2")
    ],
    targets: [
        .target(
            name: "LibsqlPlugin",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor"),
                .product(name: "Libsql", package: "libsql-swift")
            ],
            path: "ios/Sources/LibsqlPlugin")
    ]
)
