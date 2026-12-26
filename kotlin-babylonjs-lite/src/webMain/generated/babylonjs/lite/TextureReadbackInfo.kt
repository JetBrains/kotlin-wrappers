// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/**
 * Readback strategy: render the selected texels into a temporary RGBA8 texture,
 * then use the shared padded staging-buffer copy to return tightly packed bytes.
 * Babylon.js WebGPUEngine instead copies the requested source region directly to
 * a staging buffer in its source format (and may flush pending framebuffer work).
 * This conversion pass intentionally trades an extra GPU pass for one consistent
 * RGBA8 result across supported color formats and subresources, without requiring
 * `COPY_SRC` on or mutating an existing Lite texture. It does not flush work the
 * application has not submitted, so callers should read after frame submission.
 * /
/ ** Allocation metadata for texture preview controls. Does not guarantee the texture is still live. */

@JsPlainObject
external interface TextureReadbackInfo {
    var kind: String /* "2d" | "cube" | "2d-array" | "3d" */
    var width: Double
    var height: Double
    var depthOrArrayLayers: Double
    var mipLevelCount: Double
}
