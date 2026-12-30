// Automatically generated - do not modify!

package web.cache

import js.array.ReadonlyArray
import js.promise.await
import web.http.Request
import web.http.Response
import web.url.URL

/**
 * The **`delete()`** method of the CacheStorage interface finds the Cache object matching the cacheName, and if found, deletes the Cache object and returns a Promise that resolves to true. If no Cache object is found, it resolves to false.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/CacheStorage/delete)
 */
suspend inline fun CacheStorage.delete(cacheName: String): Boolean {
    return deleteAsync(
        cacheName = cacheName,
    ).await().toBoolean()
}

/**
 * The **`has()`** method of the CacheStorage interface returns a Promise that resolves to true if a Cache object matches the cacheName.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/CacheStorage/has)
 */
suspend inline fun CacheStorage.has(cacheName: String): Boolean {
    return hasAsync(
        cacheName = cacheName,
    ).await().toBoolean()
}

/**
 * The **`keys()`** method of the CacheStorage interface returns a Promise that will resolve with an array containing strings corresponding to all of the named Cache objects tracked by the CacheStorage object in the order they were created. Use this method to iterate over a list of all Cache objects.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/CacheStorage/keys)
 */
suspend inline fun CacheStorage.keys(): ReadonlyArray<JsString> {
    return keysAsync().await()
}

/**
 * The **`match()`** method of the CacheStorage interface checks if a given Request or URL string is a key for a stored Response. This method returns a Promise for a Response, or a Promise which resolves to undefined if no match is found.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/CacheStorage/match)
 */
suspend inline fun CacheStorage.match(
    url: String,
): Response? {
    return matchAsync(
        url = url,
    ).await()
}

/**
 * The **`match()`** method of the CacheStorage interface checks if a given Request or URL string is a key for a stored Response. This method returns a Promise for a Response, or a Promise which resolves to undefined if no match is found.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/CacheStorage/match)
 */
suspend inline fun CacheStorage.match(
    url: String,
    options: MultiCacheQueryOptions,
): Response? {
    return matchAsync(
        url = url,
        options = options,
    ).await()
}

/**
 * The **`match()`** method of the CacheStorage interface checks if a given Request or URL string is a key for a stored Response. This method returns a Promise for a Response, or a Promise which resolves to undefined if no match is found.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/CacheStorage/match)
 */
suspend inline fun CacheStorage.match(
    url: URL,
): Response? {
    return matchAsync(
        url = url,
    ).await()
}

/**
 * The **`match()`** method of the CacheStorage interface checks if a given Request or URL string is a key for a stored Response. This method returns a Promise for a Response, or a Promise which resolves to undefined if no match is found.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/CacheStorage/match)
 */
suspend inline fun CacheStorage.match(
    url: URL,
    options: MultiCacheQueryOptions,
): Response? {
    return matchAsync(
        url = url,
        options = options,
    ).await()
}

/**
 * The **`match()`** method of the CacheStorage interface checks if a given Request or URL string is a key for a stored Response. This method returns a Promise for a Response, or a Promise which resolves to undefined if no match is found.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/CacheStorage/match)
 */
suspend inline fun CacheStorage.match(
    request: Request,
): Response? {
    return matchAsync(
        request = request,
    ).await()
}

/**
 * The **`match()`** method of the CacheStorage interface checks if a given Request or URL string is a key for a stored Response. This method returns a Promise for a Response, or a Promise which resolves to undefined if no match is found.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/CacheStorage/match)
 */
suspend inline fun CacheStorage.match(
    request: Request,
    options: MultiCacheQueryOptions,
): Response? {
    return matchAsync(
        request = request,
        options = options,
    ).await()
}

/**
 * The **`open()`** method of the CacheStorage interface returns a Promise that resolves to the Cache object matching the cacheName.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/CacheStorage/open)
 */
suspend inline fun CacheStorage.open(cacheName: String): Cache {
    return openAsync(
        cacheName = cacheName,
    ).await()
}
