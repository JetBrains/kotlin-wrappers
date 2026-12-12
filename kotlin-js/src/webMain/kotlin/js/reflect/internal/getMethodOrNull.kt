package js.reflect.internal

import js.objects.PropertyKey
import js.reflect.Reflect

private external interface FunctionWithoutContext<R : JsAny?> {
    fun bind(thisArg: JsAny): () -> R
}

internal fun <R : JsAny?> JsAny.getMethodOrNull(
    propertyKey: PropertyKey,
): (() -> R)? {
    val function = Reflect.get(this, propertyKey)
        ?: return null

    return function
        .unsafeCast<FunctionWithoutContext<R>>()
        .bind(this)
}
