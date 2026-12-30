// Automatically generated - do not modify!

package mui.base

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface FocusManagementType

inline val FocusManagementType.Companion.DOM: FocusManagementType
    get() = unsafeCast("DOM")

inline val FocusManagementType.Companion.activeDescendant: FocusManagementType
    get() = unsafeCast("activeDescendant")

@JsUnion
sealed /* union */
external interface SelectionMode

inline val SelectionMode.Companion.none: SelectionMode
    get() = unsafeCast("none")

inline val SelectionMode.Companion.single: SelectionMode
    get() = unsafeCast("single")

inline val SelectionMode.Companion.multiple: SelectionMode
    get() = unsafeCast("multiple")
