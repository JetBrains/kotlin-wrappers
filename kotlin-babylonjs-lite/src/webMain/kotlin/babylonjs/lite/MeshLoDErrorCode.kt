// Automatically generated - do not modify!

package babylonjs.lite

import js.reflect.unsafeCast
import js.union.JsUnion

/** MeshLoD error model — stable machine-readable codes with contextual fields.
 *
 *  Every MeshLoD failure is reported as a {@link MeshLoDError}: an ordinary `Error`
 *  carrying a stable {@link MeshLoDErrorCode} plus optional context (source URL,
 *  section type, page id, byte offset, expected/actual). Codes are part of the v1
 *  contract and never change, so applications can branch on them without parsing
 *  message text. The whole MeshLoD feature is opt-in and tree-shaken away for
 *  scenes that never import it, so these strings ship only when MeshLoD is used.
 *
 *  Errors are constructed through {@link createMeshLoDError} (never a raw Error
 *  string literal) so the developer-error-stripping build plugin does not fold the
 *  dynamic message into the shared code table. * /
/ ** Stable v1 MeshLoD error codes. */

@JsUnion
sealed /* union */
external interface MeshLoDErrorCode

inline val MeshLoDErrorCode.Companion.MLOD_INVALID_OPTION: MeshLoDErrorCode
    get() = unsafeCast("MLOD_INVALID_OPTION")

inline val MeshLoDErrorCode.Companion.MLOD_ABORTED: MeshLoDErrorCode
    get() = unsafeCast("MLOD_ABORTED")

inline val MeshLoDErrorCode.Companion.MLOD_DISPOSED: MeshLoDErrorCode
    get() = unsafeCast("MLOD_DISPOSED")

inline val MeshLoDErrorCode.Companion.MLOD_HTTP_STATUS: MeshLoDErrorCode
    get() = unsafeCast("MLOD_HTTP_STATUS")

inline val MeshLoDErrorCode.Companion.MLOD_HTTP_RANGE: MeshLoDErrorCode
    get() = unsafeCast("MLOD_HTTP_RANGE")

inline val MeshLoDErrorCode.Companion.MLOD_HTTP_ENCODING: MeshLoDErrorCode
    get() = unsafeCast("MLOD_HTTP_ENCODING")

inline val MeshLoDErrorCode.Companion.MLOD_TRUNCATED: MeshLoDErrorCode
    get() = unsafeCast("MLOD_TRUNCATED")

inline val MeshLoDErrorCode.Companion.MLOD_BAD_MAGIC: MeshLoDErrorCode
    get() = unsafeCast("MLOD_BAD_MAGIC")

inline val MeshLoDErrorCode.Companion.MLOD_UNSUPPORTED_VERSION: MeshLoDErrorCode
    get() = unsafeCast("MLOD_UNSUPPORTED_VERSION")

inline val MeshLoDErrorCode.Companion.MLOD_UNSUPPORTED_ENDIAN: MeshLoDErrorCode
    get() = unsafeCast("MLOD_UNSUPPORTED_ENDIAN")

inline val MeshLoDErrorCode.Companion.MLOD_HEADER_INTEGRITY: MeshLoDErrorCode
    get() = unsafeCast("MLOD_HEADER_INTEGRITY")

inline val MeshLoDErrorCode.Companion.MLOD_DIRECTORY_INTEGRITY: MeshLoDErrorCode
    get() = unsafeCast("MLOD_DIRECTORY_INTEGRITY")

inline val MeshLoDErrorCode.Companion.MLOD_SECTION_INTEGRITY: MeshLoDErrorCode
    get() = unsafeCast("MLOD_SECTION_INTEGRITY")

inline val MeshLoDErrorCode.Companion.MLOD_PAGE_INTEGRITY: MeshLoDErrorCode
    get() = unsafeCast("MLOD_PAGE_INTEGRITY")

inline val MeshLoDErrorCode.Companion.MLOD_INVALID_LAYOUT: MeshLoDErrorCode
    get() = unsafeCast("MLOD_INVALID_LAYOUT")

inline val MeshLoDErrorCode.Companion.MLOD_INVALID_HIERARCHY: MeshLoDErrorCode
    get() = unsafeCast("MLOD_INVALID_HIERARCHY")

inline val MeshLoDErrorCode.Companion.MLOD_BUDGET_TOO_SMALL: MeshLoDErrorCode
    get() = unsafeCast("MLOD_BUDGET_TOO_SMALL")

inline val MeshLoDErrorCode.Companion.MLOD_UNSUPPORTED_MATERIAL: MeshLoDErrorCode
    get() = unsafeCast("MLOD_UNSUPPORTED_MATERIAL")

inline val MeshLoDErrorCode.Companion.MLOD_DECODER_LOAD: MeshLoDErrorCode
    get() = unsafeCast("MLOD_DECODER_LOAD")

inline val MeshLoDErrorCode.Companion.MLOD_DECODER_FAILURE: MeshLoDErrorCode
    get() = unsafeCast("MLOD_DECODER_FAILURE")

inline val MeshLoDErrorCode.Companion.MLOD_DEVICE_LIMIT: MeshLoDErrorCode
    get() = unsafeCast("MLOD_DEVICE_LIMIT")

inline val MeshLoDErrorCode.Companion.MLOD_DEVICE_RECOVERY: MeshLoDErrorCode
    get() = unsafeCast("MLOD_DEVICE_RECOVERY")

