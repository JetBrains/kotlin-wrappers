// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * A 4-component quaternion whose `x`/`y`/`z`/`w` setters fire an `onDirty` callback
 * when a component actually changes, letting the hierarchy system detect rotation updates.
 */

open external class ObservableQuat {
    constructor(x: Double, y: Double, z: Double, w: Double, onDirty: () -> Unit)

    /** Monotonic change counter — incremented whenever any component changes. */

    var version: Double
    var x: Double
    var y: Double
    var z: Double
    var w: Double

    /** Bulk set — one dirty notification instead of four. */

    fun `set`(x: Double, y: Double, z: Double, w: Double)

    /** Copy values from another quaternion. */

    fun copyFrom(q: Quat)

    /** Copy into a Float32Array at offset. */

    fun toArray(`out`: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>, offset: Double? = definedExternally)
}
