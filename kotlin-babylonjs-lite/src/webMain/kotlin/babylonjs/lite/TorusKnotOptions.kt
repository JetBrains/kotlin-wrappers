// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for {@link createTorusKnotData}. Subset of Babylon's CreateTorusKnot. */

@JsPlainObject
external interface TorusKnotOptions {
    /** Global radius of the torus knot. Default 2. */

    var radius: Double?

    /** Thickness of the tube. Default 0.5. */

    var tube: Double?

    /** Number of sides on each tube segment. Default 32. */

    var radialSegments: Double?

    /** Number of tubes the knot is decomposed into. Default 32. */

    var tubularSegments: Double?

    /** Number of windings around the z axis. Default 2. */

    var p: Double?

    /** Number of windings around the x axis. Default 3. */

    var q: Double?
}
