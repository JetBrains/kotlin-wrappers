// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Force the container's GPU light state to re-upload next frame. Call after mutating a light's
 *  position / direction / range / intensity / diffuse / angle in place, since
 *  those edits don't bump the container version on their own. */

external fun markClusteredLightContainerDirty(container: ClusteredLightContainer)
