// Automatically generated - do not modify!

package web.streams

import js.internal.InternalApi

/* mixin */
@SubclassOptInRequired(InternalApi::class)
external interface GenericTransformStream<I : JsAny?, O : JsAny?> {
    /**
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/CompressionStream/readable)
     */
    val readable: ReadableStream<O>

    /**
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/CompressionStream/writable)
     */
    val writable: WritableStream<I>
}
