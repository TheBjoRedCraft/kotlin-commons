package dev.thebjoredcraft.kcoms.api.common.text

import dev.thebjoredcraft.kcoms.api.common.text.component.ComponentBuilder
import dev.thebjoredcraft.kcoms.api.common.text.component.ComponentDefaults
import dev.thebjoredcraft.kcoms.api.common.text.scheme.ColorScheme
import net.kyori.adventure.audience.Audience
import net.kyori.adventure.text.Component
import net.kyori.adventure.text.minimessage.MiniMessage

fun buildText(
    scheme: ColorScheme = ComponentDefaults.scheme,
    block: ComponentBuilder.() -> Unit
): Component = ComponentBuilder(scheme).apply(block).build()

fun Audience.sendText(
    scheme: ColorScheme = ComponentDefaults.scheme,
    block: ComponentBuilder.() -> Unit
) = sendMessage(buildText(scheme, block))

val miniMessage = MiniMessage.miniMessage()

private val smallCapsMap = mapOf(
    'a' to 'ᴀ', 'b' to 'ʙ', 'c' to 'ᴄ', 'd' to 'ᴅ', 'e' to 'ᴇ', 'f' to 'ғ',
    'g' to 'ɢ', 'h' to 'ʜ', 'i' to 'ɪ', 'j' to 'ᴊ', 'k' to 'ᴋ', 'l' to 'ʟ',
    'm' to 'ᴍ', 'n' to 'ɴ', 'o' to 'ᴏ', 'p' to 'ᴘ', 'q' to 'ǫ', 'r' to 'ʀ',
    's' to 's', 't' to 'ᴛ', 'u' to 'ᴜ', 'v' to 'ᴠ', 'w' to 'ᴡ', 'x' to 'x',
    'y' to 'ʏ', 'z' to 'ᴢ',
    '0' to '0', '1' to '1', '2' to '2', '3' to '3', '4' to '4',
    '5' to '5', '6' to '6', '7' to '7', '8' to '8', '9' to '9'
)

fun CharSequence.toSmallCaps(): String {
    val chars = CharArray(length)
    for (i in indices) {
        val c = this[i]
        chars[i] = smallCapsMap.getOrDefault(c.lowercaseChar(), c)
    }
    return String(chars)
}