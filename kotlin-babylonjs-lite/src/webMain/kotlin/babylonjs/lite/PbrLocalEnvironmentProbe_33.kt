// Automatically generated - do not modify!

package babylonjs.lite

import kotlinx.js.JsPlainObject

@JsPlainObject
external interface PbrLocalEnvironmentProbe_33 {
    /** Box projection and influence are the backward-compatible default. */

    val shape: (String /* "box" */)?

    /** Full extents of the parallax-projection box. */

    val projectionSize: js.array.Tuple3<JsNumber, JsNumber, JsNumber>

    /** Full extents where this probe has full influence. */

    val influenceInnerSize: js.array.Tuple3<JsNumber, JsNumber, JsNumber>

    /** Centre of the outer influence box. Defaults to influencePosition. */

    val influenceOuterPosition: (js.array.Tuple3<JsNumber, JsNumber, JsNumber>)?

    /** Full extents where this probe reaches zero influence. */

    val influenceOuterSize: js.array.Tuple3<JsNumber, JsNumber, JsNumber>
}
