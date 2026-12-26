// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** A 2D texture array handle. It is a `Texture2D` (so it drops straight into
 *  `setEffectTexture` / material sampler bindings) whose `view` is created with
 *  `dimension:"2d-array"`, plus a `layers` count. Bind it to a shader sampler
 *  declared `viewDimension:"2d-array"` and sample it in WGSL as
 *  `texture_2d_array<f32>`. */

@JsPlainObject
external interface Texture2DArray : Texture2D {
    var layers: Double
}
