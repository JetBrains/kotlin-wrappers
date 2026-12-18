// Automatically generated - do not modify!

package web.cssom

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface TimelineTriggerActiveRange

inline val TimelineTriggerActiveRange.Companion.contain: TimelineTriggerActiveRange
    get() = unsafeCast("contain")

inline val TimelineTriggerActiveRange.Companion.cover: TimelineTriggerActiveRange
    get() = unsafeCast("cover")

inline val TimelineTriggerActiveRange.Companion.entry: TimelineTriggerActiveRange
    get() = unsafeCast("entry")

inline val TimelineTriggerActiveRange.Companion.entryCrossing: TimelineTriggerActiveRange
    get() = unsafeCast("entry-crossing")

inline val TimelineTriggerActiveRange.Companion.exit: TimelineTriggerActiveRange
    get() = unsafeCast("exit")

inline val TimelineTriggerActiveRange.Companion.exitCrossing: TimelineTriggerActiveRange
    get() = unsafeCast("exit-crossing")
