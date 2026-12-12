package js.reflect

import js.symbol.NoSymbolSupportOnWasm

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/JavaScript/Reference/Global_Objects/Symbol/hasInstance)
 */
external interface HasInstance {

    /**
     * [MDN Reference](https://developer.mozilla.org/docs/Web/JavaScript/Reference/Global_Objects/Symbol/hasInstance)
     */
    @JsSymbol("hasInstance")
    @NoSymbolSupportOnWasm
    fun `[@@hasInstance]`(
        instance: JsAny?,
    ): Boolean
}
