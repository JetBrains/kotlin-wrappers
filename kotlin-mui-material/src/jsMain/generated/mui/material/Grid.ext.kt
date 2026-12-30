// Automatically generated - do not modify!

package mui.material

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface GridDirection

inline val GridDirection.Companion.row: GridDirection
    get() = unsafeCast("row")

inline val GridDirection.Companion.rowReverse: GridDirection
    get() = unsafeCast("row-reverse")

@JsUnion
sealed /* union */
external interface GridWrap

inline val GridWrap.Companion.nowrap: GridWrap
    get() = unsafeCast("nowrap")

inline val GridWrap.Companion.wrap: GridWrap
    get() = unsafeCast("wrap")

inline val GridWrap.Companion.wrapReverse: GridWrap
    get() = unsafeCast("wrap-reverse")

/**
 * Lost from union: number
 */
@JsUnion
sealed /* union */
external interface GridSize

inline val GridSize.Companion.auto: GridSize
    get() = unsafeCast("auto")

inline val GridSize.Companion.grow: GridSize
    get() = unsafeCast("grow")

inline val GridSize.Companion.`false`: GridSize
    get() = unsafeCast(false)

inline fun GridSize(
    value: Int,
): GridSize =
    unsafeCast(value)

/**
 * Lost from union: number
 */
@JsUnion
sealed /* union */
external interface GridOffset

inline val GridOffset.Companion.auto: GridOffset
    get() = unsafeCast("auto")

inline fun GridOffset(
    value: Int,
): GridOffset =
    unsafeCast(value)
