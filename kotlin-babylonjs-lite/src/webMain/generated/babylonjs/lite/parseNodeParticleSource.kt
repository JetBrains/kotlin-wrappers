// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Parse a node-particle graph source object (the inner `nodeParticle` payload) into a {@link ParticleGraph}.
 *
 * The serialized shape mirrors Babylon.js `NodeParticleSystemSet.serialize`: a flat `blocks` array where
 * each block carries `customType`, `id`, `name`, and an `inputs` array whose entries reference their source
 * via `targetBlockId` + `targetConnectionName`. `SystemBlock` instances are the graph roots.
 */

external fun parseNodeParticleSource(source: JsAny?): ParticleGraph
