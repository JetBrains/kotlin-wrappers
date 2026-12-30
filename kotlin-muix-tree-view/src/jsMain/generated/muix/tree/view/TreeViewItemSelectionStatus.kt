// Automatically generated - do not modify!

package muix.tree.view

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface TreeViewItemSelectionStatus

inline val TreeViewItemSelectionStatus.Companion.selected: TreeViewItemSelectionStatus
    get() = unsafeCast("selected")

inline val TreeViewItemSelectionStatus.Companion.indeterminate: TreeViewItemSelectionStatus
    get() = unsafeCast("indeterminate")

inline val TreeViewItemSelectionStatus.Companion.unselected: TreeViewItemSelectionStatus
    get() = unsafeCast("unselected")
