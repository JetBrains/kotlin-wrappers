// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** A parsed connection on a block input. `targetBlockId === null` means the input is unconnected. */

@JsPlainObject
external interface ParsedParticleInput {
    val name: String
    val targetBlockId: Double?
    val targetConnectionName: String?

    /** Literal value serialized on the input itself (used when unconnected), if any. */

    val value: JsAny?

    /** Type tag for {@link value} (e.g. `number`, `BABYLON.Vector3`, `BABYLON.Color4`). */

    val valueType: String?
}
