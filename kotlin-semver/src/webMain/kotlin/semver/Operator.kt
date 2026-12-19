package semver

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface Operator

val Operator.Companion.strictEqual: Operator
    get() = unsafeCast("===")

val Operator.Companion.strictNotEqual: Operator
    get() = unsafeCast("!==")

val Operator.Companion.empty: Operator
    get() = unsafeCast("")

val Operator.Companion.assign: Operator
    get() = unsafeCast("=")

val Operator.Companion.equal: Operator
    get() = unsafeCast("==")

val Operator.Companion.notEqual: Operator
    get() = unsafeCast("!=")

val Operator.Companion.greater: Operator
    get() = unsafeCast(">")

val Operator.Companion.greaterEqual: Operator
    get() = unsafeCast(">=")

val Operator.Companion.less: Operator
    get() = unsafeCast("<")

val Operator.Companion.lessEqual: Operator
    get() = unsafeCast("<=")
