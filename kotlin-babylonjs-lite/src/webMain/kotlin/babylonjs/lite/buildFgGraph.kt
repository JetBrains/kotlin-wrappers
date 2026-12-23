// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Build a runnable `FgGraph` from node specs. Each block's shape is resolved
 *  from its def (registry, or an override in `opts.defs`); edges are wired by id
 *  + socket name. Throws on an unknown block type so authoring errors fail loudly.
 */

external fun buildFgGraph(
    specs: js.array.ReadonlyArray<FgNodeSpec>,
    opts: BuildFgGraph? = definedExternally,
): js.promise.Promise<FgGraph>
