// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Removes a billboard sprite system from the scene. It stops drawing and being pickable immediately; its
 * scene-built GPU resources are released once in-flight frames finish. Returns `false` when the system was not
 * in the scene.
 */

external fun removeBillboardSystemFromScene(
    scene: SceneContext,
    system: BillboardSpriteSystem<BillboardOrientation>,
): Boolean
