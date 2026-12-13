// Automatically generated - do not modify!

package web.cssom

import js.array.ReadonlyArray
import js.array.Tuple2
import js.collections.ListLike
import js.iterable.JsIterator
import js.numbers.JsInt
import js.symbol.NoSymbolSupportOnWasm

/**
 * The **`CSSUnparsedValue`** interface of the CSS Typed Object Model API represents a property value that can't be parsed into a more specific type — typically the value of a custom property.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/CSSUnparsedValue)
 */
open external class CSSUnparsedValue(
    members: ReadonlyArray<CSSUnparsedSegment>,
) : CSSStyleValue,
    ListLike<CSSUnparsedSegment> {
    /**
     * The **`length`** read-only property of the CSSUnparsedValue interface returns the number of items in the object.
     *
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/CSSUnparsedValue/length)
     */
    override val length: Int

    /* `ListLike` overrides */

    override fun entries(): JsIterator<Tuple2<JsInt, CSSUnparsedSegment>>
    override fun forEach(action: (item: CSSUnparsedSegment) -> Unit)
    override fun keys(): JsIterator<JsInt>
    override fun values(): JsIterator<CSSUnparsedSegment>

    @NoSymbolSupportOnWasm
    override fun `[@@iterator]`(): JsIterator<CSSUnparsedSegment>
}
