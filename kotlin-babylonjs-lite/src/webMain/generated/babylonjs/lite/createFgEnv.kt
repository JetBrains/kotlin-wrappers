// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Build the resolved env: await every block def the graph needs (registry or
 *  wiring override), then attach accessors/animations/caps/bus.
 *
 *  Unknown op policy: the registry returns `null` for an unknown type and this
 *  loader FAILS LOUDLY (throws with the offending types) so a `KHR_interactivity`
 *  asset can't silently render a broken interaction. */

external fun createFgEnv(graph: FgGraph, wiring: FgWiring? = definedExternally): js.promise.Promise<FgEnv>
