// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** One node in a graph spec. `id` must be unique within the graph. */

@JsPlainObject
external interface FgNodeSpec {
    val id: String

    /** `FgBlockType` value or a `"module/Name"` custom identifier. */

    val type: String

    /** Block configuration passed to `def.build(config)`. */

    val config: (js.objects.Record<JsString, JsAny?>)?

    /** Signal OUTPUT socket name → wired targets (consumer id + input signal). */

    val signalTargets: (js.objects.Record<JsString, js.array.ReadonlyArray<FgNodeSpec_17>>)?

    /** Data INPUT socket name → wired source (producer id + output socket). */

    val dataSources: (js.objects.Record<JsString, FgNodeSpec_18>)?

    /** Data INPUT socket name → literal fallback used when the input is unwired. */

    val dataDefaults: (js.objects.Record<JsString, JsAny /* number | boolean | string | Vec2 | Vec3 | Vec4 | Quat | Mat4 | FgInteger | FgMatrix2D | FgMatrix3D | Color3 | Color4 | null | undefined */>)?
}
