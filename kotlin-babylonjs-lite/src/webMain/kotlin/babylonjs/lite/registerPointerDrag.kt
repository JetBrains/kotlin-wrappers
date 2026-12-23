// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Register the drag's colliders + handlers with the per-canvas dispatcher for
 *  this utility layer.  Returns a function that unregisters the drag.  When the
 *  last drag for a canvas is unregistered, the dispatcher tears itself down
 *  (canvas listeners are detached, the GPU picker is disposed, the cache entry
 *  is removed) so disposing all gizmos doesn't leak listeners or GPU resources. */

external fun registerPointerDrag(layer: UtilityLayer, canvas: web.html.HTMLCanvasElement, drag: PointerDrag): () -> Unit
