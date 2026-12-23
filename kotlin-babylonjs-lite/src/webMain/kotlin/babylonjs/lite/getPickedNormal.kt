// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Get the interpolated normal at the picked point.
 * Requires detailed picking (`faceId >= 0`) and mesh._cpuNormals.
 * @param useWorldCoordinates - if true, transform normal by world matrix (default: false)
 */

external fun getPickedNormal(
    info: PickingInfo,
    useWorldCoordinates: Boolean? = definedExternally,
): js.array.Tuple3<JsNumber, JsNumber, JsNumber>
