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
    ReadonlyMap<KeyCode, JsString> {

    /* `ReadonlyMap` overrides */

    override val size: Int
    override fun entries(): JsIterator<Tuple2<KeyCode, JsString>>
    override fun forEach(action: (value: JsString, key: KeyCode) -> Unit)
    override fun get(key: KeyCode): JsString?
    override fun has(key: KeyCode): Boolean
    override fun keys(): JsIterator<KeyCode>
    override fun values(): JsIterator<JsString>

    @NoSymbolSupportOnWasm
    override fun `[@@iterator]`(): JsIterator<Tuple2<KeyCode, JsString>>
}
