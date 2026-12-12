package com.esmpfun.betterancientcities.adapter

import java.util.logging.Logger

/**
 * Picks the adapter for the running server, newest first. Adapters in other modules are named
 * only here, as strings, so the JVM never loads one compiled against an API the server lacks.
 */
object ServerAdapters {

    private class Candidate(val className: String, val fits: () -> Boolean)

    private val candidates = listOf(
        Candidate("com.esmpfun.betterancientcities.adapter.v26_4.Adapter26_4") { hasClass("org.bukkit.entity.Frostbite") },
    )

    fun pick(log: Logger): ServerAdapter {
        for (candidate in candidates) {
            if (!candidate.fits()) continue
            try {
                val adapter = Class.forName(candidate.className).getDeclaredConstructor().newInstance() as ServerAdapter
                return adapter.also { announce(log, it) }
            } catch (e: ReflectiveOperationException) {
                log.warning("The support for this Minecraft version couldn't start (${e.cause ?: e}). Using the general one.")
            } catch (e: LinkageError) {
                log.warning("The support for this Minecraft version couldn't start ($e). Using the general one.")
            }
        }
        return BaseAdapter().also { announce(log, it) }
    }

    private fun announce(log: Logger, adapter: ServerAdapter) =
        log.info("Using the support for Minecraft ${adapter.versions}.")

    private fun hasClass(name: String): Boolean =
        runCatching { Class.forName(name, false, ServerAdapters::class.java.classLoader) }.isSuccess
}
