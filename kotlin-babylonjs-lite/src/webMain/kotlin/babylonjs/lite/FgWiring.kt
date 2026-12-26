// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Pre-resolved inputs to `createFgEnv`. Everything scene-dependent is wired
 *  here by the loader; the runtime only resolves block defs from these + the
 *  registry. */

@JsPlainObject
external interface FgWiring {
    var accessors: (js.objects.Record<JsString, FgAccessor>)?
    var resolveAccessor: ((pointer: String) -> FgAccessor)?
    var animations: (js.array.ReadonlyArray<AnimationGroup>)?
    var caps: FgCapabilities?

    /** Shared scene/coordinator bus. A fresh one is created if omitted. */

    var events: FgEventBus?

    /** Pre-supplied defs by type — bypasses the dynamic-import registry. Used by
     *  tests (hand-built defs) and to override/extend the registry. */

    var defs: (js.objects.Record<JsString, FgBlockDef>)?
}
