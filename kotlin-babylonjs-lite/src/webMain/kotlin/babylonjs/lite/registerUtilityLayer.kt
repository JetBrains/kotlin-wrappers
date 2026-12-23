// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Register the utility layer immediately after its main scene and earlier layers.
 *  While the main scene is not registered the layer stays registered but renders
 *  nothing; the order is restored when the main scene is registered again. */

external fun registerUtilityLayer(utility: UtilityLayer): js.promise.Promise<js.void.Void>
