// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for {@link enableLightCookie}. */

@JsPlainObject
external interface LightCookieOptions {
    /** Colour transmittance image. It must stay alive while the cookie exists. Same-backing pixel edits are not tracked. */

    var texture: Texture2D

    /** Rectangle centre, in `parent` space when a parent is set, otherwise world space. */

    var position: js.array.Tuple3<JsNumber, JsNumber, JsNumber>

    /** Full-width vector, from the rectangle's left edge to its right edge. */

    var right: js.array.Tuple3<JsNumber, JsNumber, JsNumber>

    /** Full-height vector, from the rectangle's bottom edge to its top edge. Orthogonal to `right`. */

    var up: js.array.Tuple3<JsNumber, JsNumber, JsNumber>

    /** Texture coordinates at the rectangle's bottom-left and top-right corners, `[uLeft, vBottom, uRight, vTop]`, as a
     *  material sampling this texture would use them (each within [0, 1]; reversed pairs flip the image). Default
     *  `[0, 0, 1, 1]`, upright for `loadTexture2D` images (V up); glTF images are V down, e.g. `[0, 1, 1, 0]`. */

    var uvRect: (js.array.Tuple4<JsNumber, JsNumber, JsNumber, JsNumber>)?

    /** Linear RGB multiplier. Default `[1, 1, 1]`. */

    var color: (js.array.Tuple3<JsNumber, JsNumber, JsNumber>)?

    /** Optional transform parent, for example the light itself for a projector that follows it. */

    var parent: IWorldMatrixProvider?

    /** Whether non-sRGB texture colours are gamma encoded (decoded with the PBR albedo curve). Default true. */

    var gammaSpace: Boolean?
}
