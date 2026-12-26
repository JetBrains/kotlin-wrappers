// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for {@link createRenderDraw}. */

@JsPlainObject
external interface RenderDrawOptions {
    /** Vertices per instance, or indices per instance when `indexBuffer` is set. */

    val vertexCount: Double
    val instanceCount: Double?
    val firstVertex: Double?
    val firstInstance: Double?

    /** One allocation created with `vertex: true` per layout in `RenderShaderOptions.vertexBuffers`, in order. */

    val vertexBuffers: (js.array.ReadonlyArray<StorageBuffer>)?

    /** An allocation created with `index: true`; switches the draw to `drawIndexed`. */

    val indexBuffer: StorageBuffer?
    val indexFormat: (web.gpu.GPUIndexFormat)?
    val enabled: Boolean?
}
