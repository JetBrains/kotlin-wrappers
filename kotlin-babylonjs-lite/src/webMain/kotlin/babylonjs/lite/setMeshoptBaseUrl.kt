// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Lazy EXT_meshopt_compression decoder.
 *
 * The meshoptimizer decoder (JS glue + embedded WASM) is loaded from
 * `/meshopt_decoder.js` on first use via a `<script>` injection — exactly like
 * the Draco decoder. This keeps bundle size at zero bytes for scenes that do
 * not load meshopt-compressed glTF assets: the entire module (including this
 * file) is dynamic-imported from the meshopt feature only when an asset's
 * `extensionsUsed` lists EXT_meshopt_compression.
 * /
/ ** Override the base URL where meshopt_decoder.js is hosted. */

external fun setMeshoptBaseUrl(url: String)
