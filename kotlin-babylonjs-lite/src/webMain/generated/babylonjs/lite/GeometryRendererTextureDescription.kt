// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** One MRT color attachment requested by the user. */

@JsPlainObject
external interface GeometryRendererTextureDescription {
    /** Which geometry value to write. */

    val type: GeometryTextureType

    /** Per-attachment WebGPU format override. Defaults to
     *  `GEOMETRY_TEXTURE_DESCRIPTIONS[type].defaultFormat`. */

    val format: (web.gpu.GPUTextureFormat)?

    /** Per-attachment clear-value override. Defaults to
     *  `GEOMETRY_TEXTURE_DESCRIPTIONS[type].clearValue`. Use to match a
     *  reference engine's clear behaviour (e.g. clear VIEW_DEPTH to 0 instead of
     *  the camera far plane to mirror BJS's PREPASS_DEPTH). */

    val clearValue: (web.gpu.GPUColor)?
}
