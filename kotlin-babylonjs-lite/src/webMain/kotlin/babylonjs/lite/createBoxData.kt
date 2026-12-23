// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Create box CPU data. A number sets a uniform size; structured options can set
 * independent dimensions, with `size` as the fallback for unspecified axes.
 *
 * Always returns freshly-allocated typed arrays (never the shared module-level
 * constants), matching the other primitive data factories (createSphereData,
 * createCylinderData, …). This keeps the public API safe: callers may freely
 * mutate the returned buffers without corrupting subsequent calls.
 */

external fun createBoxData(options: (JsAny /* number | BoxOptions */)? = definedExternally): BoxData
