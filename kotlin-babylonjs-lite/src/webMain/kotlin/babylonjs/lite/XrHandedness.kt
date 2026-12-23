// Automatically generated - do not modify!

package babylonjs.lite

import js.reflect.unsafeCast
import js.union.JsUnion

/** Handedness of an XR input source. Local mirror of the DOM `XRHandedness` alias. */

@JsUnion
sealed /* union */
external interface XrHandedness

inline val XrHandedness.Companion.none: XrHandedness
    get() = unsafeCast("none")

inline val XrHandedness.Companion.left: XrHandedness
    get() = unsafeCast("left")

inline val XrHandedness.Companion.right: XrHandedness
    get() = unsafeCast("right")

