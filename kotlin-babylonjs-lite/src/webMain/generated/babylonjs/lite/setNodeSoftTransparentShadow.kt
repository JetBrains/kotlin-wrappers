// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Make `mat` cast a partial shadow proportional to its opacity, like BJS
 *  `ShadowGenerator.enableSoftTransparentShadow`: the shadow-map pass of every filter (PCF, CSM and ESM)
 *  discards its fragments with an ordered 8x8 dither whose density follows the graph's output alpha, and the
 *  filter averages the pattern into a soft shadow. Call before the scene is first built. */

external fun setNodeSoftTransparentShadow(mat: NodeMaterial)
