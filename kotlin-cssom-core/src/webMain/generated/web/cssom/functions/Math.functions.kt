// Automatically generated - do not modify!

package web.cssom.functions

import js.reflect.unsafeCast
import web.cssom.Length

inline fun clamp(
    min: Length,
    value: Length,
    max: Length,
): Length =
    unsafeCast("clamp($min,$value,$max)")

inline fun max(
    vararg values: Length,
): Length =
    unsafeCast("max(${values.joinToString(",")})")

inline fun min(
    vararg values: Length,
): Length =
    unsafeCast("min(${values.joinToString(",")})")
