// Automatically generated - do not modify!

package web.cssom

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface TextSpacingTrim

inline val TextSpacingTrim.Companion.spaceAll: TextSpacingTrim
    get() = unsafeCast("space-all")

inline val TextSpacingTrim.Companion.spaceFirst: TextSpacingTrim
    get() = unsafeCast("space-first")

inline val TextSpacingTrim.Companion.trimStart: TextSpacingTrim
    get() = unsafeCast("trim-start")
