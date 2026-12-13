import Foundation
import Capacitor
import CLibsql
import Libsql

@objc public class QueryResult: NSObject, Result {
    let rows: [[JSValue]]

    init(rows: Rows) throws {
        // ALWAYS keep `rows` alive while its handle is read. Its deinit frees the handle.
        self.rows = try withExtendedLifetime(rows) {
            try QueryResult.readRows(QueryResult.getHandle(rows))
        }
    }

    @objc public func toJSObject() -> AnyObject {
        var result = JSObject()
        result["rows"] = rows
        return result as AnyObject
    }

    private static func convertValue(_ value: libsql_value_t) -> JSValue {
        switch value.type {
        case LIBSQL_TYPE_INTEGER:
            return Int(value.value.integer)
        case LIBSQL_TYPE_REAL:
            return value.value.real
        case LIBSQL_TYPE_TEXT:
            return String(cString: value.value.text.ptr.assumingMemoryBound(to: CChar.self))
        default:
            // A blob has no JSON form. Null keeps the other values of the row at their columns.
            return NSNull()
        }
    }

    private static func deinitSlice(of value: libsql_value_t) {
        switch value.type {
        case LIBSQL_TYPE_TEXT:
            libsql_slice_deinit(value.value.text)
        case LIBSQL_TYPE_BLOB:
            libsql_slice_deinit(value.value.blob)
        default:
            break
        }
    }

    /// libsql-swift keeps the C handle of `Rows` private, so it is read with `Mirror`.
    /// `Package.swift` pins libsql-swift to exactly 0.3.2 so that this private field cannot change.
    private static func getHandle(_ rows: Rows) throws -> libsql_rows_t {
        guard let handle = Mirror(reflecting: rows).descendant("inner") as? libsql_rows_t else {
            throw LibsqlError.rowsHandleNotFound
        }
        return handle
    }

    /// Returns nil after the last row.
    private static func readNextRow(_ handle: libsql_rows_t) throws -> [JSValue]? {
        let row = libsql_rows_next(handle)
        try throwIfFailed(row.err)
        if libsql_row_empty(row) {
            return nil
        }
        defer { libsql_row_deinit(row) }
        return try (0..<libsql_row_length(row)).map { index in
            try readValue(row, index: index)
        }
    }

    /// `Rows.next()` of libsql-swift ends the app when a row fails, so the rows are read through its C library.
    private static func readRows(_ handle: libsql_rows_t) throws -> [[JSValue]] {
        var rows: [[JSValue]] = []
        while let row = try readNextRow(handle) {
            rows.append(row)
        }
        return rows
    }

    private static func readValue(_ row: libsql_row_t, index: Int32) throws -> JSValue {
        let result = libsql_row_value(row, index)
        try throwIfFailed(result.err)
        defer { deinitSlice(of: result.ok) }
        return convertValue(result.ok)
    }

    private static func throwIfFailed(_ error: OpaquePointer?) throws {
        guard let error = error else {
            return
        }
        defer { libsql_error_deinit(error) }
        throw LibsqlError.rowReadFailed(String(cString: libsql_error_message(error)))
    }
}
