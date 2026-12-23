// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Bidirectional Euler XYZ view over a quaternion.
 *  Reads decompose the current quaternion on the fly; writes convert Euler→quat atomically. */

external interface EulerProxy {
    var x: Double
    var y: Double
    var z: Double
    fun `set`(x: Double, y: Double, z: Double)
}
