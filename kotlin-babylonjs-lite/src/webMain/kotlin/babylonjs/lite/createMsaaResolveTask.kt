// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Create a task that resolves a multisampled colour target, and optionally its depth, into single-sample targets
 * for post-process and screen-space tasks. The colour is averaged in a tone-mapped space, which suits linear HDR colour.
 * @param config - Source target, and whether to resolve its depth too.
 * @param engine - The owning engine.
 * @param scene - Optional owning scene.
 * @returns The resolve task; add it after the tasks that render into the source.
 */

external fun createMsaaResolveTask(
    config: MsaaResolveTaskConfig,
    engine: EngineContext,
    scene: SceneContext? = definedExternally,
): MsaaResolveTask
