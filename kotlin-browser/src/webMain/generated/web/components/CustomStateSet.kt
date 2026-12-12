// Automatically generated - do not modify!

package web.components

import js.collections.MutableSetLike
import js.iterable.JsIterator
import js.symbol.NoSymbolSupportOnWasm

/**
 * The **`CustomStateSet`** interface of the Document Object Model stores a list of states for an autonomous custom element, and allows states to be added and removed from the set.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/CustomStateSet)
 */
open external class CustomStateSet
private constructor() :
    MutableSetLike.Mixin<JsString> {

    /* `MutableSetLike` overrides */

    @NoSymbolSupportOnWasm
    override fun `[@@iterator]`(): JsIterator<JsString>
}
