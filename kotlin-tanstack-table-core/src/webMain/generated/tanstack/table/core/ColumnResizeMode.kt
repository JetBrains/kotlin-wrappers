// Automatically generated - do not modify!

package tanstack.table.core

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface ColumnResizeMode

inline val ColumnResizeMode.Companion.onChange: ColumnResizeMode
    get() = unsafeCast("onChange")

inline val ColumnResizeMode.Companion.onEnd: ColumnResizeMode
    get() = unsafeCast("onEnd")
