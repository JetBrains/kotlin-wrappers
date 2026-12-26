// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Result of a GPU pick operation. */

@JsPlainObject
external interface PickingInfo {
    var hit: Boolean
    var distance: Double
    var pickedPoint: (js.array.Tuple3<JsNumber, JsNumber, JsNumber>)?
    var pickedNormal: (js.array.Tuple3<JsNumber, JsNumber, JsNumber>)?
    var pickedNormalWorld: (js.array.Tuple3<JsNumber, JsNumber, JsNumber>)?
    var pickedFaceNormal: (js.array.Tuple3<JsNumber, JsNumber, JsNumber>)?
    var pickedFaceNormalWorld: (js.array.Tuple3<JsNumber, JsNumber, JsNumber>)?

    /** The picked mesh.  May be a regular Lite `Mesh` or a `GaussianSplattingMesh`
     *  (when GS picking via the gs-picking-pipeline ports the BJS
     *  `GaussianSplattingGpuPickingMaterialPlugin`). */

    var pickedMesh: (JsAny /* Mesh | GaussianSplattingMesh */)?

    /** Exact winning GPU primitive index within `pickedMesh`'s indexed draw. */

    var faceId: Double
    var bu: Double
    var bv: Double
    var subMeshId: Double
    var thinInstanceIndex: Double
    var ray: Ray?
}
