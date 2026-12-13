// Automatically generated - do not modify!

package web.xr

import js.array.Tuple2
import js.collections.ReadonlyMap
import js.iterable.JsIterator
import js.symbol.NoSymbolSupportOnWasm

open external class XRHand
private constructor() :
    ReadonlyMap<XRHandJoint, XRJointSpace> {

    /* `ReadonlyMap` overrides */

    override val size: Int
    override fun entries(): JsIterator<Tuple2<XRHandJoint, XRJointSpace>>
    override fun forEach(action: (value: XRJointSpace, key: XRHandJoint) -> Unit)
    override fun get(key: XRHandJoint): XRJointSpace?
    override fun has(key: XRHandJoint): Boolean
    override fun keys(): JsIterator<XRHandJoint>
    override fun values(): JsIterator<XRJointSpace>

    @NoSymbolSupportOnWasm
    override fun `[@@iterator]`(): JsIterator<Tuple2<XRHandJoint, XRJointSpace>>
}
