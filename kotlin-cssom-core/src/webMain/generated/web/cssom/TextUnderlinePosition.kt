// Automatically generated - do not modify!

package web.cssom

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface TextUnderlinePosition

inline val TextUnderlinePosition.Companion.fromFont: TextUnderlinePosition
    get() = unsafeCast("from-font")

inline val TextUnderlinePosition.Companion.left: TextUnderlinePosition
    get() = unsafeCast("left")

inline val TextUnderlinePosition.Companion.right: TextUnderlinePosition
    get() = unsafeCast("right")

inline val TextUnderlinePosition.Companion.under: TextUnderlinePosition
    get() = unsafeCast("under")
