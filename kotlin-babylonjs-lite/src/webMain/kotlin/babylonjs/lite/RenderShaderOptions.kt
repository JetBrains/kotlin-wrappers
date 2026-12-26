// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for {@link createRenderShader}. The source contains complete WGSL declarations and both entry points. */

@JsPlainObject
external interface RenderShaderOptions {
    val name: String?
    val renderSource: String
    val vertexEntryPoint: String?
    val fragmentEntryPoint: String?

    /**
     * Resource declarations, created with the same helpers as compute (`computeUniformBufferBinding`,
     * `computeStorageBufferBinding`, `computeTextureBinding`, `computeSamplerBinding`, ...).
     * Read-only resources are visible to both stages; writable storage is fragment-only, as WebGPU requires.
     */

    val bindings: (js.array.ReadonlyArray<ComputeBindingDecl>)?

    /** Vertex-buffer layouts. Each draw supplies one `StorageBuffer` created with `vertex: true` per layout. */

    val vertexBuffers: (js.array.ReadonlyArray<web.gpu.GPUVertexBufferLayout>)?
    val primitive: (web.gpu.GPUPrimitiveState)?

    /** Color-target state; one entry for the single color attachment of a render target. */

    val target: RenderShaderTargetOptions?
    val depth: RenderShaderDepthOptions?
}
