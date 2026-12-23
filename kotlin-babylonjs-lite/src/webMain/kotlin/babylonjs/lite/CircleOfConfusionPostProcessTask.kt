// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** A post-process task that writes the per-pixel circle-of-confusion (grayscale)
 *  derived from scene depth and the lens focus parameters. */

external interface CircleOfConfusionPostProcessTask : PostProcessTask {
    var lensSize: Double
    var fStop: Double
    var focusDistance: Double
    var focalLength: Double
}
