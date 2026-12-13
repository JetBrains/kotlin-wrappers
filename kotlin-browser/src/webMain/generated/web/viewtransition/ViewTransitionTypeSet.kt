// Automatically generated - do not modify!

package web.viewtransition

import js.array.Tuple2
import js.collections.MutableSetLike
import js.iterable.JsIterator
import js.symbol.NoSymbolSupportOnWasm

/**
 * The **`ViewTransitionTypeSet`** interface of the View Transition API is a set-like object representing the types of an active view transition. This enables the types to be queried or modified on-the-fly during a transition.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/ViewTransitionTypeSet)
 */
open external class ViewTransitionTypeSet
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
