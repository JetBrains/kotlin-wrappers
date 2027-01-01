package web.url

import js.array.toJsArray
import js.array.tupleOf

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/URLSearchParams/URLSearchParams)
 */
fun URLSearchParams(
    vararg pairs: Pair<String, String>,
): URLSearchParams =
    URLSearchParams(
        pairs.map { [key, value] -> tupleOf(key.toJsString(), value.toJsString()) }.toJsArray(),
    )
