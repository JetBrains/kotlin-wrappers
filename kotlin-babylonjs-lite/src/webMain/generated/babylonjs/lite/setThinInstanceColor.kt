// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Update ONE instance's RGBA color in place — the color twin of `setThinInstanceMatrix`. Only the
 *  touched span re-uploads (dirty-range), so per-instance color churn (e.g. streamed instances carrying
 *  per-slot animation timestamps) stays cheap on large pools. Requires colors to have been set via
 *  `setThinInstanceColors` first. */

external fun setThinInstanceColor(mesh: Mesh, index: Double, r: Double, g: Double, b: Double, a: Double)
