package example.main

import example.app.App
import react.create
import react.dom.client.createRoot
import web.cssom.color.red
import web.cssom.pct
import web.dom.document
import web.html.HTMLElement
import web.html.HtmlTagName.div

fun main() {
    val container = createContainer()
    createRoot(container)
        .render(App.create())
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
