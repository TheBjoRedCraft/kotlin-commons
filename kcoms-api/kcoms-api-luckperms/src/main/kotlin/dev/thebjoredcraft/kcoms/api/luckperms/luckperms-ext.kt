package dev.thebjoredcraft.kcoms.api.luckperms

import net.kyori.adventure.audience.Audience
import net.kyori.adventure.identity.Identity
import net.luckperms.api.LuckPermsProvider
import net.luckperms.api.model.user.User
import java.util.*
import kotlin.jvm.optionals.getOrNull

fun Audience.luckPermsData() = get(Identity.UUID).getOrNull()?.luckpermsData()
    ?: error("Audience $this does not have a UUID identity")

private fun UUID.luckpermsData() =
    LuckPermsProvider.get().userManager.getUser(this)?.luckPermsData()
        ?: error("User $this not loaded")

fun User.luckPermsData(): LuckPermsData = LuckPermsData(
    cachedData.metaData.prefix ?: "",
    cachedData.metaData.suffix ?: "",
    primaryGroup
)