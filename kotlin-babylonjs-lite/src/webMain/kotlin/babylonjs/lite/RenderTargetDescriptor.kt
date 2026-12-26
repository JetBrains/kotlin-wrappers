// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Describes a render target — what attachments to create, not the GPU objects
 *  themselves. GPU textures are allocated later by `buildRenderTarget`. */

@JsPlainObject
external interface RenderTargetDescriptor {
    /** Debug label applied to the allocated GPU color/depth textures. */

    var lbl: String?

    /** Color attachment texture format (e.g. `"bgra8unorm"`, `"rgba16float"`). Omit for a depth-only target. */

    var format: (web.gpu.GPUTextureFormat)?

    /** Depth/stencil attachment format (e.g. `"depth24plus-stencil8"`). Omit for a color-only target (e.g. the swapchain). */

    var dFormat: (web.gpu.GPUTextureFormat)?

    /** Depth clear value. Defaults to reverse-Z far depth `0`. Standard-Z targets normally use `1`. */

    var depthClearValue: Double?

    /** Depth compare for pipelines targeting this RT. Defaults to reverse-Z `"greater-equal"`. */

    var depthCompare: (web.gpu.GPUCompareFunction)?

    /** MSAA sample count: `1` = single-sample (no multisampling), `4` = 4x MSAA. */

    var samples: Double

    /** A `SurfaceContext` for full surface dimensions, `{ surface, scale }` for
     *  scaled live dimensions, or explicit `{ width, height }` device pixels.
     *  Surface-backed sizes are re-resolved on every `buildRenderTarget`. */

    var size: JsAny /* SurfaceContext | RenderTargetSurfaceSize | RenderTargetDescriptor_36 */
}
