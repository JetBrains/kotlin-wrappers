// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Cache a DOM surface's CSS dimensions with `ResizeObserver`, avoiding layout reads
 * from the per-frame `resizeSurface` call. Returns a disposer.
 */

external fun enableSurfaceResizeObserver(surface: SurfaceContext): () -> Unit
