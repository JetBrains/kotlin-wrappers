// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for the default text layout helper, expressed in output pixels with simple LTR word wrapping. */

@JsPlainObject
external interface TextLayoutOptions {
    /** Max line width in pixels before word-wrap. Default: Infinity. */

    val maxWidth: Double?

    /** Line-height multiplier. Default: 1.2. */

    val lineHeight: Double?

    /** Horizontal alignment. Default: "left". */

    val align: (String /* "left" | "center" | "right" */)?

    /** Extra spacing in font units. Default: 0. */

    val letterSpacing: Double?

    /** Tab size in spaces. Default: 4. */

    val tabSize: Double?
}
