package com.esmpfun.betterancientcities

import com.esmpfun.betterancientcities.setup.SetupCatalog
import com.esmpfun.betterancientcities.setup.SetupStep
import org.bukkit.configuration.file.YamlConfiguration
import java.io.InputStreamReader
import java.nio.file.Files
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class SetupCatalogPathsTest {

    private fun bundledText(name: String): String =
        javaClass.classLoader.getResourceAsStream(name)?.use { String(it.readBytes(), Charsets.UTF_8) } ?: error("$name is not bundled")

    private fun load(name: String): YamlConfiguration =
        YamlConfiguration.loadConfiguration(InputStreamReader(bundledText(name).byteInputStream(), Charsets.UTF_8))

    @Test
    fun `every step names a setting in config yml with a matching default`() {
        val config = load("config.yml")
        for (step in SetupCatalog.steps) {
            assertTrue(config.contains(step.configPath), "config.yml has no ${step.configPath} (step ${step.id})")
            if (step is SetupStep.Toggle) {
                assertEquals(step.default, config.getBoolean(step.configPath), "${step.configPath} ships differently from its step")
            }
        }
        assertTrue(config.contains("setup.reminder"), "config.yml has no setup.reminder")
    }

    @Test
    fun `every step has its text in setup-texts yml`() {
        val messages = load("setup-texts.yml")
        for (step in SetupCatalog.steps) {
            assertTrue(messages.isString(step.titleKey), "setup-texts.yml has no ${step.titleKey}")
            assertTrue(messages.isString(step.descKey), "setup-texts.yml has no ${step.descKey}")
            if (step is SetupStep.Choice) {
                step.options.forEach { assertTrue(messages.isString(it.labelKey), "setup-texts.yml has no ${it.labelKey}") }
            }
        }
        listOf("intro", "complete", "reminder", "reminder-resume", "usage", "missing-option", "invalid-step", "paused", "stopped", "no-permission", "player-only")
            .forEach { assertTrue(messages.isString(it), "setup-texts.yml has no $it") }
    }

    @Test
    fun `changing every step keeps the comments in config yml`() {
        val file = Files.createTempFile("bac-config", ".yml").toFile()
        try {
            val original = bundledText("config.yml")
            file.writeText(original)
            val config = YamlConfiguration.loadConfiguration(file)
            for (step in SetupCatalog.steps) {
                when (step) {
                    is SetupStep.Toggle -> config.set(step.configPath, !step.default)
                    is SetupStep.Choice -> config.set(step.configPath, step.options.last().value)
                }
            }
            config.save(file)
            val comments = { text: String -> text.lines().map { it.trim() }.filter { it.startsWith("#") } }
            assertEquals(comments(original), comments(file.readText()))
        } finally {
            file.delete()
        }
    }
}
