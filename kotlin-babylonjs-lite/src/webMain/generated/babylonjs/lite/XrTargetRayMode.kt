// Automatically generated - do not modify!

package babylonjs.lite

import js.reflect.unsafeCast
import js.union.JsUnion

/** Target-ray mode of an XR input source. Local mirror of the DOM `XRTargetRayMode` alias. */

@JsUnion
sealed /* union */
external interface XrTargetRayMode

inline val XrTargetRayMode.Companion.gaze: XrTargetRayMode
    get() = unsafeCast("gaze")

inline val XrTargetRayMode.Companion.trackedPointer: XrTargetRayMode
    get() = unsafeCast("tracked-pointer")

inline val XrTargetRayMode.Companion.screen: XrTargetRayMode
    get() = unsafeCast("screen")

inline val XrTargetRayMode.Companion.transientPointer: XrTargetRayMode
    get() = unsafeCast("transient-pointer")

