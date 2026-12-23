// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Release the GPU memory of a cube returned by {@link prefilterCubeTexture}, once nothing renders with it (e.g. after
 *  replacing an SSR task's `environment`). Never pass a `loadCubeTexture` result: those are cached and shared. */

external fun disposePrefilteredCubeTexture(cube: CubeTexture)
