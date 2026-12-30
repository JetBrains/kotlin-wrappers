// Automatically generated - do not modify!

package mui.material

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface Size {
    sealed interface small : Size, BaseSize, NormalSize
    sealed interface medium : Size, BaseSize
    sealed interface normal : NormalSize
    sealed interface large : Size
}

inline val Size.Companion.small: Size.small
    get() = unsafeCast("small")

inline val Size.Companion.medium: Size.medium
    get() = unsafeCast("medium")

inline val Size.Companion.normal: Size.normal
    get() = unsafeCast("normal")

inline val Size.Companion.large: Size.large
    get() = unsafeCast("large")

sealed /* union */
external interface BaseSize

sealed /* union */
external interface NormalSize
