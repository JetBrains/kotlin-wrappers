// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/**
 * A {@link Texture2D} created by {@link createDynamicTexture}: allocated blank
 * with `COPY_DST | RENDER_ATTACHMENT` usage so it can be written repeatedly from
 * an external-image source. It is a `Texture2D` (drops straight into any material
 * texture slot), plus an opaque nominal brand that constrains
 * {@link updateDynamicTexture} to accept only textures produced here — a plain
 * `Texture2D` from `loadTexture2D` / `createTexture2DFromPixels` is rejected at
 * compile time.
 */

@JsPlainObject
external interface DynamicTexture2D : Texture2D
