// Automatically generated - do not modify!

package babylonjs.lite

import js.reflect.unsafeCast
import js.union.JsUnion

/** WebXR session modes Babylon Lite supports. */

@JsUnion
sealed /* union */
external interface XrSessionMode

inline val XrSessionMode.Companion.immersiveVr: XrSessionMode
    get() = unsafeCast("immersive-vr")

inline val XrSessionMode.Companion.immersiveAr: XrSessionMode
    get() = unsafeCast("immersive-ar")

