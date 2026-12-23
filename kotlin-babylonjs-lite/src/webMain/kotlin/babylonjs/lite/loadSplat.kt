// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Fetch + parse a Gaussian-splat asset and attach it to `scene`. */

external fun loadSplat(
    scene: SceneContext,
    url: String,
    fragments: (js.array.ReadonlyArray<GsShaderFragment>)? = definedExternally,
): js.promise.Promise<GaussianSplattingMesh>
