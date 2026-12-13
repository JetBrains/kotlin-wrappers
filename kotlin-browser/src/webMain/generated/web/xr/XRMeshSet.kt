// Automatically generated - do not modify!

package web.xr

import js.array.Tuple2
import js.collections.MutableSetLike
import js.iterable.JsIterator
import js.symbol.NoSymbolSupportOnWasm

open external class XRMeshSet
private constructor() :
    MutableSetLike<XRMesh> {

    /* `MutableSetLike` overrides */

    override val size: Int
    override fun add(value: XRMesh)
    override fun clear()
    override fun delete(value: XRMesh): Boolean
    override fun entries(): JsIterator<Tuple2<XRMesh, XRMesh>>
    override fun forEach(action: (item: XRMesh) -> Unit)
    override fun has(key: XRMesh): Boolean
    override fun keys(): JsIterator<XRMesh>
    override fun values(): JsIterator<XRMesh>

    @NoSymbolSupportOnWasm
    override fun `[@@iterator]`(): JsIterator<XRMesh>
}
