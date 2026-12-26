// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** A MeshLoD error. It is always an `Error` instance, so ordinary `try/catch`
 *  and `instanceof Error` work; {@link isMeshLoDError} narrows to this shape. */

@JsPlainObject
external interface MeshLoDError {
    val code: MeshLoDErrorCode

    /** Source URL for range/protocol failures. */

    val url: String?

    /** `.mlod` section type for section/integrity failures. */

    val sectionType: Double?

    /** Page id for page-level failures. */

    val pageId: Double?

    /** Absolute file byte offset the failure was detected at. */

    val byteOffset: Double?

    /** Expected value (magic, version, length, range) for diagnostics. */

    val expected: (JsAny /* string | number */)?

    /** Actual value observed for diagnostics. */

    val `actual`: (JsAny /* string | number */)?

    /** Underlying cause when the failure wraps another error. */

    val cause: JsAny?
}
