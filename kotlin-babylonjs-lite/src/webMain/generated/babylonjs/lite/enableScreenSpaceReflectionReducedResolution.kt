// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Opt into reduced-resolution screen-space reflections, half by default: the task traces one ray per 2×2 pixels (each from
 * one of their input pixels; one per 4×4 at scale 0.25) and runs its roughness filter at that size, then a plane- and
 * normal-aware upsample writes its full-resolution output, so reflections stay on their own surface. Half is about two to
 * five times faster than full resolution depending on the scene (fewer rays, smaller filter chains, one full-resolution
 * pass); rough reflections are nearly unchanged, while mirror reflections lose detail finer than two pixels. Returns the
 * same mutable settings when called again for the task.
 */

external fun enableScreenSpaceReflectionReducedResolution(task: ScreenSpaceReflectionTask): ScreenSpaceReflectionReducedResolutionSettings
