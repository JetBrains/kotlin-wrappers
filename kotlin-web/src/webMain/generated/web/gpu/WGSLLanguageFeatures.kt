// Automatically generated - do not modify!

package web.gpu

import js.array.Tuple2
import js.collections.ReadonlySet
import js.iterable.JsIterator
import js.symbol.NoSymbolSupportOnWasm

/**
 * The **`WGSLLanguageFeatures`** interface of the WebGPU API is a setlike object that reports the WGSL language extensions supported by the WebGPU implementation.
 * Available only in secure contexts.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/WGSLLanguageFeatures)
 */
open external class WGSLLanguageFeatures
private constructor() :
    ReadonlySet<JsString> {
    override fun forEach(action: (item: JsString) -> Unit)

    /* `ReadonlySet` overrides */

    override val size: Int
    override fun entries(): JsIterator<Tuple2<JsString, JsString>>
    override fun has(key: JsString): Boolean
    override fun keys(): JsIterator<JsString>
    override fun values(): JsIterator<JsString>

    @NoSymbolSupportOnWasm
    override fun `[@@iterator]`(): JsIterator<JsString>
}
