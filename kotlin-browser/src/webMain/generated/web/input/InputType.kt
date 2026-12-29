// Automatically generated - do not modify!

package web.input

import js.reflect.unsafeCast
import js.union.JsUnion

/**
 * [Specification](https://w3c.github.io/input-events/#interface-InputEvent-Attributes)
 */
@JsUnion
sealed /* union */
external interface InputType

/**
 * [Specification](https://w3c.github.io/input-events/#:~:text=%22insertText%22)
 */
inline val InputType.Companion.insertText: InputType
    get() = unsafeCast("insertText")

/**
 * [Specification](https://w3c.github.io/input-events/#:~:text=%22insertReplacementText%22)
 */
inline val InputType.Companion.insertReplacementText: InputType
    get() = unsafeCast("insertReplacementText")

/**
 * [Specification](https://w3c.github.io/input-events/#:~:text=%22insertLineBreak%22)
 */
inline val InputType.Companion.insertLineBreak: InputType
    get() = unsafeCast("insertLineBreak")

/**
 * [Specification](https://w3c.github.io/input-events/#:~:text=%22insertParagraph%22)
 */
inline val InputType.Companion.insertParagraph: InputType
    get() = unsafeCast("insertParagraph")

/**
 * [Specification](https://w3c.github.io/input-events/#:~:text=%22insertOrderedList%22)
 */
inline val InputType.Companion.insertOrderedList: InputType
    get() = unsafeCast("insertOrderedList")

/**
 * [Specification](https://w3c.github.io/input-events/#:~:text=%22insertUnorderedList%22)
 */
inline val InputType.Companion.insertUnorderedList: InputType
    get() = unsafeCast("insertUnorderedList")

/**
 * [Specification](https://w3c.github.io/input-events/#:~:text=%22insertHorizontalRule%22)
 */
inline val InputType.Companion.insertHorizontalRule: InputType
    get() = unsafeCast("insertHorizontalRule")

/**
 * [Specification](https://w3c.github.io/input-events/#:~:text=%22insertFromYank%22)
 */
inline val InputType.Companion.insertFromYank: InputType
    get() = unsafeCast("insertFromYank")

/**
 * [Specification](https://w3c.github.io/input-events/#:~:text=%22insertFromDrop%22)
 */
inline val InputType.Companion.insertFromDrop: InputType
    get() = unsafeCast("insertFromDrop")

/**
 * [Specification](https://w3c.github.io/input-events/#:~:text=%22insertFromPaste%22)
 */
inline val InputType.Companion.insertFromPaste: InputType
    get() = unsafeCast("insertFromPaste")

/**
 * [Specification](https://w3c.github.io/input-events/#:~:text=%22insertFromPasteAsQuotation%22)
 */
inline val InputType.Companion.insertFromPasteAsQuotation: InputType
    get() = unsafeCast("insertFromPasteAsQuotation")

/**
 * [Specification](https://w3c.github.io/input-events/#:~:text=%22insertTranspose%22)
 */
inline val InputType.Companion.insertTranspose: InputType
    get() = unsafeCast("insertTranspose")

/**
 * [Specification](https://w3c.github.io/input-events/#:~:text=%22insertCompositionText%22)
 */
inline val InputType.Companion.insertCompositionText: InputType
    get() = unsafeCast("insertCompositionText")

/**
 * [Specification](https://w3c.github.io/input-events/#:~:text=%22insertLink%22)
 */
inline val InputType.Companion.insertLink: InputType
    get() = unsafeCast("insertLink")

/**
 * [Specification](https://w3c.github.io/input-events/#:~:text=%22deleteWordBackward%22)
 */
inline val InputType.Companion.deleteWordBackward: InputType
    get() = unsafeCast("deleteWordBackward")

/**
 * [Specification](https://w3c.github.io/input-events/#:~:text=%22deleteWordForward%22)
 */
inline val InputType.Companion.deleteWordForward: InputType
    get() = unsafeCast("deleteWordForward")

/**
 * [Specification](https://w3c.github.io/input-events/#:~:text=%22deleteSoftLineBackward%22)
 */
inline val InputType.Companion.deleteSoftLineBackward: InputType
    get() = unsafeCast("deleteSoftLineBackward")

/**
 * [Specification](https://w3c.github.io/input-events/#:~:text=%22deleteSoftLineForward%22)
 */
inline val InputType.Companion.deleteSoftLineForward: InputType
    get() = unsafeCast("deleteSoftLineForward")

/**
 * [Specification](https://w3c.github.io/input-events/#:~:text=%22deleteEntireSoftLine%22)
 */
inline val InputType.Companion.deleteEntireSoftLine: InputType
    get() = unsafeCast("deleteEntireSoftLine")

/**
 * [Specification](https://w3c.github.io/input-events/#:~:text=%22deleteHardLineBackward%22)
 */
inline val InputType.Companion.deleteHardLineBackward: InputType
    get() = unsafeCast("deleteHardLineBackward")

/**
 * [Specification](https://w3c.github.io/input-events/#:~:text=%22deleteHardLineForward%22)
 */
inline val InputType.Companion.deleteHardLineForward: InputType
    get() = unsafeCast("deleteHardLineForward")

/**
 * [Specification](https://w3c.github.io/input-events/#:~:text=%22deleteByDrag%22)
 */
inline val InputType.Companion.deleteByDrag: InputType
    get() = unsafeCast("deleteByDrag")

