package js.disposable

import js.hacks.safeCall
import js.symbol.NoSymbolSupportOnWasm
import js.symbol.Symbol
import js.void.Void

external interface Disposable :
    JsAny {

    @JsSymbol("dispose")
    @NoSymbolSupportOnWasm
    fun `[@@dispose]`()
}

// false positive
@Suppress("EXTENSION_SHADOWED_BY_MEMBER")
fun Disposable.`[@@dispose]`(): Void =
    safeCall(Symbol.dispose)
