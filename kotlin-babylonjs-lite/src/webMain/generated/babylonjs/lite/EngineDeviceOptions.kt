// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Engine/surface settings for a device from createDevice; acquisition settings belong to createDevice. */

@JsPlainObject
external interface EngineDeviceOptions {
    var device: DeviceContext
    var requiredLimits: JsAny?
    var requiredFeatures: JsAny?

    /**
     * Enable Float64 intermediate precision for world matrix computations. Defaults to false.
     */

    var useHighPrecisionMatrix: Boolean?

    /**
     * Enable floating-origin (Large World Rendering) for every scene on this engine.
     * Requires `useHighPrecisionMatrix: true` — throws synchronously if set without it.
     * Defaults to false.
     *
     * When true, `createEngine` dynamically imports the LWR runtime
     * (`large-world/floating-origin.js`) so engines without LWR never pull the
     * module into their bundle (tree-shaken via the dynamic-import gate, same
     * pattern as the F64 storage module).
     */

    var useFloatingOrigin: Boolean?
}
