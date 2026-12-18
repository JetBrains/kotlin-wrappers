// Automatically generated - do not modify!

package web.cssom

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface TextAutospace

inline val TextAutospace.Companion.ideographAlpha: TextAutospace
    get() = unsafeCast("ideograph-alpha")

inline val TextAutospace.Companion.ideographNumeric: TextAutospace
    get() = unsafeCast("ideograph-numeric")

inline val TextAutospace.Companion.insert: TextAutospace
    get() = unsafeCast("insert")

inline val TextAutospace.Companion.noAutospace: TextAutospace
    get() = unsafeCast("no-autospace")

inline val TextAutospace.Companion.punctuation: TextAutospace
    get() = unsafeCast("punctuation")

inline val TextAutospace.Companion.replace: TextAutospace
    get() = unsafeCast("replace")
