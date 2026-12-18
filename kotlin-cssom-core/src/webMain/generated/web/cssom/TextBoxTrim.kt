// Automatically generated - do not modify!

package web.cssom

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface TextBoxTrim

inline val TextBoxTrim.Companion.trimBoth: TextBoxTrim
    get() = unsafeCast("trim-both")

inline val TextBoxTrim.Companion.trimEnd: TextBoxTrim
    get() = unsafeCast("trim-end")

inline val TextBoxTrim.Companion.trimStart: TextBoxTrim
    get() = unsafeCast("trim-start")
