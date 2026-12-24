// Automatically generated - do not modify!

package tanstack.table.core

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface GroupingColumnMode

inline val GroupingColumnMode.Companion.`false`: GroupingColumnMode
    get() = unsafeCast("false")

inline val GroupingColumnMode.Companion.reorder: GroupingColumnMode
    get() = unsafeCast("reorder")

inline val GroupingColumnMode.Companion.remove: GroupingColumnMode
    get() = unsafeCast("remove")
