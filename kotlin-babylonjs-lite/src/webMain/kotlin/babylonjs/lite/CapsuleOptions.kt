// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for `createCapsuleData`. Subset of Babylon's CreateCapsule. */

@JsPlainObject
external interface CapsuleOptions {
    /** Total height of the capsule including both caps. Default 1. */

    var height: Double?

    /** Radius of the cylindrical body and both caps. Default 0.25. */

    var radius: Double?

    /** Radius of the top cap; defaults to `radius`. */

    var radiusTop: Double?

    /** Radius of the bottom cap; defaults to `radius`. */

    var radiusBottom: Double?

    /** Number of radial segments around the capsule. Default 16. */

    var tessellation: Double?

    /** Number of height segments along the cylindrical body. Default 2. */

    var subdivisions: Double?

    /** Number of segments per cap; defaults applied to both caps. Default 6. */

    var capSubdivisions: Double?

    /** Number of segments for the top cap; defaults to `capSubdivisions`. */

    var topCapSubdivisions: Double?

    /** Number of segments for the bottom cap; defaults to `capSubdivisions`. */

    var bottomCapSubdivisions: Double?
}
