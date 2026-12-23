// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** A block emitter — pure functions, no per-instance state. */

external interface BlockEmitter {
    /** Class name this emitter handles (e.g. "InputBlock"). */

    val className: String

    /** Which shader stage this block produces into. Defaults to "fragment". */

    val stage: Stage_2?

    /** Terminal "side-effect" block that has no outputs the graph reads (e.g.
     *  DiscardBlock). emitGraph force-emits these after the root walk so they
     *  participate even without a downstream consumer. */

    val sideEffect: Boolean?

    /** Emit the value of `outputName` for `block`, returning a typed WGSL expression. */

    fun emit(
        block: NodeBlock,
        outputName: String,
        stage: Stage_2,
        state: NodeBuildState,
        ctx: NodeEmitContext,
    ): NodeExpr
}
