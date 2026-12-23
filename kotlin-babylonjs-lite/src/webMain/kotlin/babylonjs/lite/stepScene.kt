// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Advance one fixed simulation step of a headless scene created against a {@link createNullEngine}
 * engine. This is the server-side replacement for the `requestAnimationFrame` loop that
 * `startEngine` runs in the browser.
 *
 * It sets the frame delta and runs the scene's per-frame update, which fires all
 * `onBeforeRender(scene, …)` callbacks (physics step, animation evaluation, user logic). It does
 * **not** record or submit any GPU work.
 *
 * @param engine - A null engine from {@link createNullEngine}.
 * @param scene - A scene created with `createSceneContext(engine, { defaultRenderTask: false })`.
 * @param deltaMs - The fixed timestep for this step, in milliseconds (e.g. `1000 / 60`).
 */

external fun stepScene(engine: EngineContext, scene: SceneContext, deltaMs: Double)
