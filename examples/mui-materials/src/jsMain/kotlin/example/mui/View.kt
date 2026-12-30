package example.mui

import mui.material.Box
import mui.material.Divider
import mui.material.DividerVariant
import mui.material.middle
import mui.system.sx
import react.FC
import web.cssom.*
import web.cssom.constants.`/`
import web.cssom.constants.auto
import web.cssom.functions.rgb

internal val View = FC {
    Box {
        sx {
            maxWidth = 70.vw
            display = Display.flex
            justifyContent = JustifyContent.center
            alignItems = AlignItems.flexStart
            gap = 24.px
            flexWrap = FlexWrap.wrap
            textAlign = TextAlign.left
            padding = 20.px
            backgroundColor = Color("#073763")
            borderRadius = 12.px
            boxShadow = BoxShadow(0.px, 2.px, 6.px, rgb(0, 0, 0, `/`, 0.05))
            margin = auto
        }

        DetailItem {
            label = "Name"
            value = "John Doe"
        }

        DetailItem {
            label = "Title"
            value = "Winner"
        }
    }

    Divider {
        sx {
            marginTop = 16.px
            marginBottom = 16.px
        }

        variant = DividerVariant.middle
    }
}
