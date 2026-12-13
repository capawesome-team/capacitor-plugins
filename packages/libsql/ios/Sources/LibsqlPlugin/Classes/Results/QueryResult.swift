import Foundation
import Capacitor
import CLibsql
import Libsql

@objc public class QueryResult: NSObject, Result {
    let rows: [[JSValue]]

    init(rows: Rows) throws {
        self.rows = try QueryResult.convertRows(rows)
    }

    @objc public func toJSObject() -> AnyObject {
        var result = JSObject()
        result["rows"] = rows
        return result as AnyObject
    }

    private static func convertRows(_ rows: Rows) throws -> [[JSValue]] {
        let columnCount = try getColumnCount(rows)
        return try rows.map { row in
            try (0..<columnCount).map { index in
                try convertValue(row.get(index))
            }
        }
    }

    private static func convertValue(_ value: Value) -> JSValue {
        switch value {
        case .integer(let integer):
            return Int(integer)
        case .real(let real):
            return real
        case .text(let text):
            return text
        case .blob, .null:
            // A blob has no JSON form. Null keeps the other values of the row at their columns.
            return NSNull()
        }
    }

    /// libsql-swift keeps the column count of `Rows` internal, so it is read from the private C handle of `Rows`.
    /// `Package.swift` pins libsql-swift to exactly 0.3.2 so that this private field cannot change.
    private static func getColumnCount(_ rows: Rows) throws -> Int32 {
        guard let handle = Mirror(reflecting: rows).descendant("inner") as? libsql_rows_t else {
            throw LibsqlError.columnCountNotFound
        }
        return libsql_rows_column_count(handle)
    }
}
