// Automatically generated - do not modify!

package web.cssom

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface Flex

inline val Flex.Companion.content: Flex
    get() = unsafeCast("content")

inline val Flex.Companion.fitContent: Flex
    get() = unsafeCast("fit-content")

inline val Flex.Companion.maxContent: Flex
    get() = unsafeCast("max-content")

inline val Flex.Companion.minContent: Flex
    get() = unsafeCast("min-content")

inline fun Flex(
    grow: FlexGrow,
    basis: FlexBasis,
): Flex =
    unsafeCast("$grow $basis")

inline fun Flex(
    grow: FlexGrow,
    shrink: FlexShrink,
): Flex =
    unsafeCast("$grow $shrink")

inline fun Flex(
    grow: FlexGrow,
    shrink: FlexShrink,
    basis: FlexBasis,
): Flex =
    unsafeCast("$grow $shrink $basis")
