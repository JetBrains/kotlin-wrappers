// Automatically generated - do not modify!

package web.cssom

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface TimelineTriggerActivationRange

inline val TimelineTriggerActivationRange.Companion.contain: TimelineTriggerActivationRange
    get() = unsafeCast("contain")

inline val TimelineTriggerActivationRange.Companion.cover: TimelineTriggerActivationRange
    get() = unsafeCast("cover")

inline val TimelineTriggerActivationRange.Companion.entry: TimelineTriggerActivationRange
    get() = unsafeCast("entry")

inline val TimelineTriggerActivationRange.Companion.entryCrossing: TimelineTriggerActivationRange
    get() = unsafeCast("entry-crossing")

inline val TimelineTriggerActivationRange.Companion.exit: TimelineTriggerActivationRange
    get() = unsafeCast("exit")

inline val TimelineTriggerActivationRange.Companion.exitCrossing: TimelineTriggerActivationRange
    get() = unsafeCast("exit-crossing")
