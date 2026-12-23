// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Enable detailed results for subsequent {@link pickAsync} calls on `picker`.
 *
 * The detailed path is still the same GPU raster pick. It adds one packed 1x1
 * attachment containing the winning primitive id and interpolated local surface
 * position; Lite decodes that result into `faceId`, `bu`/`bv`, normals, and UV
 * helper support. Detailed picking requires WebGPU primitive-index support;
 * Lite installs no compatibility branch or CPU triangle-search fallback.
 */

external fun enableDetailedPicking(picker: GpuPicker)
