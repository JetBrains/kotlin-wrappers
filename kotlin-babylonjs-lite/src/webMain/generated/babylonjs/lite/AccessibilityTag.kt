// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Declarative descriptions, roles, and ARIA attributes for a scene object. */

@JsPlainObject
external interface AccessibilityTag {
    var name: String?
    var description: String?
    var role: String?

    /** Remove the object and its descendants from the accessible representation. */

    var hidden: Boolean?

    /** Report that the object and its descendants are unavailable. */

    var disabled: Boolean?
    var aria: (js.objects.Record<JsString /* aria-${string} */, JsAny /* string | number | boolean | null | undefined */>)?
}
