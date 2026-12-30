// Automatically generated - do not modify!

package mui.material

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface SnackbarCloseReason

inline val SnackbarCloseReason.Companion.timeout: SnackbarCloseReason
    get() = unsafeCast("timeout")

inline val SnackbarCloseReason.Companion.clickaway: SnackbarCloseReason
    get() = unsafeCast("clickaway")

inline val SnackbarCloseReason.Companion.escapeKeyDown: SnackbarCloseReason
    get() = unsafeCast("escapeKeyDown")

@JsUnion
sealed /* union */
external interface SnackbarOriginVertical

inline val SnackbarOriginVertical.Companion.top: SnackbarOriginVertical
    get() = unsafeCast("top")

inline val SnackbarOriginVertical.Companion.bottom: SnackbarOriginVertical
    get() = unsafeCast("bottom")

@JsUnion
sealed /* union */
external interface SnackbarOriginHorizontal

inline val SnackbarOriginHorizontal.Companion.left: SnackbarOriginHorizontal
    get() = unsafeCast("left")

inline val SnackbarOriginHorizontal.Companion.center: SnackbarOriginHorizontal
    get() = unsafeCast("center")

inline val SnackbarOriginHorizontal.Companion.right: SnackbarOriginHorizontal
    get() = unsafeCast("right")
