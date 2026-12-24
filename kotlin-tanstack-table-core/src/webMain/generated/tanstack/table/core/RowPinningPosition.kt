// Automatically generated - do not modify!

package tanstack.table.core

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface RowPinningPosition

inline val RowPinningPosition.Companion.`false`: RowPinningPosition
    get() = unsafeCast("false")

inline val RowPinningPosition.Companion.top: RowPinningPosition
    get() = unsafeCast("top")

inline val RowPinningPosition.Companion.bottom: RowPinningPosition
    get() = unsafeCast("bottom")
