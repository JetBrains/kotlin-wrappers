// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Per-execution-instance MUTABLE state — plain data. */

@JsPlainObject
external interface FgContext {
    /** Data transport slots: `${blockId}:${socket}` → last value the producer
     *  wrote. NOT a validity cache — producers recompute on every pull. */

    val connectionValues: js.objects.Record<JsString, JsAny /* number | boolean | string | Vec2 | Vec3 | Vec4 | Quat | Mat4 | FgInteger | FgMatrix2D | FgMatrix3D | Color3 | Color4 | null | undefined */>

    /** Per-block scratch: `${blockId}:${key}` → value (counters, async tokens,
     *  the data-pull resolving guard, last event payload). */

    val executionVariables: js.objects.Record<JsString, JsAny?>

    /** Live graph variable values (seeded from `FgGraph.variables`). */

    val userVariables: js.objects.Record<JsString, JsAny /* number | boolean | string | Vec2 | Vec3 | Vec4 | Quat | Mat4 | FgInteger | FgMatrix2D | FgMatrix3D | Color3 | Color4 | null | undefined */>

    /** Async task records, ticked each frame (deduped; carry cancel tokens). */

    val pending: js.array.ReadonlyArray<FgPendingTask>

    /** glTF graphs are right-handed; drives Z/handedness coercion on read. */

    val rightHanded: Boolean
}
