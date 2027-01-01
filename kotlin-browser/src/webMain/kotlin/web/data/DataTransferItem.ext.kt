package web.data

import kotlin.coroutines.resume
import kotlin.coroutines.suspendCoroutine

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/DataTransferItem/getAsString)
 */
suspend fun DataTransferItem.getAsString(): String =
    suspendCoroutine { continuation ->
        getAsStringWithCallback(continuation::resume)
    }
