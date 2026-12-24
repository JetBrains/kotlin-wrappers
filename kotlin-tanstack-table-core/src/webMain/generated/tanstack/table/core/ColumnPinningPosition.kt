// Automatically generated - do not modify!

package tanstack.table.core

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface ColumnPinningPosition

inline val ColumnPinningPosition.Companion.`false`: ColumnPinningPosition
    get() = unsafeCast("false")

inline val ColumnPinningPosition.Companion.left: ColumnPinningPosition
    get() = unsafeCast("left")

inline val ColumnPinningPosition.Companion.right: ColumnPinningPosition
    get() = unsafeCast("right")
