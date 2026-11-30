// Automatically generated - do not modify!

package mui.material

import mui.material.transitions.TransitionProps
import seskar.js.JsValue

sealed /* union */
external interface MenuVariant {
    companion object {
        @JsValue("menu")
        val menu: MenuVariant

        @JsValue("selectedMenu")
        val selectedMenu: MenuVariant
    }
}

fun MenuSlotProps.transition(props: TransitionProps) {
    transition = props
}

fun MenuSlotProps.transition(resolve: (MenuOwnerState) -> TransitionProps) {
    transition = resolve
}
