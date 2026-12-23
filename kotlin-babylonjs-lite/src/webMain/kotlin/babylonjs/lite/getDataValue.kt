// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** PULL a data input: resolve the wired source, run its producer's
 *  `updateOutputs` (every time — `connectionValues` is a transport slot, not a
 *  validity cache), read the produced value, then coerce to the consumer type.
 *  Falls back to the socket's literal default when unwired. */

external fun getDataValue(ctx: FgContext, env: FgEnv, block: FgBlock, socket: String): FgValue
