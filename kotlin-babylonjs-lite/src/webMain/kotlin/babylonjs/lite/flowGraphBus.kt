// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Get (or lazily create) the scene-scoped event bus shared by every flow graph
 *  attached to `scene`. Sharing one bus lets graphs exchange custom events
 *  (BJS `FlowGraphSceneEventCoordinator`). */

external fun flowGraphBus(scene: SceneContext): FgEventBus
