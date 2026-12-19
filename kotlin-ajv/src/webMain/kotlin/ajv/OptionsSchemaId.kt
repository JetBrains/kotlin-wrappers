package ajv

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface OptionsSchemaId

inline val OptionsSchemaId.Companion.id: OptionsSchemaId
    get() = unsafeCast("id")


inline val OptionsSchemaId.Companion.`$id`: OptionsSchemaId
    get() = unsafeCast("\$id")
