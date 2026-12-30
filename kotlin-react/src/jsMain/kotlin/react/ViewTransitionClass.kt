package react

import js.objects.recordOf
import js.reflect.unsafeCast
import js.union.JsUnion
import web.cssom.ClassName

// type ViewTransitionClassPerType = Record<"default" | (string & {}), "none" | "auto" | (string & {})>;
// type ViewTransitionClass = ViewTransitionClassPerType | ViewTransitionClassPerType[string];

@JsUnion
sealed /* union */
external interface ViewTransitionClass

inline val ViewTransitionClass.Companion.auto: ViewTransitionClass
    get() = unsafeCast("auto")

inline val ViewTransitionClass.Companion.none: ViewTransitionClass
    get() = unsafeCast("none")

inline fun ViewTransitionClass(
    value: ClassName,
): ViewTransitionClass =
    unsafeCast(value)

// TODO: add "default" support
inline fun ViewTransitionClass(
    vararg values: Pair<ViewTransitionType, ClassName>,
): ViewTransitionClass =
    unsafeCast(recordOf(pairs = values))
