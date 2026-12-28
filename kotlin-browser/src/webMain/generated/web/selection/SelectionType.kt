// Automatically generated - do not modify!

package web.selection

import js.reflect.unsafeCast
import js.union.JsUnion

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/Selection/type#value)
 */
@JsUnion
sealed /* union */
external interface SelectionType

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/Selection/type#none)
 */
inline val SelectionType.Companion.None: SelectionType
    get() = unsafeCast("None")

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/Selection/type#caret)
 */
inline val SelectionType.Companion.Caret: SelectionType
    get() = unsafeCast("Caret")

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/Selection/type#range)
 */
inline val SelectionType.Companion.Range: SelectionType
    get() = unsafeCast("Range")
