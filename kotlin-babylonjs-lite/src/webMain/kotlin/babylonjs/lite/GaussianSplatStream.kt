// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

external interface GaussianSplatStream : SceneNode {
    val stats: GaussianSplatStreamStats
    val firstFrameReady: js.promise.Promise<js.void.Void>
    val boundMin: js.array.Tuple3<JsNumber, JsNumber, JsNumber>
    val boundMax: js.array.Tuple3<JsNumber, JsNumber, JsNumber>
    var maxSplats: Double
    var screenError: Double
}
