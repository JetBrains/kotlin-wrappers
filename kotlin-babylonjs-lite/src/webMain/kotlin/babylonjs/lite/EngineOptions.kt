// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/**
 * Options for `createEngine`. Per-surface options for the primary surface (the canvas
 * passed to `createEngine`) come from {@link SurfaceOptions} and are passed alongside
 * the engine options as a single union: `createEngine(canvas, opts: EngineOptions & SurfaceOptions)`.
 */

@JsPlainObject
external interface EngineOptions : SurfaceOptions {
    /** Use {@link EngineDeviceOptions} when supplying a previously created device. */

    var device: JsAny?

    /**
     * Extra WebGPU device limits to request when calling `adapter.requestDevice()`.
     * Use to raise per-device caps such as `maxColorAttachmentBytesPerSample` (default 32),
     * which is required when rendering into many MRT attachments. Caller is responsible for
     * staying within the adapter's reported limits.
     */

    var requiredLimits: (js.objects.Record<JsString, JsNumber>)?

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
