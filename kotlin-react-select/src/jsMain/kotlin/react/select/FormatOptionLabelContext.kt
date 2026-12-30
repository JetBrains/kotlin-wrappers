package react.select

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface FormatOptionLabelContext

inline val FormatOptionLabelContext.Companion.menu: FormatOptionLabelContext
    get() = unsafeCast("menu")

inline val FormatOptionLabelContext.Companion.value: FormatOptionLabelContext
    get() = unsafeCast("value")
