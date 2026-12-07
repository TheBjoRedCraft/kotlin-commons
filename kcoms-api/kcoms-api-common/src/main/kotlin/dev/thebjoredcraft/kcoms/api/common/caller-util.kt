package dev.thebjoredcraft.kcoms.api.common

private val stackWalker = StackWalker.getInstance(StackWalker.Option.RETAIN_CLASS_REFERENCE)
fun getCallerClass(): Class<*> = stackWalker.walk { frames ->
    frames
        .skip(1)
        .findFirst()
        .orElseThrow()
        .declaringClass
}