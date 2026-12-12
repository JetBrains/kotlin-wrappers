package js.string

import js.symbol.NoSymbolSupportOnWasm

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/JavaScript/Reference/Global_Objects/Symbol/replace)
 */
external interface StringReplacer {

    /**
     * [MDN Reference](https://developer.mozilla.org/docs/Web/JavaScript/Reference/Global_Objects/Symbol/replace)
     */
    @JsSymbol("replace")
    @NoSymbolSupportOnWasm
    fun `[@@replace]`(
        string: String,
        replaceValue: String,
    ): String

    /**
     * [MDN Reference](https://developer.mozilla.org/docs/Web/JavaScript/Reference/Global_Objects/Symbol/replace)
     */
    @JsSymbol("replace")
    @NoSymbolSupportOnWasm
    fun `[@@replace]`(
        string: String,
        replacer: (substring: String) -> String,
    ): String
}
