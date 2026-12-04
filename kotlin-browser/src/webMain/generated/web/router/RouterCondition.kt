// Automatically generated - do not modify!

package web.router

import js.array.ReadonlyArray
import kotlinx.js.JsPlainObject
import web.http.RequestDestination
import web.http.RequestMode

@JsPlainObject
external interface RouterCondition {
    var not: RouterCondition?
    var or: ReadonlyArray<RouterCondition>?
    var requestDestination: RequestDestination?
    var requestMethod: String?
    var requestMode: RequestMode?
    var runningStatus: RunningStatus?
    var urlPattern: JsAny /* URLPatternCompatible */?
}
