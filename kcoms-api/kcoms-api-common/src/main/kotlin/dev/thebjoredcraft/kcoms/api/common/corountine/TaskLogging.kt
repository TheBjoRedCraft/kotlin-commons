package dev.thebjoredcraft.kcoms.api.common.corountine

import net.kyori.adventure.text.logger.slf4j.ComponentLogger

internal data class TaskLogging(
    val name: String,
    val logger: ComponentLogger,
)