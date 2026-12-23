// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Fetch + parse a `.sog` archive and attach the resulting splat cloud to `scene`.
 *
 *  The returned mesh has `rotation.x = Math.PI` set on the scene node, matching
 *  the BJS reference convention. SOG / PlayCanvas / SuperSplat assets are
 *  authored "Y-down", and BJS compensates with `mesh.rotation.x = Math.PI`
 *  at scene-graph time. */

external fun loadSOG(scene: SceneContext, url: String): js.promise.Promise<GaussianSplattingMesh>
