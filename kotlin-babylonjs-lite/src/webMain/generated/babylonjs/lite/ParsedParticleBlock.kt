// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** A parsed graph block. The raw `serialized` object carries block-specific fields. */

@JsPlainObject
external interface ParsedParticleBlock {
    val id: Double

    /** Class name with the `BABYLON.` prefix stripped (e.g. `SystemBlock`). */

    val className: String
    val name: String
    val inputs: js.array.ReadonlyArray<ParsedParticleInput>

    /** Raw serialized block, for block-specific fields (value, type, url, operation, lockMode, capacity, …). */

    val serialized: js.objects.Record<JsString, JsAny?>
}
