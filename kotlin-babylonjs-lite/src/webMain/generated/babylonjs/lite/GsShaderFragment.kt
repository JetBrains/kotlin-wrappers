// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Data-only descriptor of a GS shader plugin. Lite equivalent of a BJS
 *  `MaterialPluginBase`: snippets get spliced into named GS shader slots. */

@JsPlainObject
external interface GsShaderFragment {
    val id: String
    val fragmentSlots: (js.objects.Record<GsFragmentSlot, JsString>)?
    val helperFunctions: String?
}
