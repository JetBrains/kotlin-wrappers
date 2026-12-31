package web.fs

import js.array.ReadonlyArray
import js.objects.ReadonlyRecord
import kotlinx.js.JsPlainObject
import web.experimental.ExperimentalWebApi
import web.mime.MimeType

@JsPlainObject
@ExperimentalWebApi
external interface FilePickerAcceptType {
    var description: String?
    var accept: ReadonlyRecord<MimeType, ReadonlyArray<JsString>>?
}
