// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

external interface GeometryRendererTask : Task {
    /** The optional target texture the task wrote the real (lit) color into.
     *  Equal to {@link GeometryRendererTaskConfig.targetTexture} when the
     *  config provided one, otherwise `undefined`. */

    val outputTexture: RenderTarget?

    /** Single-attachment depth `RenderTarget` exposing the pass's depth/stencil
     *  attachment. Downstream tasks (e.g. a `RenderTask` running after the
     *  geometry pass) can consume this as a depth input to reuse the values
     *  written here. When the caller supplied an external `depthTexture` in the
     *  config, this returns that same RT; otherwise it wraps the MRT-owned
     *  depth and is populated post-`record()`. */

    val geometryDepthTexture: RenderTarget

    /** Per-type accessors. `null` when that type was not requested. Each value
     *  is a single-attachment `RenderTarget` whose color slot aliases the
     *  matching MRT attachment, so downstream tasks (copy-to-texture, etc.)
     *  can consume it like an ordinary RT. */

    val geometryIrradianceTexture: RenderTarget?
    val geometryWorldPositionTexture: RenderTarget?
    val geometryLocalPositionTexture: RenderTarget?
    val geometryReflectivityTexture: RenderTarget?
    val geometryViewDepthTexture: RenderTarget?
    val geometryNormalizedViewDepthTexture: RenderTarget?
    val geometryScreenspaceDepthTexture: RenderTarget?
    val geometryViewNormalTexture: RenderTarget?
    val geometryWorldNormalTexture: RenderTarget?
    val geometryAlbedoTexture: RenderTarget?
    val geometryLinearVelocityTexture: RenderTarget?
    val geometryMeshBlendTagTexture: RenderTarget?

    /** Present when `createEnvironmentSpecularTextureDescription` ran before the task was created. */

    val geometryEnvironmentSpecularTexture: RenderTarget?

    /** Skip a mesh from the velocity attachment's previous-world tracking. */

    fun excludeFromVelocity(mesh: Mesh)

    /** Re-include a mesh in velocity tracking. */

    fun includeInVelocity(mesh: Mesh)
}
