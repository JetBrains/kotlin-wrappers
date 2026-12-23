// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Write the TAA source camera's subpixel offset in NDC (X right, Y up) into `out`.
 * Call from a custom pass rendering the same view. Use `"before"` before the
 * TAA task executes in the current frame and `"after"` once it has executed.
 * The offset is zero if TAA execution is disabled or its source is not sized.
 * Does not advance the jitter sequence or modify the camera.
 * @param taa - The TAA task for the view.
 * @param out - Caller-owned destination for the offset.
 * @param phase - Execution order relative to the TAA task in this frame (default `"before"`).
 */

external fun getTaaJitterToRef(
    taa: TaaPostProcessTask,
    `out`: Vec2,
    phase: (String /* "before" | "after" */)? = definedExternally,
)
