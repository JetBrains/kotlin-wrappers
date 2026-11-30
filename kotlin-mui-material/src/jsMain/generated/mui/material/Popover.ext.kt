// Automatically generated - do not modify!

package mui.material

import mui.material.transitions.TransitionProps
import seskar.js.JsValue

sealed /* union */
external interface PopoverReference {
    companion object {
        @JsValue("anchorEl")
        val anchorEl: PopoverReference

        @JsValue("anchorPosition")
        val anchorPosition: PopoverReference

        @JsValue("none")
        val none: PopoverReference
    }
}

fun PopoverSlotProps.transition(props: TransitionProps) {
    transition = props
}

fun PopoverSlotProps.transition(resolve: (PopoverOwnerState) -> TransitionProps) {
    transition = resolve
}
