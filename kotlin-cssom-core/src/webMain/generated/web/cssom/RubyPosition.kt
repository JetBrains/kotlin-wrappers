// Automatically generated - do not modify!

package web.cssom

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface RubyPosition

inline val RubyPosition.Companion.alternate: RubyPosition
    get() = unsafeCast("alternate")

inline val RubyPosition.Companion.interCharacter: RubyPosition
    get() = unsafeCast("inter-character")

inline val RubyPosition.Companion.over: RubyPosition
    get() = unsafeCast("over")

inline val RubyPosition.Companion.under: RubyPosition
    get() = unsafeCast("under")
