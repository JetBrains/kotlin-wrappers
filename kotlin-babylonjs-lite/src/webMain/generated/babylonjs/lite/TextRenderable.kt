// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Scene renderable that draws a `TextData` block with mesh-like transform controls. */

external interface TextRenderable : Renderable {
    val position: ObservableVec3
    val rotation: EulerProxy
    val rotationQuaternion: ObservableQuat
    val scaling: ObservableVec3

    /** Whole-block opacity in [0,1]. Color is supplied per-glyph by the `TextData` descriptor. */

    var opacity: Double
    var ignoreDepth: Boolean
}
