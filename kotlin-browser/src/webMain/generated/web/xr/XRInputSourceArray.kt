// Automatically generated - do not modify!

package web.xr

import js.array.Tuple2
import js.collections.ListLike
import js.iterable.JsIterator
import js.numbers.JsInt
import js.symbol.NoSymbolSupportOnWasm

open external class XRInputSourceArray
private constructor() :
    ListLike<XRInputSource> {

    /* `ListLike` overrides */

    override val length: Int
    override fun entries(): JsIterator<Tuple2<JsInt, XRInputSource>>
    override fun forEach(action: (item: XRInputSource) -> Unit)
    override fun keys(): JsIterator<JsInt>
    override fun values(): JsIterator<XRInputSource>

    @NoSymbolSupportOnWasm
    override fun `[@@iterator]`(): JsIterator<XRInputSource>
}
