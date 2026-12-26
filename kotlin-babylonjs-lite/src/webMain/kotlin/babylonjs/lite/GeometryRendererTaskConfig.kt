// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Configuration for a geometry-renderer frame-graph task. Describes the meshes, camera, target size, geometry texture attachments, and optional real-color output target used by the MRT pass. */

@JsPlainObject
external interface GeometryRendererTaskConfig {
    var name: String?

    /** Caster meshes. When omitted, defaults to `scene.meshes`. */

    var meshes: (js.array.ReadonlyArray<Mesh>)?

    /** Per-pass camera override. Defaults to `scene.camera`. */

    var camera: Camera?

    /** Render-target size. Defaults to the scene's `surface`; accepts live
     *  `{ surface, scale }` dimensions as well as full surfaces and pixels. */

    var size: (JsAny /* SurfaceContext | RenderTargetSurfaceSize | GeometryRendererTaskConfig_21 */)?

    /** MSAA sample count. Defaults to 1. */

    var samples: (Double /* 1 | 4 */)?

    /** Externally-owned depth attachment. When omitted, the task creates its
     *  own `depth32float` depth texture sized to match the color attachments. */

    var depthTexture: RenderTarget?

    /** Ordered list of MRT attachments (1..8). The array index becomes the
     *  fragment shader's `@location(i)` and the render-pass color attachment slot. */

    val textureDescriptions: js.array.ReadonlyArray<GeometryRendererTextureDescription>

    /** Flip culling direction. Default false. */

    var reverseCulling: Boolean?

    /** Optional color render-target that receives the *real* (lit) material
     *  color, written as an additional color attachment alongside the geometry
     *  data attachments. Must have the same `sampleCount` and resolved
     *  pixel size as the geometry MRT (size: `<surface>` with samples matching).
     *  When omitted, no real-color attachment is added to the pass.
     *
     *  The target attachment uses `loadOp: "load"` (matches BJS), so the
     *  caller must initialize the target's contents (e.g. via a clear pass)
     *  before the geometry task runs — unless {@link targetTextureClearColor}
     *  is provided. */

    var targetTexture: RenderTarget?

    /** When set together with {@link targetTexture}, the target attachment
     *  uses `loadOp: "clear"` with this color at the start of the geometry
     *  pass. Convenient for demo / standalone use where no prior task has
     *  initialized the target's contents. */

    var targetTextureClearColor: (web.gpu.GPUColor)?
}
