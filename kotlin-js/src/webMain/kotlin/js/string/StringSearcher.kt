package js.string

import js.symbol.NoSymbolSupportOnWasm

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/JavaScript/Reference/Global_Objects/Symbol/search)
 */
external interface StringSearcher {

    /**
     * [MDN Reference](https://developer.mozilla.org/docs/Web/JavaScript/Reference/Global_Objects/Symbol/search)
     */
    @JsSymbol("search")
    @NoSymbolSupportOnWasm
    fun `[@@search]`(
        string: String,
    ): Int
}

