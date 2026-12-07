package dev.thebjoredcraft.kcoms.api.common.services

import java.util.*

/**
 * Credits to https://github.com/slne-development/surf-api
 */

internal inline fun <reified T : Any> requiredService(): T =
    ServiceUtil.serviceWithFallback(T::class.java)
        ?: throw ServiceConfigurationError("Service ${T::class.java.name} not available")

