// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Build an NPE set with both flow-map and noise-texture updates.
 * @deprecated Texture-update blocks now load from the graph; use {@link buildNodeParticleSet}.
 */

external fun buildNodeParticleSetWithTextureUpdates(
    engine: EngineContext,
    scene: SceneContext,
    graph: ParticleGraph,
    options: BuildNodeParticleOptions? = definedExternally,
): js.promise.Promise<NodeParticleSet>
