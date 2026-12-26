// Automatically generated - do not modify!

package babylonjs.lite

import kotlinx.js.JsPlainObject

@JsPlainObject
external interface LoadEnvironment {
    val groundTextureUrl: String?
    val skipSkybox: Boolean?
    val skipGround: Boolean?

    /**
     * URL for the skybox texture. Extension determines loading strategy:
     * - `.dds`: loads a DDS cube skybox (e.g. BJS CDN backgroundSkybox.dds). Tree-shaken when unused.
     * - `.env`: reuses the already-loaded specular cubemap as an HDR skybox (like BJS `createDefaultSkybox`).
     * Omit for the default flat-color background. Use `skipSkybox` to disable skybox entirely.
     */

    val skyboxUrl: String?

    /** Skybox size matching BJS createDefaultEnvironment skyboxSize option (default 20). */

    val skyboxSize: Double?

    /** Override the bundled pre-baked BRDF lookup PNG. */

    val brdfUrl: String?
}
