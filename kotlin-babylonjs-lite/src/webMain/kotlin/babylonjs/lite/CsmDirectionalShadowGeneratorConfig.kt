// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Configuration for a directional-light cascaded shadow generator. */

@JsPlainObject
external interface CsmDirectionalShadowGeneratorConfig {
    /** Shadow map resolution per cascade (square). Default 1024. */

    var mapSize: Double?

    /** Number of cascades. Default 4 (max 4). */

    var numCascades: Double?

    /** Split blend between logarithmic and uniform partitioning, 0..1. Default 0.5. */

    var lambda: Double?

    /** Fraction of a cascade used to cross-fade into the next one. Default 0.1. Set 0 to disable blending. */

    var cascadeBlendPercentage: Double?

    /** Use a stable bounding-sphere fit (no shimmering) instead of a tight AABB fit. Default false. */

    var stabilizeCascades: Boolean?

    /** Maximum shadow distance in world units. Default = camera far plane. */

    var shadowMaxZ: Double?

    /** Depth bias added during shadow-map generation. Default 0.00005. */

    var bias: Double?

    /** Caster depth offset in world units. Overrides `bias` when supplied; non-positive or non-finite values disable bias. */

    var worldSpaceBias: Double?

    /** Shadow darkness (0 = black shadow, 1 = no shadow). Default 0. */

    var darkness: Double?

    /** Soft fade-out at the edge of each cascade frustum, 0..1. Default 0. */

    var frustumEdgeFalloff: Double?

    /** Regenerate every cascade every frame even when nothing moved. Default false. */

    var forceRefreshEveryFrame: Boolean?
}
