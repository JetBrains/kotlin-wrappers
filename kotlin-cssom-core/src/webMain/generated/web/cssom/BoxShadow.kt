// Automatically generated - do not modify!

package web.cssom

import js.reflect.unsafeCast
import js.union.JsUnion

sealed external interface BoxShadow

@JsUnion
sealed /* union */
external interface BoxShadowInset

inline val BoxShadowInset.Companion.inset: BoxShadowInset
    get() = unsafeCast("inset")

inline fun BoxShadow(
    offsetX: Length,
    offsetY: Length,
    color: Color,
): BoxShadow =
    unsafeCast("$offsetX $offsetY $color")

inline fun BoxShadow(
    offsetX: Length,
    offsetY: Length,
    blurRadius: Length,
    color: Color,
): BoxShadow =
    unsafeCast("$offsetX $offsetY $blurRadius $color")

inline fun BoxShadow(
    offsetX: Length,
    offsetY: Length,
    blurRadius: Length,
    spreadRadius: Length,
    color: Color,
): BoxShadow =
    unsafeCast("$offsetX $offsetY $blurRadius $spreadRadius $color")

inline fun BoxShadow(
    inset: BoxShadowInset,
    offsetX: Length,
    offsetY: Length,
    color: Color,
): BoxShadow =
    unsafeCast("$inset $offsetX $offsetY $color")

inline fun BoxShadow(
    inset: BoxShadowInset,
    offsetX: Length,
    offsetY: Length,
    blurRadius: Length,
    color: Color,
): BoxShadow =
    unsafeCast("$inset $offsetX $offsetY $blurRadius $color")

inline fun BoxShadow(
    inset: BoxShadowInset,
    offsetX: Length,
    offsetY: Length,
    blurRadius: Length,
    spreadRadius: Length,
    color: Color,
): BoxShadow =
    unsafeCast("$inset $offsetX $offsetY $blurRadius $spreadRadius $color")
