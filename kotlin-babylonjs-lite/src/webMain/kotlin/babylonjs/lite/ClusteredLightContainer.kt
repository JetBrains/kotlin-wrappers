// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/**
 * Holds a large set of point and spot lights that are binned into screen-space
 * clusters on the GPU, so PBR materials can shade hundreds of lights efficiently.
 * Add it to a scene with {@link addClusteredLightContainer}.
 */

@JsPlainObject
external interface ClusteredLightContainer {
    /** Discriminant tag identifying this object as a clustered light container. */

    val kind: String /* "clusteredLightContainer" */

    /** The point lights managed by this container. */

    var pointLights: js.array.ReadonlyArray<ClusteredPointLight>

    /** The spot lights managed by this container. Add them with {@link createClusteredSpotLight}. */

    var spotLights: js.array.ReadonlyArray<ClusteredSpotLight>

    /** Number of cluster tiles across the screen horizontally. */

    var horizontalTiles: Double

    /** Number of cluster tiles across the screen vertically. */

    var verticalTiles: Double

    /** Number of depth slices used to bin lights along view-space Z. */

    var zSlices: Double
}
