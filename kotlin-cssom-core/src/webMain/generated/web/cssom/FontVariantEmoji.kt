// Automatically generated - do not modify!

package web.cssom

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface FontVariantEmoji

inline val FontVariantEmoji.Companion.emoji: FontVariantEmoji
    get() = unsafeCast("emoji")

inline val FontVariantEmoji.Companion.text: FontVariantEmoji
    get() = unsafeCast("text")

inline val FontVariantEmoji.Companion.unicode: FontVariantEmoji
    get() = unsafeCast("unicode")
