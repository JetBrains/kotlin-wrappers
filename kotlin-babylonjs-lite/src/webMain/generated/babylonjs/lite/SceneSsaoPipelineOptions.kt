// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for a scene-output ambient-occlusion pipeline. */

@JsPlainObject
external interface SceneSsaoPipelineOptions {
    var name: String?
    var resolutionScale: Double?
    var radius: Double?
    var intensity: Double?
    var base: Double?
    var fadeEnd: Double?

    /** Caller-owned final color target, for explicit post-process/overlay composition. */

    var targetTexture: RenderTarget?

    /** Optional single-sample resolve destination for a multisample targetTexture. */

    var resolveTexture: RenderTarget?

    /**
     * Format of the intermediate depth texture allocated to resolve multisampled scene depth (MSAA only).
     * Defaults to `"depth32float"`, which copies the sampled depth without another quantization step
     * (`depth24plus` is not guaranteed to use less memory: WebGPU may back it with 32-bit float depth).
     */

    var depthResolveFormat: (String /* "depth24plus" | "depth32float" */)?
}
