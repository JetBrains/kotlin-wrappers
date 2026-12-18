// Automatically generated - do not modify!

package web.cssom

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface SpeakAs

inline val SpeakAs.Companion.digits: SpeakAs
    get() = unsafeCast("digits")

inline val SpeakAs.Companion.literalPunctuation: SpeakAs
    get() = unsafeCast("literal-punctuation")

inline val SpeakAs.Companion.noPunctuation: SpeakAs
    get() = unsafeCast("no-punctuation")

inline val SpeakAs.Companion.spellOut: SpeakAs
    get() = unsafeCast("spell-out")
