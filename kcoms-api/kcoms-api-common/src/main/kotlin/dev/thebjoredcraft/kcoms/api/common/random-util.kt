package dev.thebjoredcraft.kcoms.api.common

import java.security.NoSuchAlgorithmException
import java.security.SecureRandom

private fun createRandom(): SecureRandom = try {
    SecureRandom.getInstance("DRBG")
} catch (_: NoSuchAlgorithmException) {
    SecureRandom()
}

private val platformRandom = ThreadLocal.withInitial(::createRandom)

private object VirtualRandomPool {
    val instances = Array(32) { createRandom() }
}

val random: SecureRandom
    get() {
        val thread = Thread.currentThread()

        return if (thread.isVirtual) {
            val instances = VirtualRandomPool.instances
            val index = (thread.threadId() and (instances.size - 1).toLong()).toInt()
            instances[index]
        } else {
            platformRandom.get()
        }
    }
