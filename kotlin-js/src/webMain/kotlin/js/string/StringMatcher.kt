package js.string

import js.regexp.RegExpMatchArray
import js.symbol.NoSymbolSupportOnWasm

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/JavaScript/Reference/Global_Objects/Symbol/match)
 */
external interface StringMatcher {

    /**
     * [MDN Reference](https://developer.mozilla.org/docs/Web/JavaScript/Reference/Global_Objects/Symbol/match)
     */
    @JsSymbol("match")
    @NoSymbolSupportOnWasm
    fun `[@@match]`(
        string: String,
    ): RegExpMatchArray?
}
