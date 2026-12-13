// Automatically generated - do not modify!

package web.xr

import js.array.Tuple2
import js.collections.MutableSetLike
import js.iterable.JsIterator
import js.symbol.NoSymbolSupportOnWasm

open external class XRAnchorSet
private constructor() :
    MutableSetLike<XRAnchor> {

    /* `MutableSetLike` overrides */

    override val size: Int
    override fun add(value: XRAnchor)
    override fun clear()
    override fun delete(value: XRAnchor): Boolean
    override fun entries(): JsIterator<Tuple2<XRAnchor, XRAnchor>>
    override fun forEach(action: (item: XRAnchor) -> Unit)
    override fun has(key: XRAnchor): Boolean
    override fun keys(): JsIterator<XRAnchor>
    override fun values(): JsIterator<XRAnchor>

    @NoSymbolSupportOnWasm
    override fun `[@@iterator]`(): JsIterator<XRAnchor>
}
