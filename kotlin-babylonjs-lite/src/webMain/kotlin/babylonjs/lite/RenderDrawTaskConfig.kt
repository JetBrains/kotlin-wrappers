// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Configuration for {@link createRenderDrawTask}. */

@JsPlainObject
external interface RenderDrawTaskConfig {
    val name: String?

    /** Borrowed target: the task never disposes it. Swap it per frame with {@link setRenderDrawTaskTarget}. */

    val target: RenderTarget

    /** Clear the target before drawing (`true`) or draw over its contents (`false`, the default). */

    val clear: Boolean?
    val clearColor: (web.gpu.GPUColorDict)?
}
