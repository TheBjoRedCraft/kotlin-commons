package dev.thebjoredcraft.kcoms.api.luckperms

import dev.thebjoredcraft.kcoms.api.common.text.miniMessage
import net.kyori.adventure.text.Component
import net.luckperms.api.LuckPermsProvider

data class LuckPermsData(
    val prefix: String,
    val suffix: String,
    val primaryGroupName: String
) {
    fun prefix(): Component = miniMessage.deserialize(prefix)
    fun suffix(): Component = miniMessage.deserialize(suffix)
    fun primaryGroup() = LuckPermsProvider.get().groupManager.getGroup(primaryGroupName)
        ?: error("Primary group '$primaryGroupName' not found")

    fun weight() = primaryGroup().weight
}
