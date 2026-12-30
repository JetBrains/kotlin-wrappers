// Automatically generated - do not modify!

package muix.tree.view

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface TreeViewItemsReorderingAction

inline val TreeViewItemsReorderingAction.Companion.reorderAbove: TreeViewItemsReorderingAction
    get() = unsafeCast("reorder-above")

inline val TreeViewItemsReorderingAction.Companion.reorderBelow: TreeViewItemsReorderingAction
    get() = unsafeCast("reorder-below")

inline val TreeViewItemsReorderingAction.Companion.makeChild: TreeViewItemsReorderingAction
    get() = unsafeCast("make-child")

inline val TreeViewItemsReorderingAction.Companion.moveToParent: TreeViewItemsReorderingAction
    get() = unsafeCast("move-to-parent")
