package prantlf.jsonlint

import js.reflect.unsafeCast
import js.union.JsUnion

/**
 * JSON parsing modes, which are a shortcut for setting multiple parsing options.
 */
@JsUnion
sealed /* union */
external interface ParseMode

inline val ParseMode.Companion.json: ParseMode
    get() = unsafeCast("json")

inline val ParseMode.Companion.cjson: ParseMode
    get() = unsafeCast("cjson")

inline val ParseMode.Companion.json5: ParseMode
    get() = unsafeCast("json5")
