package dev.thebjoredcraft.kcoms.api.common.text.scheme

import dev.thebjoredcraft.kcoms.api.common.text.component.ComponentDefaults
import net.kyori.adventure.text.format.TextColor

interface SchemeColor {
    fun color(scheme: ColorScheme = ComponentDefaults.scheme): TextColor = scheme[this::class]
    fun hex(scheme: ColorScheme = ComponentDefaults.scheme): String = color(scheme).asHexString()
}

object Colors {
    object Primary : SchemeColor
    object Secondary : SchemeColor
    object Highlight : SchemeColor
    object Info : SchemeColor
    object Success : SchemeColor
    object Error : SchemeColor
    object Warning : SchemeColor
}