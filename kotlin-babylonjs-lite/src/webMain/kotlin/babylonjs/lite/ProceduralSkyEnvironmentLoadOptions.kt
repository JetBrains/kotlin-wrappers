// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Initial procedural-sky parameters plus a BRDF lookup texture override. */

@JsPlainObject
external interface ProceduralSkyEnvironmentLoadOptions : ProceduralSkyEnvironmentOptions {
    /** URL of the BRDF lookup texture used by PBR environment lighting, overriding the bundled pre-baked PNG. */

    val brdfUrl: String
}
