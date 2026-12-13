// Automatically generated - do not modify!

package web.cssom

import js.array.ReadonlyArray
import js.array.Tuple2
import js.collections.MapLike
import js.collections.ReadonlySetLike
import js.iterable.JsIterable
import js.iterable.JsIterator
import js.symbol.NoSymbolSupportOnWasm

/**
 * The **`StylePropertyMapReadOnly`** interface of the CSS Typed Object Model API provides a read-only representation of a CSS declaration block that is an alternative to CSSStyleDeclaration. Retrieve an instance of this interface using Element.computedStyleMap().
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/StylePropertyMapReadOnly)
 */
open external class StylePropertyMapReadOnly
private constructor() :
    MapLike<JsString, JsIterable<CSSStyleValue>>,
    ReadonlySetLike.Mixin<JsString> {
    /**
     * The **`size`** read-only property of the StylePropertyMapReadOnly interface returns a positive integer containing the size of the StylePropertyMapReadOnly object.
     *
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/StylePropertyMapReadOnly/size)
     */
    override val size: Int

    /**
     * The **`get()`** method of the StylePropertyMapReadOnly interface returns a CSSStyleValue-derived object for the first value of the specified property.
     *
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/StylePropertyMapReadOnly/get)
     */
    open fun get(property: String): CSSStyleValue?

    /**
     * The **`getAll()`** method of the StylePropertyMapReadOnly interface returns an array of CSSStyleValue objects containing the values for the provided property.
     *
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/StylePropertyMapReadOnly/getAll)
     */
    open fun getAll(property: String): ReadonlyArray<CSSStyleValue>

    /**
     * The **`has()`** method of the StylePropertyMapReadOnly interface indicates whether the specified property is in the StylePropertyMapReadOnly object.
     *
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/StylePropertyMapReadOnly/has)
     */
    override fun has(key: JsString): Boolean

    /* `MapLike` overrides */

    override fun entries(): JsIterator<Tuple2<JsString, JsIterable<CSSStyleValue>>>
    override fun forEach(action: (value: JsIterable<CSSStyleValue>, key: JsString) -> Unit)
    override fun keys(): JsIterator<JsString>
    override fun values(): JsIterator<JsIterable<CSSStyleValue>>

    @NoSymbolSupportOnWasm
    override fun `[@@iterator]`(): JsIterator<Tuple2<JsString, JsIterable<CSSStyleValue>>>
}
