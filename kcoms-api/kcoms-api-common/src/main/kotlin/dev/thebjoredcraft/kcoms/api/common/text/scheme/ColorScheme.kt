package dev.thebjoredcraft.kcoms.api.common.text.scheme

import net.kyori.adventure.text.format.TextColor
import kotlin.reflect.KClass

class ColorScheme private constructor(
    private val colors: Map<KClass<out SchemeColor>, TextColor>
) {

    operator fun get(type: KClass<out SchemeColor>): TextColor =
        colors[type] ?: error("Color '${type.simpleName}' not available in this scheme.")

    inline fun <reified K : SchemeColor> get(): TextColor = get(K::class)

    fun getOrNull(type: KClass<out SchemeColor>): TextColor? = colors[type]

    fun with(block: Builder.() -> Unit): ColorScheme =
        ColorScheme(Builder(colors.toMutableMap()).apply(block).colors)

    class Builder internal constructor(
        @PublishedApi internal val colors: MutableMap<KClass<out SchemeColor>, TextColor>
    ) {
        inline fun <reified K : SchemeColor> color(color: TextColor) {
            colors[K::class] = color
        }

        inline fun <reified K : SchemeColor> hex(hex: String) {
            colors[K::class] = TextColor.fromHexString(hex)
                ?: throw IllegalArgumentException("Ungültiger Hex-Wert: $hex")
        }
    }

    companion object {
        val DEFAULT = ColorScheme(
            mapOf(
                Colors.Primary::class to TextColor.fromHexString("#5EA3C0")!!,
                Colors.Secondary::class to TextColor.fromHexString("#B9D9DC")!!,
                Colors.Highlight::class to TextColor.fromHexString("#FCC500")!!,
                Colors.Info::class to TextColor.fromHexString("#DBEBE2")!!,
                Colors.Success::class to TextColor.fromHexString("#90EE90")!!,
                Colors.Error::class to TextColor.fromHexString("#EF4444")!!,
                Colors.Warning::class to TextColor.fromHexString("#f0795b")!!,
            )
        )

        fun withDefaults(block: Builder.() -> Unit = {}): ColorScheme = DEFAULT.with(block)

        fun empty(block: Builder.() -> Unit): ColorScheme =
            ColorScheme(Builder(mutableMapOf()).apply(block).colors)
    }
}