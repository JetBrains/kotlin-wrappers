// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

external interface MeshBlendingPostProcessTask : Task {
    var sourceTexture: RenderTarget
    var meshBlendTagTexture: RenderTarget
    var depthTexture: RenderTarget
    var baseColorTexture: RenderTarget?
    var targetTexture: RenderTarget?
    val outputTexture: RenderTarget
    var camera: Camera
    var quality: MeshBlendQuality
    var depthType: MeshBlendDepthType
    var debugMode: MeshBlendDebugMode
    val radiusClasses: MeshBlendRadiusDefinitions
    var slopeFactor: Double
    var enabled: Boolean
    var alphaMode: PostProcessAlphaMode
    var viewport: NormalizedViewport?
    var clear: Boolean
    fun updateUniforms()
}
