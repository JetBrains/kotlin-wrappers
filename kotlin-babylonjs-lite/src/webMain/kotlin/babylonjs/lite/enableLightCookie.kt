// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Add a cookie to `light`: the light crossing the rectangle described by `options` is tinted by the texture.
 *  Cookies tint PBR direct lighting and the volumetric fog lights selected with `enableVolumetricFogLights`.
 *  The first cookie of a scene must be enabled before `registerScene`; later cookies may be added at any time.
 *  @returns The cookie, as mutable plain data. Remove it with {@link disableLightCookie}. */

external fun enableLightCookie(scene: SceneContext, light: LightCookieLight, options: LightCookieOptions): LightCookie
