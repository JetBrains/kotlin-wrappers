// Automatically generated - do not modify!

package babylonjs.lite

import js.reflect.unsafeCast
import js.union.JsUnion

/** Built-in uniform names automatically populated by the renderer each frame
 *  (transforms, camera position, screen size, alpha cutoff). */

@JsUnion
sealed /* union */
external interface ShaderSystemUniformName

inline val ShaderSystemUniformName.Companion.world: ShaderSystemUniformName
    get() = unsafeCast("world")

inline val ShaderSystemUniformName.Companion.view: ShaderSystemUniformName
    get() = unsafeCast("view")

inline val ShaderSystemUniformName.Companion.projection: ShaderSystemUniformName
    get() = unsafeCast("projection")

inline val ShaderSystemUniformName.Companion.viewProjection: ShaderSystemUniformName
    get() = unsafeCast("viewProjection")

inline val ShaderSystemUniformName.Companion.worldView: ShaderSystemUniformName
    get() = unsafeCast("worldView")

inline val ShaderSystemUniformName.Companion.worldViewProjection: ShaderSystemUniformName
    get() = unsafeCast("worldViewProjection")

inline val ShaderSystemUniformName.Companion.cameraPosition: ShaderSystemUniformName
    get() = unsafeCast("cameraPosition")

inline val ShaderSystemUniformName.Companion.screenSize: ShaderSystemUniformName
    get() = unsafeCast("screenSize")

inline val ShaderSystemUniformName.Companion.alphaCutoff: ShaderSystemUniformName
    get() = unsafeCast("alphaCutoff")

