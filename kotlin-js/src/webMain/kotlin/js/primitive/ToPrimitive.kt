package js.primitive

import js.symbol.NoSymbolSupportOnWasm

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/JavaScript/Reference/Global_Objects/Symbol/toPrimitive)
 */
external interface ToPrimitive {

    /**
     * [MDN Reference](https://developer.mozilla.org/docs/Web/JavaScript/Reference/Global_Objects/Symbol/toPrimitive)
     */
    @JsSymbol("toPrimitive")
    @NoSymbolSupportOnWasm
    fun `[@@toPrimitive]`(
        hint: PrimitiveHint? = definedExternally,
    ): JsAny?
}
