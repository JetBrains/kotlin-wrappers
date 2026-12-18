// Automatically generated - do not modify!

package web.cssom

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface TextJustify

inline val TextJustify.Companion.distribute: TextJustify
    get() = unsafeCast("distribute")

inline val TextJustify.Companion.interCharacter: TextJustify
    get() = unsafeCast("inter-character")

inline val TextJustify.Companion.interWord: TextJustify
    get() = unsafeCast("inter-word")
