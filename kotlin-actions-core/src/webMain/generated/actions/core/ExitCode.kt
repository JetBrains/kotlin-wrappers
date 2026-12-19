// Automatically generated - do not modify!

package actions.core

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface ExitCode

/**
 * A code indicating that the action was successful
 */
inline val ExitCode.Companion.Success: ExitCode
    get() = unsafeCast(0)

/**
 * A code indicating that the action was a failure
 */
inline val ExitCode.Companion.Failure: ExitCode
    get() = unsafeCast(1)
