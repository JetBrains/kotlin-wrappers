// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Move a registered rendering context to `index` in `surface`'s render order.
 *
 * `index` is the context's final position and is clamped to the registry bounds.
 * Returns false (and changes nothing) when `context` is not registered on `surface`.
 * Contexts render in list order, so an overlay such as a utility layer should sit
 * immediately after the scene it composites onto.
 * @throws RangeError when `index` is not an integer.
 */

external fun moveRenderingContext(surface: SurfaceContext, context: RenderingContext_2, index: Double): Boolean
