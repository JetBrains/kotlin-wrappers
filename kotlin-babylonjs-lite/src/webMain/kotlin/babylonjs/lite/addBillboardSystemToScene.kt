// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Adds a billboard sprite system (camera-facing or axis-locked) to the scene so it is rendered each frame and
 * pickable. Added before `registerScene`, it is drawn from the first frame; added later, once its GPU state is built
 * (`whenSceneBuildsComplete` waits for that). Adding a member again does nothing.
 */

external fun addBillboardSystemToScene(scene: SceneContext, system: BillboardSpriteSystem<BillboardOrientation>)
