// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Per-graph RESOLVED capabilities, wired by the loader. Read-mostly. */

@JsPlainObject
external interface FgEnv {
    val graph: FgGraph

    /** Block defs resolved up-front (awaited dynamic imports), type → def. */

    val defs: js.objects.Record<JsString, FgBlockDef>

    /** Scene-object accessors resolved from JSON pointers, keyed by pointer id. */

    val accessors: js.objects.Record<JsString, FgAccessor>

    /** Resolve a JSON pointer whose effective path depends on live graph data. */

    val resolveAccessor: ((pointer: String) -> FgAccessor)?

    /** Animation handles by glTF animation index. */

    val animations: js.array.ReadonlyArray<AnimationGroup>

    /** Scene-owned capabilities blocks may invoke without a scene reference. */

    val caps: FgCapabilities

    /** Event bus the scene driver feeds (shared across graphs in a scene). */

    val events: FgEventBus
}
