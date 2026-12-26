// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Any object that provides a world-space transformation matrix.
 *  Implementations compute lazily on property access (getter). */

@JsPlainObject
external interface IWorldMatrixProvider {
    /** World-space 4×4 column-major matrix. May trigger lazy recomputation. */

    val worldMatrix: Mat4

    /** Monotonically increasing counter — bumped each time worldMatrix recomputes.
     *  Children snapshot this value to detect when their parent has changed.
     *  Must never decrease: `_cameraChangeKey` sums it with the projection revision
     *  and relies on that to detect every change without aliasing. */

    val worldMatrixVersion: Double
}
