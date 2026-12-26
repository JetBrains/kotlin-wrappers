// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Resolves once the meshes added to the scene, or given a new material, after `registerScene()`
 * have been built, together with the billboards, depth-hosted sprite layers, text and particle
 * systems added after it.
 *
 * Such meshes are built asynchronously when they need a material group or pipeline variant the
 * scene has not built yet, and appear in a later frame; the other renderables are always built
 * asynchronously. A scene that renders on demand can await this and then render again (or take a
 * screenshot) so they are not missing.
 *
 * Meshes still queued for the next frame are handed to the build here, so no frame has to be
 * rendered first. Builds started while waiting are waited for too.
 *
 * Errors do not reject: as with continuous rendering, they are thrown from the next rendered frame.
 * That covers failed builds, a failed load of the runtime build code, and a rebuild that throws
 * while the queue is drained (the mesh then stays queued, and the next frame retries it after
 * throwing that error).
 *
 * Explicit rebuild APIs such as `rebuildMaterial()` return their own promise; await it separately.
 * Before the scene is registered this resolves immediately; await `registerScene()` for the initial
 * build.
 */

external fun whenSceneBuildsComplete(scene: SceneContext): js.promise.Promise<js.void.Void>
