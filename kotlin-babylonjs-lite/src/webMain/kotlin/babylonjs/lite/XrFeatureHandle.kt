// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * A live feature instance bound to an active session. Returned by
 * {@link XrFeatureSpec.create}; the session owns its lifecycle.
 */

external interface XrFeatureHandle {
    /** Called once per `XRFrame`, after input poses are refreshed and the session's
     *  `onFrame` callback, before the eyes are rendered. Optional for passive features. */

    fun update(frame: web.xr.XRFrame, time: Double)

    /** Release any scene/GPU resources. Called when the session ends. */

    fun dispose()
}
