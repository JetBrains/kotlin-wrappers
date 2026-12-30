// Automatically generated - do not modify!

package web.fonts

import js.array.ReadonlyArray
import js.promise.await

/**
 * The **`load()`** method of the FontFaceSet forces all the fonts given in parameters to be loaded.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/FontFaceSet/load)
 */
suspend inline fun FontFaceSet.load(
    font: String,
): ReadonlyArray<FontFace> {
    return loadAsync(
        font = font,
    ).await()
}

/**
 * The **`load()`** method of the FontFaceSet forces all the fonts given in parameters to be loaded.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/FontFaceSet/load)
 */
suspend inline fun FontFaceSet.load(
    font: String,
    text: String,
): ReadonlyArray<FontFace> {
    return loadAsync(
        font = font,
        text = text,
    ).await()
}
