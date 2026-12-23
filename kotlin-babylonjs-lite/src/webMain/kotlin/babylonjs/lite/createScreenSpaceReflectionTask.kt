// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Create a current-frame Hi-Z reflection tracer. Add it after its color (and color mips), depth pyramid, and geometry
 * producers. The output is a reflection signal for later material composition, not an already-composited scene image. */

external fun createScreenSpaceReflectionTask(
    config: ScreenSpaceReflectionTaskConfig,
    engine: EngineContext,
    scene: SceneContext? = definedExternally,
): ScreenSpaceReflectionTask
