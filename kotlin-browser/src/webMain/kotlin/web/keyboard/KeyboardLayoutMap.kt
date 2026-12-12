package web.keyboard

import js.array.Tuple2
import js.collections.ReadonlyMap
import js.iterable.JsIterator
import js.symbol.NoSymbolSupportOnWasm
import web.experimental.ExperimentalWebApi

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/KeyboardLayoutMap)
 */
@ExperimentalWebApi
open external class KeyboardLayoutMap
private constructor() :
    ReadonlyMap.Mixin<KeyCode, JsString> {

    /* `ReadonlyMap` overrides */

    @NoSymbolSupportOnWasm
    override fun `[@@iterator]`(): JsIterator<Tuple2<KeyCode, JsString>>
}
