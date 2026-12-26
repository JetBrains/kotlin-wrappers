// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Project a point through an explicit world and view-projection transform into
 * viewport pixels. Unlike the canvas-oriented helpers below, zero-sized
 * viewports are valid and collapse the corresponding output coordinate.
 */

external fun <T : Vec3> projectPointToViewportToRef(
    point: Vec3,
    world: Mat4,
    transform: Mat4,
    viewport: PixelViewport,
    result: T,
): T
