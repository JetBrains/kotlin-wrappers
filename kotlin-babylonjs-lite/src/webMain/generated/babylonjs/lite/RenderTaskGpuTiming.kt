// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** GPU time measured for one frame-graph task in one rendered frame. */

@JsPlainObject
external interface RenderTaskGpuTiming {
    /** Execution-order index within `tasks` or `scopes`, counted separately. Useful when names repeat. */

    val index: Double

    /** The task's existing frame-graph label (`Task.name`, e.g. `"shadow"`, `"scene"`, `"post-process"`). */

    val name: String

    /** GPU duration for this task in milliseconds. Task intervals can overlap and are not additive. */

    val durationMs: Double
}
