// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Create a `SpriteRenderer` for `surface`, pre-warming pipelines for the layers' blend
 *  modes. Pass the engine directly for the common single-canvas case (since
 *  `EngineContext extends SurfaceContext`); pass an auxiliary surface created via
 *  `createSurface` for multi-canvas. */

external fun createSpriteRenderer(surface: SurfaceContext, opts: SpriteRendererOptions): SpriteRenderer
