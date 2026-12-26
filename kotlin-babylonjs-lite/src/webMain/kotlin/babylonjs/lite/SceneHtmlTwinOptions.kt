// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for mounting a scene's HTML representation. */

@JsPlainObject
external interface SceneHtmlTwinOptions : SceneAccessibilityOptions {
    /** Host for the generated region. Defaults to the DOM canvas's parent element. */

    var parent: (web.html.HTMLElement)?

    /** Accessible name of the generated region. */

    var label: String?
}
