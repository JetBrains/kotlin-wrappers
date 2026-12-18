// Automatically generated - do not modify!

package web.cssom

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface UnicodeBidi

inline val UnicodeBidi.Companion.bidiOverride: UnicodeBidi
    get() = unsafeCast("bidi-override")

inline val UnicodeBidi.Companion.embed: UnicodeBidi
    get() = unsafeCast("embed")

inline val UnicodeBidi.Companion.isolate: UnicodeBidi
    get() = unsafeCast("isolate")

inline val UnicodeBidi.Companion.isolateOverride: UnicodeBidi
    get() = unsafeCast("isolate-override")

inline val UnicodeBidi.Companion.plaintext: UnicodeBidi
    get() = unsafeCast("plaintext")
