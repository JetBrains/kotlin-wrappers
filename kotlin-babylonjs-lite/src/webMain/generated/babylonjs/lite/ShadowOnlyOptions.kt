// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for {@link setShadowOnly}. */

@JsPlainObject
external interface ShadowOnlyOptions {
    /** Linear-RGB color shown where the shadow falls. Default black (`[0, 0, 0]`). */

    var color: (js.array.Tuple3<JsNumber, JsNumber, JsNumber>)?

    /** Maximum opacity at the darkest part of the shadow, range [0, 1]. Default 1.0. */

    var opacity: Double?

    /** Falloff sharpness for the shadow's soft edges. Default 1.0. Higher values steepen
     *  the falloff, giving crisper visible edges. */

    var falloff: Double?
}
