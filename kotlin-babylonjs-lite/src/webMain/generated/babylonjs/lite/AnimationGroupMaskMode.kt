// Automatically generated - do not modify!

package babylonjs.lite

import js.reflect.unsafeCast
import js.union.JsUnion

/** Mode controlling how an {@link AnimationGroupMask} filters targets. */

@JsUnion
sealed /* union */
external interface AnimationGroupMaskMode

inline val AnimationGroupMaskMode.Companion.Include: AnimationGroupMaskMode
    get() = unsafeCast(0)

inline val AnimationGroupMaskMode.Companion.Exclude: AnimationGroupMaskMode
    get() = unsafeCast(1)

