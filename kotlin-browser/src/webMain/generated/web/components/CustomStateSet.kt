// Automatically generated - do not modify!

package web.components

import js.array.Tuple2
import js.collections.MutableSetLike
import js.iterable.JsIterator
import js.symbol.NoSymbolSupportOnWasm

/**
 * The **`CustomStateSet`** interface of the Document Object Model stores a list of states for an autonomous custom element, and allows states to be added and removed from the set.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/CustomStateSet)
 */
open external class CustomStateSet
private constructor() :
    MutableSetLike<JsString> {

    /* `MutableSetLike` overrides */

    override val size: Int
    override fun add(value: JsString)
    override fun clear()
    override fun delete(value: JsString): Boolean
    override fun entries(): JsIterator<Tuple2<JsString, JsString>>
    override fun forEach(action: (item: JsString) -> Unit)
    override fun has(key: JsString): Boolean
    override fun keys(): JsIterator<JsString>
    override fun values(): JsIterator<JsString>

    @NoSymbolSupportOnWasm
    override fun `[@@iterator]`(): JsIterator<JsString>
}
