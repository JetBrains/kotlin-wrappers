// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

@JsPlainObject
external interface MeshBlendingPostProcessTaskConfig {
    var name: String?
    var sourceTexture: RenderTarget
    var meshBlendTagTexture: RenderTarget
    var depthTexture: RenderTarget
    var baseColorTexture: RenderTarget?
    var targetTexture: RenderTarget?
    var camera: Camera
    var quality: MeshBlendQuality?
    var depthType: MeshBlendDepthType?
    var debugMode: MeshBlendDebugMode?
    var radiusClasses: (js.array.ReadonlyArray<MeshBlendRadiusDefinition>)?
    var slopeFactor: Double?
    var enabled: Boolean?
    var alphaMode: PostProcessAlphaMode?
    var viewport: NormalizedViewport?
    var clear: Boolean?
}
