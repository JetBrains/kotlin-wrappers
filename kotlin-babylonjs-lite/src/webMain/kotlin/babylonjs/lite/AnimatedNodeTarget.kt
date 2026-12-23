// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Minimal structural view of a scene node's animatable transform. Lets the
 *  animation controller apply plain glTF node-TRS channels (translation/rotation/
 *  scale) to scene nodes without importing the scene layer. `SceneNode` is
 *  structurally compatible with this interface. */

external interface AnimatedNodeTarget {
    val position: AnimatedNodeTarget_1
    val rotationQuaternion: AnimatedNodeTarget_2
    val scaling: AnimatedNodeTarget_3
}
