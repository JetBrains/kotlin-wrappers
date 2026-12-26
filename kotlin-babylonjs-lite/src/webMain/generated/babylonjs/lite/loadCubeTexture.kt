// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Load the six cube faces under `baseUrl` (`_px`/`_nx`/`_py`/`_ny`/`_pz`/`_nz` + `ext`)
 *  into a mipmapped GPU cube texture. Results are cached per device by base URL + ext,
 *  so repeated calls share one promise. */

external fun loadCubeTexture(
    engine: EngineContext,
    baseUrl: String,
    ext: String? = definedExternally,
): js.promise.Promise<CubeTexture>
