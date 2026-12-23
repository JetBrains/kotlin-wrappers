// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** A post-process task that offsets the red/green/blue channels to simulate lens chromatic aberration. */

external interface ChromaticAberrationPostProcessTask : PostProcessTask {
    var aberrationAmount: Double
    var direction: PostProcessVec2_2
    var radialIntensity: Double
    var centerPosition: PostProcessVec2_2
}
