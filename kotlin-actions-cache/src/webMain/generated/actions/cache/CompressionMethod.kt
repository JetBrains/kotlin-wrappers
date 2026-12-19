// Automatically generated - do not modify!

package actions.cache

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface CompressionMethod

inline val CompressionMethod.Companion.Gzip: CompressionMethod
    get() = unsafeCast("gzip")

inline val CompressionMethod.Companion.ZstdWithoutLong: CompressionMethod
    get() = unsafeCast("zstd-without-long")

inline val CompressionMethod.Companion.Zstd: CompressionMethod
    get() = unsafeCast("zstd")
