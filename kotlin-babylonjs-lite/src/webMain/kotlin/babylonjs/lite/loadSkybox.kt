// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Load a skybox cube texture and register it on the scene.
 *  The auto-builder will create the pipeline and render it.
 *
 *  @param scene   - Scene to register the skybox in
 *  @param baseUrl - Base URL for cube faces (e.g., 'textures/skybox')
 *  @param ext     - File extension (e.g., '.jpg', '.png')
 *  @param size    - Box size (default 100, matches Babylon)
 */

external fun loadSkybox(
    scene: SceneContext,
    baseUrl: String,
    ext: String,
    size: Double? = definedExternally,
): js.promise.Promise<js.void.Void>
