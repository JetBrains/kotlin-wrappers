// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Parse a Node Particle Editor graph (from the Babylon snippet server or inline JSON) and build its runtime
 * particle systems. Inline and network snippets automatically normalize supported graph plumbing before building. The analogue of
 * `parseNodeMaterialFromSnippet` for particles.
 *
 * @param engine - The engine (used for texture loads).
 * @param scene - The hosting scene (carried in the per-particle evaluation context).
 * @param snippetId - Snippet id (e.g. `#W5054F`); ignored when `options.json` is provided.
 * @param options - Inline JSON, snippet server override, and emitter position.
 * @returns The built {@link NodeParticleSet}.
 */

external fun parseNodeParticleSetFromSnippet(
    engine: EngineContext,
    scene: SceneContext,
    snippetId: String,
    options: ParseNodeParticleOptions? = definedExternally,
): js.promise.Promise<NodeParticleSet>
