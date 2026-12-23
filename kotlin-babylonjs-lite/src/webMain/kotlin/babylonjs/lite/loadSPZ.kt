// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Fetch + parse a `.spz` asset and attach the splat cloud to `scene`.
 *
 *  The returned mesh has `rotation.x = Math.PI` set on the scene node, matching
 *  the BJS reference convention. SPZ assets are authored "Y-down", and BJS
 *  compensates with `mesh.rotation.x = Math.PI` at scene-graph time. */

external fun loadSPZ(scene: SceneContext, url: String): js.promise.Promise<GaussianSplattingMesh>
