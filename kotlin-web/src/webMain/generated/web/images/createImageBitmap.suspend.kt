// Automatically generated - do not modify!

package web.images

import js.promise.await

suspend inline fun createImageBitmap(
    image: ImageBitmapSource,
): ImageBitmap {
    return createImageBitmapAsync(
        image = image,
    ).await()
}

suspend inline fun createImageBitmap(
    image: ImageBitmapSource,
    options: ImageBitmapOptions?,
): ImageBitmap {
    return createImageBitmapAsync(
        image = image,
        options = options,
    ).await()
}
