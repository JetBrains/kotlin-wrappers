// Automatically generated - do not modify!

package actions.cache

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface CacheFilename

inline val CacheFilename.Companion.Gzip: CacheFilename
    get() = unsafeCast("cache.tgz")

inline val CacheFilename.Companion.Zstd: CacheFilename
    get() = unsafeCast("cache.tzst")
