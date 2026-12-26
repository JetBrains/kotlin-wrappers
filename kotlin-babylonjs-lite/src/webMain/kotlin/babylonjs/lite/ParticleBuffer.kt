// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Pure-state Struct-of-Arrays particle store. Behaviour is provided by the standalone functions below. */

@JsPlainObject
external interface ParticleBuffer {
    /** Maximum simultaneously-alive particles; every column is sized to this. */

    val capacity: Double

    /** Number of live particles. Live slots are `[0, alive)`. */

    var alive: Double

    /** World-space position. */

    val posX: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>
    val posY: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>
    val posZ: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>

    /** Movement direction (advances position each step). */

    val dirX: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>
    val dirY: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>
    val dirZ: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>

    /**
     * Seconds since birth. Float64: age accumulates every step and drives the integer sprite cell index and
     * the exact death step, so it is kept at oracle precision (float32 accumulation drifts a cell at
     * boundaries).
     */

    val age: js.typedarrays.Float64Array<js.buffer.ArrayBuffer>

    /** Total lifespan in seconds. Float64 to match `age` for exact lifecycle/cell-index parity. */

    val lifeTime: js.typedarrays.Float64Array<js.buffer.ArrayBuffer>

    /** Unique id assigned at spawn (stable ordering / keys). */

    val id: js.typedarrays.Uint32Array<js.buffer.ArrayBuffer>

    /** Standard NPE render and lifecycle state. */

    val size: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>
    val angle: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>
    val scaleX: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>
    val scaleY: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>
    val colorR: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>
    val colorG: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>
    val colorB: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>
    val colorA: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>
    val colorStepR: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>
    val colorStepG: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>
    val colorStepB: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>
    val colorStepA: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>
}
