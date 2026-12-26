// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/**
 * Draft WebXR/WebGPU binding types
 * (https://github.com/immersive-web/WebXR-WebGPU-Binding).
 *
 * No browser ships `XRGPUBinding` yet and no `@types/ *` package declares it, so
 * Babylon Lite owns these definitions. They are plain interfaces (pillar 4b) that
 * model exactly the subset of the binding the projection-layer renderer uses, plus
 * the constructor shape of the runtime global. They mirror the *shipped* WebGL
 * binding (`XRWebGLBinding` / `XRWebGLSubImage` in `@types/webxr`) so the code is
 * spec-faithful today and runs unchanged once a UA implements the binding.
 *
 * Unlike the ambient `@types/webxr` types (which the public `.d.ts` rollup loads
 * through a `/// <reference types="webxr" />` directive and a published types-only
 * dependency), these have no package to
 * come from — so they are exported, self-contained interfaces that the rollup
 * inlines.
 * /
/ ** Init dictionary for {@link XrGpuBinding.createProjectionLayer}. */

@JsPlainObject
external interface XrGpuProjectionLayerInit {
    /** Color format of the layer's per-view textures. */

    var colorFormat: web.gpu.GPUTextureFormat

    /** Depth/stencil format handed to the compositor for reprojection, if any. */

    var depthStencilFormat: (web.gpu.GPUTextureFormat)?

    /** Extra texture-usage flags ORed into the layer's textures. */

    var textureUsage: (web.gpu.GPUTextureUsage)?

    /** Render-resolution scale relative to {@link XrGpuBinding.nativeProjectionScaleFactor}. */

    var scaleFactor: Double?
}
