// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylon.lite

/**
 * Write an orientation matrix that maps local +Z to `forward` and local +Y to
 * `up`. Inputs must be normalized and orthogonal.
 */

external fun <T : JsAny /* Float32Array | Float64Array */> writeMat4FromLookDirectionLHIntoBuffer(
    `out`: T,
    forward: Vec3,
    up: Vec3,
): T
