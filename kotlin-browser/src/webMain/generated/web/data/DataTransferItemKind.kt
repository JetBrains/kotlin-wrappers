// Automatically generated - do not modify!

package web.data

import js.reflect.unsafeCast
import js.union.JsUnion

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/DataTransferItem/kind#value)
 */
@JsUnion
sealed /* union */
external interface DataTransferItemKind

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/DataTransferItem/kind#file)
 */
inline val DataTransferItemKind.Companion.file: DataTransferItemKind
    get() = unsafeCast("file")

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/DataTransferItem/kind#string)
 */
inline val DataTransferItemKind.Companion.string: DataTransferItemKind
    get() = unsafeCast("string")
