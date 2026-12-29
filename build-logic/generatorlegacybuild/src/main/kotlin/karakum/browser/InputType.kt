package karakum.browser

import karakum.common.CommentProvider
import karakum.common.sealedUnionBody

internal fun inputType(): ConversionResult {
    val values = listOf(
        "insertText",
        "insertReplacementText",
        "insertLineBreak",
        "insertParagraph",
        "insertOrderedList",
        "insertUnorderedList",
        "insertHorizontalRule",
        "insertFromYank",
        "insertFromDrop",
        "insertFromPaste",
        "insertFromPasteAsQuotation",
        "insertTranspose",
        "insertCompositionText",
        "insertLink",
        "deleteWordBackward",
        "deleteWordForward",
        "deleteSoftLineBackward",
        "deleteSoftLineForward",
        "deleteEntireSoftLine",
        "deleteHardLineBackward",
        "deleteHardLineForward",
        "deleteByDrag",
        "deleteByCut",
        "deleteContent",
        "deleteContentBackward",
        "deleteContentForward",
        "historyUndo",
        "historyRedo",
        "formatBold",
        "formatItalic",
        "formatUnderline",
        "formatStrikeThrough",
        "formatSuperscript",
        "formatSubscript",
        "formatJustifyFull",
        "formatJustifyCenter",
        "formatJustifyRight",
        "formatJustifyLeft",
        "formatIndent",
        "formatOutdent",
        "formatRemove",
        "formatSetBlockTextDirection",
        "formatSetInlineTextDirection",
        "formatBackColor",
        "formatFontColor",
        "formatFontName",
    )

    val commentProvider = object : CommentProvider {
        private val url = "https://w3c.github.io/input-events/"

        override fun getComment(name: String): String =
            reference("$url#interface-InputEvent-Attributes")

        override fun getComment(name: String, unionValue: String): String =
            reference("$url#:~:text=%22$unionValue%22")

        private fun reference(link: String): String =
            """
            /**
             * [Specification]($link)
             */
            """.trimIndent()
    }

    return ConversionResult(
        name = "InputType",
        body = sealedUnionBody(
            name = "InputType",
            values = values,
            commentProvider = commentProvider,
        ),
        pkg = "web.input",
    )
}
