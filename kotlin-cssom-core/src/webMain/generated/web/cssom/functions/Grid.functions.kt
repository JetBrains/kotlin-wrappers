// Automatically generated - do not modify!

package web.cssom.functions

import js.reflect.unsafeCast
import web.cssom.AutoRepeat
import web.cssom.GridAutoTracks
import web.cssom.GridTemplateTracks
import web.cssom.Length

inline fun fitContent(
    value: Length,
): GridTemplateTracks =
    unsafeCast("fit-content($value)")

inline fun minmax(
    min: GridAutoTracks,
    max: GridAutoTracks,
): GridAutoTracks =
    unsafeCast("minmax($min,$max)")

inline fun repeat(
    times: Int,
    value: GridTemplateTracks,
): GridTemplateTracks =
    unsafeCast("repeat($times,$value)")

inline fun repeat(
    repeat: AutoRepeat,
    value: GridTemplateTracks,
): GridTemplateTracks =
    unsafeCast("repeat($repeat,$value)")
