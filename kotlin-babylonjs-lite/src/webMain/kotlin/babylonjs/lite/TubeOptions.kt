// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Options for `createTubeData`: a circular cross-section swept along a path. */

external interface TubeOptions {
    var path: js.array.ReadonlyArray<Vec3>
    var radius: Double?
    var tessellation: Double?

    /** Per-point radius override; receives the point index and its distance along the path. */

    var radiusFunction: ((i: Double, distance: Double) -> Double)?
    var cap: Double?
    var arc: Double?
}
