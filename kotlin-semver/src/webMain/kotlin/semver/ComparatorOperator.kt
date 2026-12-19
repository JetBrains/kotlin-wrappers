package semver

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface ComparatorOperator

inline val ComparatorOperator.Companion.empty: ComparatorOperator
    get() = unsafeCast("")

inline val ComparatorOperator.Companion.equal: ComparatorOperator
    get() = unsafeCast("=")

inline val ComparatorOperator.Companion.less: ComparatorOperator
    get() = unsafeCast("<")

inline val ComparatorOperator.Companion.greater: ComparatorOperator
    get() = unsafeCast(">")

inline val ComparatorOperator.Companion.lessEqual: ComparatorOperator
    get() = unsafeCast("<=")

inline val ComparatorOperator.Companion.greaterEqual: ComparatorOperator
    get() = unsafeCast(">=")