/**
 * [Specification](https://w3c.github.io/input-events/#:~:text=%22deleteByCut%22)
 */
inline val InputType.Companion.deleteByCut: InputType
    get() = unsafeCast("deleteByCut")

/**
 * [Specification](https://w3c.github.io/input-events/#:~:text=%22deleteContent%22)
 */
inline val InputType.Companion.deleteContent: InputType
    get() = unsafeCast("deleteContent")

/**
 * [Specification](https://w3c.github.io/input-events/#:~:text=%22deleteContentBackward%22)
 */
inline val InputType.Companion.deleteContentBackward: InputType
    get() = unsafeCast("deleteContentBackward")

/**
 * [Specification](https://w3c.github.io/input-events/#:~:text=%22deleteContentForward%22)
 */
inline val InputType.Companion.deleteContentForward: InputType
    get() = unsafeCast("deleteContentForward")

/**
 * [Specification](https://w3c.github.io/input-events/#:~:text=%22historyUndo%22)
 */
inline val InputType.Companion.historyUndo: InputType
    get() = unsafeCast("historyUndo")

/**
 * [Specification](https://w3c.github.io/input-events/#:~:text=%22historyRedo%22)
 */
inline val InputType.Companion.historyRedo: InputType
    get() = unsafeCast("historyRedo")

/**
 * [Specification](https://w3c.github.io/input-events/#:~:text=%22formatBold%22)
 */
inline val InputType.Companion.formatBold: InputType
    get() = unsafeCast("formatBold")

/**
 * [Specification](https://w3c.github.io/input-events/#:~:text=%22formatItalic%22)
 */
inline val InputType.Companion.formatItalic: InputType
    get() = unsafeCast("formatItalic")

/**
 * [Specification](https://w3c.github.io/input-events/#:~:text=%22formatUnderline%22)
 */
inline val InputType.Companion.formatUnderline: InputType
    get() = unsafeCast("formatUnderline")

/**
 * [Specification](https://w3c.github.io/input-events/#:~:text=%22formatStrikeThrough%22)
 */
inline val InputType.Companion.formatStrikeThrough: InputType
    get() = unsafeCast("formatStrikeThrough")

/**
 * [Specification](https://w3c.github.io/input-events/#:~:text=%22formatSuperscript%22)
 */
inline val InputType.Companion.formatSuperscript: InputType
    get() = unsafeCast("formatSuperscript")

/**
 * [Specification](https://w3c.github.io/input-events/#:~:text=%22formatSubscript%22)
 */
inline val InputType.Companion.formatSubscript: InputType
    get() = unsafeCast("formatSubscript")

/**
 * [Specification](https://w3c.github.io/input-events/#:~:text=%22formatJustifyFull%22)
 */
inline val InputType.Companion.formatJustifyFull: InputType
    get() = unsafeCast("formatJustifyFull")

/**
 * [Specification](https://w3c.github.io/input-events/#:~:text=%22formatJustifyCenter%22)
 */
inline val InputType.Companion.formatJustifyCenter: InputType
    get() = unsafeCast("formatJustifyCenter")

/**
 * [Specification](https://w3c.github.io/input-events/#:~:text=%22formatJustifyRight%22)
 */
inline val InputType.Companion.formatJustifyRight: InputType
    get() = unsafeCast("formatJustifyRight")

/**
 * [Specification](https://w3c.github.io/input-events/#:~:text=%22formatJustifyLeft%22)
 */
inline val InputType.Companion.formatJustifyLeft: InputType
    get() = unsafeCast("formatJustifyLeft")

/**
 * [Specification](https://w3c.github.io/input-events/#:~:text=%22formatIndent%22)
 */
inline val InputType.Companion.formatIndent: InputType
    get() = unsafeCast("formatIndent")

/**
 * [Specification](https://w3c.github.io/input-events/#:~:text=%22formatOutdent%22)
 */
inline val InputType.Companion.formatOutdent: InputType
    get() = unsafeCast("formatOutdent")

/**
 * [Specification](https://w3c.github.io/input-events/#:~:text=%22formatRemove%22)
 */
inline val InputType.Companion.formatRemove: InputType
    get() = unsafeCast("formatRemove")

/**
 * [Specification](https://w3c.github.io/input-events/#:~:text=%22formatSetBlockTextDirection%22)
 */
inline val InputType.Companion.formatSetBlockTextDirection: InputType
    get() = unsafeCast("formatSetBlockTextDirection")

/**
 * [Specification](https://w3c.github.io/input-events/#:~:text=%22formatSetInlineTextDirection%22)
 */
inline val InputType.Companion.formatSetInlineTextDirection: InputType
    get() = unsafeCast("formatSetInlineTextDirection")

/**
 * [Specification](https://w3c.github.io/input-events/#:~:text=%22formatBackColor%22)
 */
inline val InputType.Companion.formatBackColor: InputType
    get() = unsafeCast("formatBackColor")

/**
 * [Specification](https://w3c.github.io/input-events/#:~:text=%22formatFontColor%22)
 */
inline val InputType.Companion.formatFontColor: InputType
    get() = unsafeCast("formatFontColor")

/**
 * [Specification](https://w3c.github.io/input-events/#:~:text=%22formatFontName%22)
 */
inline val InputType.Companion.formatFontName: InputType
    get() = unsafeCast("formatFontName")
