// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for `setThinInstanceLodPartner`. */

@JsPlainObject
external interface ThinInstanceLodPartnerOptions {
    /** Camera distance (world units) at which an in-frustum instance switches from `fullMesh` to the LOD partner. */

    var distance: Double

    /** Width (world units) of a per-instance threshold dither window centered on `distance` (default 0 — hard cut). */

    var band: Double?
}
