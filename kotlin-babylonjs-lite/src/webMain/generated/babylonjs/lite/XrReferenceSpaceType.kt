// Automatically generated - do not modify!

package babylonjs.lite

import js.reflect.unsafeCast
import js.union.JsUnion

/** Reference-space type for an XR session. Local mirror of the DOM `XRReferenceSpaceType` alias. */

@JsUnion
sealed /* union */
external interface XrReferenceSpaceType

inline val XrReferenceSpaceType.Companion.viewer: XrReferenceSpaceType
    get() = unsafeCast("viewer")

inline val XrReferenceSpaceType.Companion.local: XrReferenceSpaceType
    get() = unsafeCast("local")

inline val XrReferenceSpaceType.Companion.localFloor: XrReferenceSpaceType
    get() = unsafeCast("local-floor")

inline val XrReferenceSpaceType.Companion.boundedFloor: XrReferenceSpaceType
    get() = unsafeCast("bounded-floor")

inline val XrReferenceSpaceType.Companion.unbounded: XrReferenceSpaceType
    get() = unsafeCast("unbounded")

