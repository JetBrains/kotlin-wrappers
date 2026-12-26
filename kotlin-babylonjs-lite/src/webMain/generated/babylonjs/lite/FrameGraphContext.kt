// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** A scene-less rendering context driven directly by a FrameGraph. */

@JsPlainObject
external interface FrameGraphContext : RenderingContext_2 {
    val name: String

    /** Surface this context renders into. */

    val surface: SurfaceContext
    val frameGraph: FrameGraph
}
