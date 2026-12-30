// Automatically generated - do not modify!

package mui.material.styles

import js.objects.ReadonlyRecord
import js.reflect.unsafeCast
import js.union.JsUnion
import kotlinx.js.JsPlainObject

@JsUnion
sealed /* union */
external interface DensityKey

inline val DensityKey.Companion.xxSmall: DensityKey
    get() = unsafeCast("xxSmall")

inline val DensityKey.Companion.xSmall: DensityKey
    get() = unsafeCast("xSmall")

inline val DensityKey.Companion.small: DensityKey
    get() = unsafeCast("small")

inline val DensityKey.Companion.medium: DensityKey
    get() = unsafeCast("medium")

inline val DensityKey.Companion.large: DensityKey
    get() = unsafeCast("large")

inline val DensityKey.Companion.xLarge: DensityKey
    get() = unsafeCast("xLarge")

inline val DensityKey.Companion.xxLarge: DensityKey
    get() = unsafeCast("xxLarge")

@JsUnion
sealed /* union */
external interface DensitySizingKey

inline val DensitySizingKey.Companion.touchTarget: DensitySizingKey
    get() = unsafeCast("touchTarget")

inline val DensitySizingKey.Companion.iconSize: DensitySizingKey
    get() = unsafeCast("iconSize")

/**
 * The scale a theme ended up with, in px numbers, for code that needs the
 * values in JS (MUI X derives row heights from `touchTarget + small`). Written
 * to `theme.unstable_densityScale` by `unstable_enhanceDensity`.
 */
@JsPlainObject
external interface ResolvedDensityScale {
    val touchTarget: Double
    val iconSize: Double
    val spacing: ReadonlyRecord<DensityKey, Double>
}

/**
 * What `unstable_enhanceDensity` accepts as its second argument.
 */
@JsPlainObject
external interface DensityScaleOverrides {
    val touchTarget: Double?
    val iconSize: Double?
    val spacing: ReadonlyRecord<DensityKey, Double>?
}
