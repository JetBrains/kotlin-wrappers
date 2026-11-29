// Automatically generated - do not modify!

package tanstack.virtual.core

@kotlinx.js.JsPlainObject
external interface Range {
    val startIndex: Int
    val endIndex: Int
    val overscan: Int
    val count: Int

    /**
     * Lane count of the virtualizer. When greater than 1, `overscan` counts
     * rows of `lanes` items rather than single items.
     */
    val lanes: Int?
}
