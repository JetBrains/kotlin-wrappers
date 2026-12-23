// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Adds an entity (mesh, light, camera, transform node, shadow generator, or asset container)
 * to the scene, dispatching on its type. Asset containers are unpacked and each contained
 * entity added recursively. Optional scene-hosted systems such as depth-hosted sprites
 * expose their own opt-in add functions so mesh-only scenes do not pay feature-specific
 * routing bytes here. Adding a camera makes it the scene's active camera (`scene.camera`),
 * replacing any previous one; an asset container's camera is only installed when the scene
 * has none.
 * @param scene - The owning scene (pillar 4b: entities never reference the scene themselves).
 * @param entity - The entity (or asset container) to add.
 * @throws When `entity` is a mesh that was already disposed — `removeFromScene` (or
 * `disposeScene`) releases a mesh's claim on its GPU resources when it leaves its LAST scene, and
 * calling the public `disposeMeshGpu(mesh)` yourself does the same. A disposed mesh is retired for
 * good; create a new mesh instead of re-adding it. The mesh itself is rejected before any scene
 * state is touched; when adding a hierarchy or asset container, entities processed before the
 * offending mesh stay added.
 */

external fun addToScene(scene: SceneContext, entity: SceneEntity)
