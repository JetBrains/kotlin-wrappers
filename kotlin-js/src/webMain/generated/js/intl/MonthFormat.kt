// Automatically generated - do not modify!

package js.intl

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface MonthFormat

inline val MonthFormat.Companion.numeric: MonthFormat
    get() = unsafeCast("numeric")

inline val MonthFormat.Companion.`2-digit`: MonthFormat
    get() = unsafeCast("2-digit")

inline val MonthFormat.Companion.long: MonthFormat
    get() = unsafeCast("long")

inline val MonthFormat.Companion.short: MonthFormat
    get() = unsafeCast("short")

inline val MonthFormat.Companion.narrow: MonthFormat
    get() = unsafeCast("narrow")
