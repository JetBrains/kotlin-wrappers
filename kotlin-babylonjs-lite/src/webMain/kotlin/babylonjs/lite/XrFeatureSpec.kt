// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * An opt-in XR feature. Implementations are free functions returning this spec
 * (e.g. `pointerSelection(options)`), so importing one never drags in the others.
 */

external interface XrFeatureSpec {
    /** Native WebXR session feature descriptors this feature requires, requested as
     *  *optional* features so a session still starts when the device lacks them. */

    val sessionFeatures: (js.array.ReadonlyArray<JsString>)?

    /** Instantiate the feature against a fully-initialised session context. */

    fun create(ctx: XrSessionContext): XrFeatureHandle
}
