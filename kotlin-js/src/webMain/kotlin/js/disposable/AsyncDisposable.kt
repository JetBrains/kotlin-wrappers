package js.disposable

import js.hacks.safeCall
import js.promise.PromiseLike
import js.symbol.NoSymbolSupportOnWasm
import js.symbol.Symbol
import js.void.Void

external interface AsyncDisposable :
    JsAny {

    @JsSymbol("asyncDispose")
    @NoSymbolSupportOnWasm
    fun `[@@asyncDispose]`(): PromiseLike<Void>
}

// false positive
@Suppress("EXTENSION_SHADOWED_BY_MEMBER")
fun AsyncDisposable.`[@@asyncDispose]`(): PromiseLike<Void> =
    safeCall(Symbol.asyncDispose)
