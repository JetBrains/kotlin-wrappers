// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/**
 * Pure behaviour record for one block type. No classes, no `this`.
 * A def is stateless — all per-run state lives in `FgContext`, keyed by block id.
 */

@JsPlainObject
external interface FgBlockDef {
    val type: String

    /** Declare sockets/signals from config (called once at instantiation). */

    val build: (config: js.objects.Record<JsString, JsAny?>) -> FgBlockShape

    /** DATA blocks: compute outputs from inputs (PULL). Writes via `setDataValue`. */

    val updateOutputs: ((block: FgBlock, ctx: FgContext, env: FgEnv) -> Unit)?

    /** EXECUTION blocks: run when an input signal fires (PUSH). For async blocks
     *  this is also where a task is started, via `addPending(ctx, block)`. */

    val execute: ((block: FgBlock, ctx: FgContext, env: FgEnv, incomingSignal: String) -> Unit)?

    /** ASYNC blocks: advance one outstanding task each frame (e.g. delay
     *  countdown, animation progress). The tick loop passes the specific task. */

    val onTick: ((block: FgBlock, ctx: FgContext, env: FgEnv, deltaMs: Double, task: FgPendingTask) -> Unit)?

    /** ASYNC blocks: teardown hook called on dispose/cancel; mark tasks canceled. */

    val cancelPending: ((block: FgBlock, ctx: FgContext, env: FgEnv) -> Unit)?
}
