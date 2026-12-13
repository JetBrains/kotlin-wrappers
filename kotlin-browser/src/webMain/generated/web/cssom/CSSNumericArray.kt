// Automatically generated - do not modify!

package web.cssom

import js.array.Tuple2
import js.collections.ListLike
import js.iterable.JsIterator
import js.numbers.JsInt
import js.symbol.NoSymbolSupportOnWasm

/**
 * The **`CSSNumericArray`** interface of the CSS Typed Object Model API represents an iterable of CSSNumericValue-based objects.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/CSSNumericArray)
 */
open external class CSSNumericArray
private constructor() :
    ListLike<CSSNumericValue> {
    /**
     * The **`length`** read-only property of the CSSNumericArray interface returns the number of items in the object.
     *
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/CSSNumericArray/length)
     */
    override val length: Int

    /* `ListLike` overrides */

    override fun entries(): JsIterator<Tuple2<JsInt, CSSNumericValue>>
    override fun forEach(action: (item: CSSNumericValue) -> Unit)
    override fun keys(): JsIterator<JsInt>
    override fun values(): JsIterator<CSSNumericValue>

    @NoSymbolSupportOnWasm
    override fun `[@@iterator]`(): JsIterator<CSSNumericValue>
}
