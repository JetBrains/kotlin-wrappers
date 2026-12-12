package js.iterable

import js.disposable.AsyncDisposable
import js.internal.InternalApi
import js.promise.PromiseLike
import js.reflect.JsExternalInheritorsOnly
import js.symbol.NoSymbolSupportOnWasm
import js.void.Void

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/JavaScript/Reference/Global_Objects/AsyncIterator)
 */
@JsExternalInheritorsOnly
@SubclassOptInRequired(InternalApi::class)
external interface /* class */ AsyncIterator<out T : JsAny?> :
    AsyncIteratorLike<T>,
    AsyncIterable<T>,
    AsyncDisposable {

    @NoSymbolSupportOnWasm
    override fun `[@@asyncIterator]`(): AsyncIterator<T>

    @NoSymbolSupportOnWasm
    override fun `[@@asyncDispose]`(): PromiseLike<Void>
}
