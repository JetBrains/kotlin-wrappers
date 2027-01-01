package web.http

import js.array.toJsArray
import js.array.tupleOf

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/Headers/Headers)
 */
fun Headers(
    vararg pairs: Pair<String, String>,
): Headers =
    Headers(
        pairs.map { [key, value] -> tupleOf(key.toJsString(), value.toJsString()) }.toJsArray(),
    )
