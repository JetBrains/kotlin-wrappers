package js.string

import js.symbol.NoSymbolSupportOnWasm

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/JavaScript/Reference/Global_Objects/Symbol/toStringTag)
 */
external interface ToString {

    /**
     * [MDN Reference](https://developer.mozilla.org/docs/Web/JavaScript/Reference/Global_Objects/Symbol/toStringTag)
     */
    @JsSymbol("toStringTag")
    @NoSymbolSupportOnWasm
    fun `[@@toStringTag]`(): String
}
