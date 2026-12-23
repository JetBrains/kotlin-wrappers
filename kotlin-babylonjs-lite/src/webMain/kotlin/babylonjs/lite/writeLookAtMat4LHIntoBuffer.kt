// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Write an LH look-at view matrix into `out` without allocating. Matches
 *  Babylon.js Matrix.LookAtLHToRef. Storage may be F32- or F64-backed.
 *
 *  Degenerate input (eye on target, or the view direction parallel to `up`)
 *  writes a pure identity matrix, matching `createLookAtMat4LH`'s previous
 *  identity-fallback behaviour. This writer fully overwrites all 16 elements
 *  on every path — see the "writers fully overwrite" convention noted in
 *  `write-ortho-off-center-mat4-lh-into-buffer.ts`. */

external fun writeLookAtMat4LHIntoBuffer(
    `out`: JsAny, /* Float32Array | Float64Array */
    eye: Vec3,
    target: Vec3,
    up: Vec3,
)
