// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Allocating convenience wrapper for {@link projectWorldToScreenToRef}.
 * Use the `ToRef` form when projecting repeatedly.
 */

external fun projectWorldToScreen(
    point: Vec3,
    view: Mat4,
    viewProjection: Mat4,
    options: ScreenProjectionOptions,
): ScreenProjectionResult
