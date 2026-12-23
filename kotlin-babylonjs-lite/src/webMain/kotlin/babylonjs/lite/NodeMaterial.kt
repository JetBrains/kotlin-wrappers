// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** A compiled Node Material (Babylon NME graph). Exposes an `inputs` map of
 *  named handles for live uniform/texture updates, and dispatches rendering
 *  through the inherited `_buildGroup` hook. */

external interface NodeMaterial : Material {
    val inputs: js.objects.Record<JsString, NodeInputHandle>
}
