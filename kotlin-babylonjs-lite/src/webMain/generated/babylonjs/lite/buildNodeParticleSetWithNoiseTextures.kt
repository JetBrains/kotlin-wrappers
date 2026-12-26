// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Build an NPE set with `UpdateNoiseBlock` support.
 * @deprecated Noise-texture blocks now load from the graph; use {@link buildNodeParticleSet}.
 */

external fun buildNodeParticleSetWithNoiseTextures(
    engine: EngineContext,
    scene: SceneContext,
    graph: ParticleGraph,
    options: BuildNodeParticleOptions? = definedExternally,
): js.promise.Promise<NodeParticleSet>
