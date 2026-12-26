// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Configuration for {@link createShaderNormalMaterialView}. */

@JsPlainObject
external interface ShaderNormalViewConfig {
    /** Name of the world-position varying the source vertex stage emits. Default `"vWorldPos"`. */

    val worldPosVarying: String?

    /** `@location()` of that varying in the vertex output struct. Default `0`. */

    val worldPosLocation: Double?

    /** Output space of the encoded normal: `"view"` (default — ready for
     *  Blender-style screen-space curvature) or `"world"`. */

    val space: (String /* "view" | "world" */)?

    /** When set, the output ALPHA encodes the fragment's view distance normalized by this range
     *  (`clamp(viewZ / range, 0, 1)`) so a consumer can fade the effect with distance. Clear the target's
     *  alpha to `1` as the "no geometry" sentinel. When omitted, alpha is a flat `1` (validity only). */

    val distanceEncodeRange: Double?
}
