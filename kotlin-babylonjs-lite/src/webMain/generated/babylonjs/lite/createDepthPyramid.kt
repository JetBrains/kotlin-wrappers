// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Create a hierarchical depth pyramid for a `width`×`height` depth source. Build it each frame from the live depth
 *  texture (via `createDepthPyramidTask`, or `build()` directly). Owns its COPY/REDUCE pipelines + the mipped texture. */

external fun createDepthPyramid(engine: EngineContext, opts: DepthPyramidOptions): DepthPyramid
