// Automatically generated - do not modify!

package web.router

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface RunningStatus

inline val RunningStatus.Companion.notRunning: RunningStatus
    get() = unsafeCast("not-running")

inline val RunningStatus.Companion.running: RunningStatus
    get() = unsafeCast("running")
