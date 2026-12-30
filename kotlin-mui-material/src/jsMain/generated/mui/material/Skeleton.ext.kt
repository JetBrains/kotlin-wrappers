// Automatically generated - do not modify!

package mui.material

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface SkeletonAnimation

inline val SkeletonAnimation.Companion.pulse: SkeletonAnimation
    get() = unsafeCast("pulse")

inline val SkeletonAnimation.Companion.wave: SkeletonAnimation
    get() = unsafeCast("wave")

inline val SkeletonAnimation.Companion.`false`: SkeletonAnimation
    get() = unsafeCast(false)

@JsUnion
sealed /* union */
external interface SkeletonVariant

inline val SkeletonVariant.Companion.text: SkeletonVariant
    get() = unsafeCast("text")

inline val SkeletonVariant.Companion.rectangular: SkeletonVariant
    get() = unsafeCast("rectangular")

inline val SkeletonVariant.Companion.rounded: SkeletonVariant
    get() = unsafeCast("rounded")

inline val SkeletonVariant.Companion.circular: SkeletonVariant
    get() = unsafeCast("circular")
