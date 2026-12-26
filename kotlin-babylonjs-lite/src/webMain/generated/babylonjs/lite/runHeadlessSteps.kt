// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Convenience driver: advance a headless scene by a fixed number of steps at a fixed timestep.
 * Equivalent to calling {@link stepScene} `steps` times.
 *
 * @param engine - A null engine from {@link createNullEngine}.
 * @param scene - A scene created with `createSceneContext(engine, { defaultRenderTask: false })`.
 * @param steps - Number of fixed steps to advance.
 * @param deltaMs - The fixed timestep per step, in milliseconds (default `1000 / 60`).
 */

external fun runHeadlessSteps(
    engine: EngineContext,
    scene: SceneContext,
    steps: Double,
    deltaMs: Double? = definedExternally,
)
