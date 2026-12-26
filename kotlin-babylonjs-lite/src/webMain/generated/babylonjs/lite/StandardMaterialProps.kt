// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** StandardMaterial properties — plain data. */

@JsPlainObject
external interface StandardMaterialProps : Material {
    /** Optional opt-in material plugins (custom WGSL + uniforms + samplers layered
     *  on top of the built-in Standard pipeline). Attach via `material.plugins = [plugin]`,
     *  then call `enableMaterialPlugins(scene)` before `registerScene`. */

    var plugins: (js.array.ReadonlyArray<MaterialPlugin>)?

    /** Optional stencil-test state baked into the main-pass pipeline (mask write / discard). Default none.
     *  See `StencilState`. */

    var stencil: StencilState?
    var diffuseColor: js.array.Tuple3<JsNumber, JsNumber, JsNumber>
    var alpha: Double
    var specularColor: js.array.Tuple3<JsNumber, JsNumber, JsNumber>
    var specularPower: Double

    /** LTC roughness for rectangular area lights. Default 0; punctual lighting still uses specularPower. */

    var roughness: Double?
    var emissiveColor: js.array.Tuple3<JsNumber, JsNumber, JsNumber>
    var ambientColor: js.array.Tuple3<JsNumber, JsNumber, JsNumber>

    /** Optional diffuse texture. Null = solid color only. */

    var diffuseTexture: Texture2D?

    /** Diffuse texture UV channel. 0=UV1, 1=UV2. Default 0. */

    var diffuseCoordIndex: Double /* 0 | 1 */

    /** Bump perturbation strength. Default 1.0 (maps to 1/level in BJS). */

    var bumpLevel: Double

    /** Specular texture UV channel. 0=UV1, 1=UV2. Default 0. */

    var specularCoordIndex: Double /* 0 | 1 */

    /** Ambient texture intensity. Default 1.0. */

    var ambientTexLevel: Double

    /** Ambient texture UV channel. 0=UV1, 1=UV2. Default 0. */

    var ambientCoordIndex: Double /* 0 | 1 */

    /** Lightmap intensity. Default 1.0. */

    var lightmapLevel: Double

    /** Lightmap UV channel. 0=UV1, 1=UV2. Default 1 (BJS convention). */

    var lightmapCoordIndex: Double /* 0 | 1 */

    /** When true, the lightmap is a baked shadowmap that multiplies the final color
     *  (`color *= lightmap * level`) instead of being added. Matches BJS
     *  StandardMaterial.useLightmapAsShadowmap. Default false. */

    var useLightmapAsShadowmap: Boolean

    /** Opacity texture intensity. Default 1.0. */

    var opacityLevel: Double

    /** When true, derive opacity from RGB luminance instead of .a channel. Default false. */

    var opacityFromRGB: Boolean

    /** Alpha test cutoff. Fragments with `alpha < alphaCutOff` are discarded. Default 0 (no alpha test). */

    var alphaCutOff: Double

    /** Reflection intensity. Default 1.0. */

    var reflectionLevel: Double

    /** Reflection coordinate mode. 1=spherical, 2=planar. Default 1. */

    var reflectionCoordMode: Double /* 1 | 2 */

    /** UV tiling scale. Default [1, 1]. */

    var uvScale: js.array.Tuple2<JsNumber, JsNumber>

    /** Optional UV translation applied after scale. Missing values behave as [0, 0]. */

    var uvOffset: (js.array.Tuple2<JsNumber, JsNumber>)?

    /** Back-face culling. Default true (BJS convention). False = double-sided. */

    var backFaceCulling: Boolean

    /** When true, skip all lighting and output emissive * diffuse * baseColor. Default false. */

    var disableLighting: Boolean
}
