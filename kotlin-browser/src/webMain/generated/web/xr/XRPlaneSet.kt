// Automatically generated - do not modify!

package web.xr

import js.array.Tuple2
import js.collections.MutableSetLike
import js.iterable.JsIterator
import js.symbol.NoSymbolSupportOnWasm

open external class XRPlaneSet
private constructor() :
    MutableSetLike<XRPlane> {

    /* `MutableSetLike` overrides */

    override val size: Int
    override fun add(value: XRPlane)
    override fun clear()
    override fun delete(value: XRPlane): Boolean
    override fun entries(): JsIterator<Tuple2<XRPlane, XRPlane>>
    override fun forEach(action: (item: XRPlane) -> Unit)
    override fun has(key: XRPlane): Boolean
    override fun keys(): JsIterator<XRPlane>
    override fun values(): JsIterator<XRPlane>

    @NoSymbolSupportOnWasm
    override fun `[@@iterator]`(): JsIterator<XRPlane>
}
