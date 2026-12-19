package ajv

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface OptionsTimestamp

inline val OptionsTimestamp.Companion.string: OptionsTimestamp
    get() = unsafeCast("string")


inline val OptionsTimestamp.Companion.date: OptionsTimestamp
    get() = unsafeCast("date")
