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
    MutableMapLike.Mixin<JsString, Highlight> {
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

    @NoSymbolSupportOnWasm
    override fun `[@@iterator]`(): JsIterator<Tuple2<JsString, Highlight>>
}
