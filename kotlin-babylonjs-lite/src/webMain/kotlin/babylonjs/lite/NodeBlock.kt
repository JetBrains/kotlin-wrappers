// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Parsed block in the graph. */

@JsPlainObject
external interface NodeBlock {
    val id: Double

    /** BJS class name (e.g. "InputBlock", "TransformBlock", "FragmentOutputBlock"). */

    val className: String

    /** Author-provided block name. */

    val name: String

    /** Inputs by name. */

    val inputs: js.collections.ReadonlyMap<JsString, NodeConnection>

    /** Output names (type is resolved by the emitter). */

    val outputs: js.collections.ReadonlySet<JsString>

    /** Original serialized JSON for emitters that need extra fields (mode, value, etc.). */

    val serialized: js.objects.Record<JsString, JsAny?>
}
