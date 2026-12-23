// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Resolves a multisampled colour target, and optionally its depth, into single-sample targets it owns. */

external interface MsaaResolveTask : Task {
    val sourceTexture: RenderTarget

    /** Single-sample colour, same format and size as the source. */

    val outputTexture: RenderTarget

    /** Single-sample `depth32float` target holding the source depth (sample 0), or null. */

    val depthTexture: RenderTarget?
}
