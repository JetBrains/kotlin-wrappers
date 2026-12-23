// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Public Gaussian-splatting mesh handle.  `_kind` is a brand so consumers can
 *  narrow on it; the renderable is wired up by `loadSplat()` directly. */

external interface GaussianSplattingMesh : SceneNode {
    /** Number of splats in the cloud. */

    val vertexCount: Double

    /** RGBA32F texture dimensions used for centers/covA/covB/colors. */

    val textureWidth: Double
    val textureHeight: Double

    /** World-space AABB across all splat centres (for camera framing). */

    var boundMin: js.array.Tuple3<JsNumber, JsNumber, JsNumber>
    var boundMax: js.array.Tuple3<JsNumber, JsNumber, JsNumber>

    /** Spherical-harmonics degree (0 means no view-dependent SH). Set at load
     *  time and immutable afterwards — `updateData` rejects a degree change. */

    val shDegree: Double

    /** Resolves on the first sort completion. The lab scene awaits this
     *  before flagging `dataset.ready`. */

    val firstSortReady: js.promise.Promise<js.void.Void>

    /** Raw 32-byte/splat row buffer. Mirrors BJS `splatsData` (with
     *  `keepInRam:true`) — exposed for inspection + `updateData` round-trips. */

    val splatsData: js.buffer.ArrayBuffer

    /** Replace the splat data in place. Re-uploads centres / covariance /
     *  colour textures, re-posts positions to the sort worker, and updates the
     *  AABB. Vertex count must match the original buffer. Mirrors BJS
     *  `GaussianSplattingMesh.updateData(buffer, _sh, opts)`. */

    fun updateData(splatBuffer: js.buffer.ArrayBuffer)
}
