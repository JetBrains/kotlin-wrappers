package example

import js.import.importAsync
import js.void.Void
import react.create
import react.dom.client.createRoot
import web.cssom.color.red
import web.cssom.pct
import web.dom.document
import web.html.HTMLElement
import web.html.HtmlTagName.div

fun main() {
    importAsync<Void>("/kotlin/TicTacToe.css")

    val container = createContainer()
    createRoot(container)
        .render(TicTacToeApp.create())
}

private fun createContainer(): HTMLElement {
    val container = document.createElement(div)
    container.style.apply {
        background = red
        width = 100.pct
        height = 100.pct
    }
    document.body.appendChild(container)
    return container
}
