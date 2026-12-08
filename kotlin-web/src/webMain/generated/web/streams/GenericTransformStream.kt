// Automatically generated - do not modify!

package web.streams

import js.internal.InternalApi

/* mixin */
@SubclassOptInRequired(InternalApi::class)
external interface GenericTransformStream<in I : JsAny?, out O : JsAny?> :
    TransformStreamLike<I, O> {
    /**
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/CompressionStream/readable)
     */
    override val readable: ReadableStream<O>

    /**
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/CompressionStream/writable)
     */
    override val writable: WritableStream<I>
}
