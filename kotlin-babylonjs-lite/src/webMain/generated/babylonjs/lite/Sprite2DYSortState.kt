// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Pure CPU state for an enabled Sprite2D Y-sort layer. */

@JsPlainObject
external interface Sprite2DYSortState {
    /** Layer whose GPU representation is Y-sorted. */

    val layer: Sprite2DLayer

    /** Bias assigned to existing and newly inserted sprites by default. */

    val defaultBias: Double

    /** Whether this state is currently installed on its layer. */

    val enabled: Boolean
}
