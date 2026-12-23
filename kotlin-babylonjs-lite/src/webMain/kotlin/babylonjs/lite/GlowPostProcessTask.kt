// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** One compound frame-graph task: emissive geometry, four blurs, then additive composition. */

external interface GlowPostProcessTask : Task {
    /** Borrowed color destination. To compose elsewhere, reassign it with `resolveTexture`, then rebuild the task. */

    var outputTexture: RenderTarget

    /** Borrowed single-sample resolve destination of a multisample `outputTexture`. */

    var resolveTexture: RenderTarget?
    val emissiveTexture: RenderTarget
    val blurredTextures: js.array.Tuple2<RenderTarget, RenderTarget>
    var meshes: (js.array.ReadonlyArray<Mesh>)?
    var camera: Camera?
    var intensity: Double
    var isEnabled: Boolean
    var blurKernelSize: Double
    var neutralColor: GlowColor
    var excludeByDefault: Boolean
    val includedOnlyMeshes: js.collections.JsSet<Mesh>
    val excludedMeshes: js.collections.JsSet<Mesh>
    var customEmissiveColorSelector: GlowEmissiveColorSelector?
    var customEmissiveTextureSelector: GlowEmissiveTextureSelector?
}
