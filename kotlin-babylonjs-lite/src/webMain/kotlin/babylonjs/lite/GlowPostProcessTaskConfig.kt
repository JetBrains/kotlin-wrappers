// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Selective emissive rendering and Gaussian glow over a borrowed color destination. */

@JsPlainObject
external interface GlowPostProcessTaskConfig {
    var name: String?
    var targetTexture: RenderTarget
    var resolveTexture: RenderTarget?
    var meshes: (js.array.ReadonlyArray<Mesh>)?
    var camera: Camera?
    var mainTextureRatio: Double?
    var mainTextureFixedSize: Double?

    /** Babylon texture type: 0 = unsigned byte (default), 2 = half float. */

    var mainTextureType: Double?

    /** Babylon texture format: 5 = RGBA. */

    var mainTextureFormat: Double?
    var blurKernelSize: Double?
    var intensity: Double?
    var isEnabled: Boolean?
    var neutralColor: GlowColor?
    var alphaBlendingMode: Double?
    var ldrMerge: Boolean?
    var excludeByDefault: Boolean?
    var customEmissiveColorSelector: GlowEmissiveColorSelector?
    var customEmissiveTextureSelector: GlowEmissiveTextureSelector?
}
