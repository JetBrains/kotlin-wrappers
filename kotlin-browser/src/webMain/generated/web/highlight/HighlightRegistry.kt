// Automatically generated - do not modify!

package web.highlight

import js.array.ReadonlyArray
import js.array.Tuple2
import js.collections.MutableMapLike
import js.iterable.JsIterator
import js.symbol.NoSymbolSupportOnWasm

/**
 * The **`HighlightRegistry`** interface of the CSS Custom Highlight API is used to register Highlight objects to be styled using the API. It is accessed via CSS.highlights.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/HighlightRegistry)
 */
open external class HighlightRegistry
private constructor() :
    MutableMapLike<JsString, Highlight> {
    /**
     * The **`highlightsFromPoint()`** method of the HighlightRegistry interface returns an array of objects representing the custom highlights applied at a specific point within the viewport.
     *
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/HighlightRegistry/highlightsFromPoint)
     */
    open fun highlightsFromPoint(
        x: Float,
        y: Float,
        options: HighlightsFromPointOptions = definedExternally,
    ): ReadonlyArray<HighlightHitResult>

    /* `MutableMapLike` overrides */

    override val size: Int
    override fun clear()
    override fun delete(key: JsString): Boolean
    override fun entries(): JsIterator<Tuple2<JsString, Highlight>>
    override fun forEach(action: (value: Highlight, key: JsString) -> Unit)
    override fun get(key: JsString): Highlight?
    override fun has(key: JsString): Boolean
    override fun keys(): JsIterator<JsString>
    override fun set(key: JsString, value: Highlight)
    override fun values(): JsIterator<Highlight>

    @NoSymbolSupportOnWasm
    override fun `[@@iterator]`(): JsIterator<Tuple2<JsString, Highlight>>
}
