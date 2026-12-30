// Automatically generated - do not modify!

package mui.base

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
