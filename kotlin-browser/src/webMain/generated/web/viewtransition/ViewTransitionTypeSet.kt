// Automatically generated - do not modify!

package web.viewtransition

import js.collections.MutableSetLike
import js.iterable.JsIterator
import js.symbol.NoSymbolSupportOnWasm

/**
 * The **`ViewTransitionTypeSet`** interface of the View Transition API is a set-like object representing the types of an active view transition. This enables the types to be queried or modified on-the-fly during a transition.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/ViewTransitionTypeSet)
 */
open external class ViewTransitionTypeSet
private constructor() :
    MutableSetLike.Mixin<JsString> {

    /* `MutableSetLike` overrides */

    @NoSymbolSupportOnWasm
    override fun `[@@iterator]`(): JsIterator<JsString>
}
