// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Pure result of {@link computePointerVisual}: where the beam and cursor go. */

@JsPlainObject
external interface PointerVisual {
    /** True when the ray hit a mesh (cursor is shown). */

    var hit: Boolean

    /** Beam length in metres — the hit distance, or `maxLength` on a miss. */

    var beamLength: Double

    /** World-space centre of the laser box. */

    var laserPosition: js.array.Tuple3<JsNumber, JsNumber, JsNumber>

    /** World-space cursor position — meaningful only when {@link hit}. */

    var cursorPosition: js.array.Tuple3<JsNumber, JsNumber, JsNumber>
}
