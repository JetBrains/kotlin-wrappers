// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

@JsPlainObject
external interface NodeEmitContext {
    /** Resolve an input → WGSL expression (handles memoization + recursive walk). */

    val resolve: (block: NodeBlock, inputName: String, stage: Stage_2, state: NodeBuildState) -> NodeExpr

    /** Resolve a specific (producerBlock, outputName) — used when one block reads another directly. */

    val resolveOutput: (producer: NodeBlock, outputName: String, stage: Stage_2, state: NodeBuildState) -> NodeExpr

    /** Mint a fresh SSA temp name. */

    val temp: (state: NodeBuildState, prefix: String) -> String

    /** Cast a typed expression to a target WGSL type when the shapes differ. */

    val cast: (value: NodeExpr, target: NodeValueType) -> NodeExpr

    /** Sanitize a block/input name for use as a WGSL identifier. */

    val sanitize: (name: String) -> String

    /** Map Babylon.js connection-point flags to Lite's node value types. */

    val bjsTypeToNodeType: (type: Double, source: String) -> NodeValueType

    /** Access the surrounding graph (so emitters can find upstream blocks). */

    val graph: NodeGraph
}
