// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Create a navigation plugin. Loads the Recast wasm internally on first call;
 * subsequent calls reuse the loaded module.
 *
 * Pass `locateFile` to serve the wasm from a public path instead of bundling
 * it inline — same pattern as `HavokPhysics({ locateFile: () => "/HavokPhysics.wasm" })`.
 *
 * @example
 * ```ts
 *   const nav = await createNavigationPluginAsync({ locateFile: () => "/recast-navigation.wasm" });
 * ```
 */

external fun createNavigationPluginAsync(options: CreateNavigationPluginAsync? = definedExternally): js.promise.Promise<NavigationPlugin>
