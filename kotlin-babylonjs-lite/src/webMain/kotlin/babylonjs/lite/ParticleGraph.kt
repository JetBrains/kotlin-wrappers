// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** A parsed node-particle graph. */

@JsPlainObject
external interface ParticleGraph {
    val blocks: js.collections.ReadonlyMap<JsNumber, ParsedParticleBlock>

    /** Ids of the `SystemBlock` roots — one runtime system is built per root. */

    val systemBlockIds: js.array.ReadonlyArray<JsNumber>
}
