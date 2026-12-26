// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Base material interface — the polymorphic anchor shared by every concrete
 *  material kind (Standard, PBR, Shader, Node). Concrete materials add their own
 *  user-facing properties while the shared `_buildGroup` hook lets the renderer
 *  dispatch every material through a common path. */

@JsPlainObject
external interface Material {
    /** Optional human-readable name. Populated by loaders from the source asset
     *  (e.g. the glTF material name) so callers can look a material up by name. */

    var name: String?

    /** User metadata. glTF loads populate `metadata.gltf.extras` when source extras exist. */

    var metadata: LiteMetadata?
}
