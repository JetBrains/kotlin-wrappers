package js.string

import js.array.ReadonlyArray
import js.symbol.NoSymbolSupportOnWasm

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/JavaScript/Reference/Global_Objects/Symbol/split)
 */
external interface StringSplitter {

    /**
     * [MDN Reference](https://developer.mozilla.org/docs/Web/JavaScript/Reference/Global_Objects/Symbol/split)
     */
    @JsSymbol("split")
    @NoSymbolSupportOnWasm
    fun `[@@split]`(
        string: String,
        limit: Int = definedExternally,
    ): ReadonlyArray<JsString>
}
