package dev.thebjoredcraft.kcoms.api.common.text.component

import dev.thebjoredcraft.kcoms.api.common.text.buildText
import dev.thebjoredcraft.kcoms.api.common.text.scheme.ColorScheme
import dev.thebjoredcraft.kcoms.api.common.text.scheme.Colors
import dev.thebjoredcraft.kcoms.api.common.text.scheme.SchemeColor
import net.kyori.adventure.text.Component
import net.kyori.adventure.text.TextComponent
import net.kyori.adventure.text.event.ClickEvent
import net.kyori.adventure.text.event.HoverEvent
import net.kyori.adventure.text.format.TextColor
import net.kyori.adventure.text.format.TextDecoration

@ComponentDsl
class ComponentBuilder internal constructor(
    val scheme: ColorScheme,
    private val delegate: TextComponent.Builder
) {
    constructor(scheme: ColorScheme = ComponentDefaults.scheme) : this(scheme, Component.text())

    fun text(
        content: String,
        color: TextColor? = null,
        block: ComponentBuilder.() -> Unit = {}
    ) {
        val childDelegate = Component.text().content(content)
        if (color != null) childDelegate.color(color)
        val child = ComponentBuilder(scheme, childDelegate).apply(block)
        delegate.append(child.build())
    }

    inline fun <reified K : SchemeColor> colored(
        content: String,
        noinline block: ComponentBuilder.() -> Unit = {}
    ) = text(content, scheme[K::class], block)

    fun primary(content: Any, block: ComponentBuilder.() -> Unit = {}) =
        colored<Colors.Primary>(content.toString(), block)

    fun info(content: Any, block: ComponentBuilder.() -> Unit = {}) =
        colored<Colors.Info>(content.toString(), block)

    fun secondary(content: Any, block: ComponentBuilder.() -> Unit = {}) =
        colored<Colors.Secondary>(content.toString(), block)

    fun success(content: Any, block: ComponentBuilder.() -> Unit = {}) =
        colored<Colors.Success>(content.toString(), block)

    fun error(content: Any, block: ComponentBuilder.() -> Unit = {}) =
        colored<Colors.Error>(content.toString(), block)

    fun warning(content: Any, block: ComponentBuilder.() -> Unit = {}) =
        colored<Colors.Warning>(content.toString(), block)

    fun append(component: Component) {
        delegate.append(component)
    }

    fun appendNewline() {
        delegate.appendNewline()
    }

    fun appendSpace() {
        delegate.appendSpace()
    }

    operator fun String.unaryPlus() = text(this)
    operator fun Component.unaryPlus() = append(this)

    fun color(color: TextColor) {
        delegate.color(color)
    }

    inline fun <reified K : SchemeColor> color() {
        color(scheme[K::class])
    }

    fun bold(value: Boolean = true) {
        delegate.decoration(TextDecoration.BOLD, value)
    }

    fun italic(value: Boolean = true) {
        delegate.decoration(TextDecoration.ITALIC, value)
    }

    fun underlined(value: Boolean = true) {
        delegate.decoration(TextDecoration.UNDERLINED, value)
    }

    fun strikethrough(value: Boolean = true) {
        delegate.decoration(TextDecoration.STRIKETHROUGH, value)
    }

    fun obfuscated(value: Boolean = true) {
        delegate.decoration(TextDecoration.OBFUSCATED, value)
    }


    fun hoverText(block: ComponentBuilder.() -> Unit) {
        delegate.hoverEvent(HoverEvent.showText(buildText(scheme, block)))
    }

    fun clickRunsCommand(command: String) {
        delegate.clickEvent(ClickEvent.runCommand(command))
    }

    fun clickSuggestsCommand(command: String) {
        delegate.clickEvent(ClickEvent.suggestCommand(command))
    }

    fun clickOpensUrl(url: String) {
        delegate.clickEvent(ClickEvent.openUrl(url))
    }

    fun clickCopies(text: String) {
        delegate.clickEvent(ClickEvent.copyToClipboard(text))
    }

    fun build(): Component = delegate.build()
}