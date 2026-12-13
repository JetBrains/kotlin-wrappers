// Automatically generated - do not modify!

package web.dom

import js.array.Tuple2
import js.collections.ListLike
import js.iterable.JsIterator
import js.numbers.JsInt
import js.symbol.NoSymbolSupportOnWasm

/**
 * **`NodeList`** objects are collections of nodes, usually returned by properties such as Node.childNodes and methods such as document.querySelectorAll().
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/NodeList)
 */
open external class NodeList<out T : Node>
private constructor() :
    ListLike<T> {
    /**
     * The **`NodeList.length`** property returns the number of items in a NodeList.
     *
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/NodeList/length)
     */
    override val length: Int

    /**
     * Returns a node from a NodeList by index. This method doesn't throw exceptions as long as you provide arguments. A value of null is returned if the index is out of range, and a TypeError is thrown if no argument is provided.
     *
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/NodeList/item)
     */
    open fun item(index: Int): T?

    /* `ListLike` overrides */

    override fun entries(): JsIterator<Tuple2<JsInt, T>>
    override fun forEach(action: (item: T) -> Unit)
    override fun keys(): JsIterator<JsInt>
    override fun values(): JsIterator<T>

    @NoSymbolSupportOnWasm
    override fun `[@@iterator]`(): JsIterator<T>
}
