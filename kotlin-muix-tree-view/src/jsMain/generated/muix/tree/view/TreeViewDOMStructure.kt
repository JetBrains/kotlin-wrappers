// Automatically generated - do not modify!

package muix.tree.view

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface TreeViewDOMStructure

inline val TreeViewDOMStructure.Companion.flat: TreeViewDOMStructure
    get() = unsafeCast("flat")

inline val TreeViewDOMStructure.Companion.nested: TreeViewDOMStructure
    get() = unsafeCast("nested")
