// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Dispatch a custom event into every graph attached to `scene` (delivered to
 *  matching `ReceiveCustomEvent` blocks on the shared scene bus). */

external fun dispatchFlowGraphEvent(
    scene: SceneContext,
    eventId: String,
    values: (js.objects.Record<JsString, JsAny /* number | boolean | string | Vec2 | Vec3 | Vec4 | Quat | Mat4 | FgInteger | FgMatrix2D | FgMatrix3D | Color3 | Color4 | null | undefined */>)? = definedExternally,
)
