// Automatically generated - do not modify!

package web.data

import js.array.ArrayLike
import js.iterable.JsIterable
import js.iterable.JsIterator
import js.symbol.NoSymbolSupportOnWasm
import web.errors.DOMExceptionType.InvalidStateError
import web.errors.DOMExceptionType.NotSupportedError
import web.errors.JsThrows
import web.file.File
import web.mime.MimeType

/**
 * The **`DataTransferItemList`** object is a list of DataTransferItem objects representing items being dragged. During a drag operation, each DragEvent has a dataTransfer property and that property is a DataTransferItemList.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/DataTransferItemList)
 */
open external class DataTransferItemList
private constructor() :
    ArrayLike<DataTransferItem>,
    JsIterable<DataTransferItem> {
    /**
     * The **`length`** read-only property of the DataTransferItemList interface returns the number of items currently in the drag item list.
     *
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/DataTransferItemList/length)
     */
    override val length: Int

    /**
     * The **`add()`** method of the DataTransferItemList interface creates a new DataTransferItem using the specified data and adds it to the drag data list. The item may be a File or a string of a given type. If the item is successfully added to the list, the newly-created DataTransferItem object is returned.
     *
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/DataTransferItemList/add)
     */
    @JsThrows(NotSupportedError::class)
    open fun add(
        data: String,
        type: MimeType,
    ): DataTransferItem?

    @JsThrows(NotSupportedError::class)
    open fun add(data: File): DataTransferItem?

    /**
     * The **`clear()`** method of the DataTransferItemList interface removes all DataTransferItem objects from the drag data items list, leaving the list empty.
     *
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/DataTransferItemList/clear)
     */
    open fun clear()

    /**
     * The **`remove()`** method of the DataTransferItemList interface removes the DataTransferItem at the specified index from the list. If the index is less than zero or greater than one less than the length of the list, the list will not be changed.
     *
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/DataTransferItemList/remove)
     */
    @JsThrows(InvalidStateError::class)
    open fun remove(index: Int)

    /* `JsIterable` overrides */

    @NoSymbolSupportOnWasm
    override fun `[@@iterator]`(): JsIterator<DataTransferItem>
}
