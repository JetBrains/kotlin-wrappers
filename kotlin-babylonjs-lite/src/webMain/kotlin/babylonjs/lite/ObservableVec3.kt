// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

open external class ObservableVec3 {
    constructor(x: Double, y: Double, z: Double, onDirty: () -> Unit)

    var x: Double
    var y: Double
    var z: Double

    /** Bulk set — one dirty notification instead of three. */

    fun `set`(x: Double, y: Double, z: Double)

    /** Copy values from another vector. */

    fun copyFrom(v: Vec3)

    /** Copy into a Float32Array at offset. */

    fun toArray(`out`: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>, offset: Double? = definedExternally)
}
